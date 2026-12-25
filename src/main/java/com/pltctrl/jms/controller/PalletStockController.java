package com.pltctrl.jms.controller;


import com.pltctrl.jms.database.PalletStock;
import com.pltctrl.jms.dtos.PalletStockDto;
import com.pltctrl.jms.dtos.responseDto.PalletStockResponseDto;
import com.pltctrl.jms.service.PalletStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/pallet-stock")
@RequiredArgsConstructor

public class PalletStockController {
    private final PalletStockService palletStockService;

    @PostMapping("/register")
    public PalletStockResponseDto save (@RequestBody PalletStockDto palletStockDto) {
        return  palletStockService.save(palletStockDto);
    }

    @GetMapping("/list")
    public List<PalletStockResponseDto>findAll(){
        return palletStockService.findAll();
    }
}
