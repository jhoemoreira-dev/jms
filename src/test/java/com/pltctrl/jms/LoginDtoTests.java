package com.pltctrl.jms;

import com.pltctrl.jms.dtos.LoginDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class LoginDtoTests {

    @Test
    void toStringDoesNotExposePassword() {
        LoginDto dto = new LoginDto(123456, 654321);

        assertFalse(dto.toString().contains("654321"));
    }
}
