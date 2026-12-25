package com.pltctrl.jms.dtos.responseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;


@AllArgsConstructor
@RequiredArgsConstructor
@Getter

public class DailyCountResponseDto {

    private Long id;
    private LocalDateTime dateTime;
    private Long userId;


}
