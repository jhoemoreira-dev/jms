package com.pltctrl.jms.controller;


import com.pltctrl.jms.database.DailyCount;
import com.pltctrl.jms.dtos.DailyCountDto;
import com.pltctrl.jms.dtos.responseDto.DailyCountResponseDto;
import com.pltctrl.jms.service.DailyCountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/daily-count")
public class DailyCountController {

    private final DailyCountService dailyCountService;

    @PostMapping("/register")
    public DailyCountResponseDto save(@RequestBody DailyCountDto dailyCountDto) {
        return dailyCountService.save(dailyCountDto);
    }
}
