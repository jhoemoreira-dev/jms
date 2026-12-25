package com.pltctrl.jms.controller;


import com.pltctrl.jms.database.DailyCount;
import com.pltctrl.jms.dtos.DailyCountDto;
import com.pltctrl.jms.dtos.responseDto.DailyCountResponseDto;
import com.pltctrl.jms.service.DailyCountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/daily-count")
@Tag(name = "Contagens diárias", description = "Criação de contagens diárias")
public class DailyCountController {

    private final DailyCountService dailyCountService;

    @Operation(summary = "Registrar contagem diária", description = "Cria uma contagem diária para o usuário e horário informados.")
    @PostMapping("/register")
    public DailyCountResponseDto save(@RequestBody DailyCountDto dailyCountDto) {
        return dailyCountService.save(dailyCountDto);
    }
}
