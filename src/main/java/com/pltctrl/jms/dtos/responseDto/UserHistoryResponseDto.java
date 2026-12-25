package com.pltctrl.jms.dtos.responseDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.List;

@Getter
@AllArgsConstructor


public class UserHistoryResponseDto {

    private Long userId;
    private Integer username;
    private List<DailyCountResponseDto> history;
}
