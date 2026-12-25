package com.pltctrl.jms.service;

import com.pltctrl.jms.database.DailyCount;
import com.pltctrl.jms.database.PalletStock;
import com.pltctrl.jms.dtos.PalletStockDto;
import com.pltctrl.jms.dtos.responseDto.PalletStockResponseDto;
import com.pltctrl.jms.repository.DailyCountRepository;
import com.pltctrl.jms.repository.PalletStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor


public class PalletStockService {
    private final PalletStockRepository palletStockRepository;
    private final DailyCountRepository dailyCountRepository;

    public PalletStockResponseDto save(PalletStockDto dto) {

        DailyCount dailyCount = dailyCountRepository
                .findById((dto.getDailyCountId()))
                .orElseThrow(() ->
                        new RuntimeException("Histórico não informado."));

        PalletStock palletStock = new PalletStock();

        palletStock.setQuantity(dto.getQuantity());
        palletStock.setPalletStatus(dto.getPalletStatus());
        palletStock.setPalletsLocation(dto.getPalletsLocation());
        palletStock.setDailyCount(dailyCount);

        PalletStock saved = palletStockRepository.save(palletStock);


        return new PalletStockResponseDto(
                saved.getId(),
                saved.getQuantity(),
                saved.getPalletStatus(),
                saved.getPalletsLocation(),
                saved.getDailyCount().getId()
        );

    }

   public List<PalletStockResponseDto> findAll() {

        return palletStockRepository.findAll()
                .stream()
                .map(palletStock -> new PalletStockResponseDto(
                        palletStock.getId(),
                        palletStock.getQuantity(),
                        palletStock.getPalletStatus(),
                        palletStock.getPalletsLocation(),
                        palletStock.getDailyCount().getId()
                )).toList();
   }
}
