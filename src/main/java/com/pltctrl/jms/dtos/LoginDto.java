package com.pltctrl.jms.dtos;


import lombok.*;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
public class LoginDto {

    private Integer username;
    private Integer password;
}
