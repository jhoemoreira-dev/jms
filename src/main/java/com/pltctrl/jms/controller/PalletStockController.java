package com.pltctrl.jms.controller;


import com.pltctrl.jms.database.PalletStock;
import com.pltctrl.jms.dtos.PalletStockDto;
import com.pltctrl.jms.dtos.responseDto.PalletStockResponseDto;
import com.pltctrl.jms.service.PalletStockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/pallet-stock")
@RequiredArgsConstructor
@Tag(name = "Estoque de pallets", description = "Registro e consulta do estoque de pallets")
public class PalletStockController {
    private final PalletStockService palletStockService;

    @Operation(summary = "Registrar pallets", description = "Registra uma quantidade de pallets e associa os dados de status, localização e contagem diária.")
    @PostMapping("/register")
    public PalletStockResponseDto save (@RequestBody PalletStockDto palletStockDto) {
        return  palletStockService.save(palletStockDto);
    }

    @Operation(summary = "Listar pallets", description = "Retorna todos os registros de pallets.")
    @GetMapping("/list")
    public List<PalletStockResponseDto>findAll(){
        return palletStockService.findAll();
    }
}
