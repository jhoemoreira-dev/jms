package com.pltctrl.jms.dtos;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor

public class DailyCountDto {

    private Integer username;
    private LocalDateTime dataHora;


    }

