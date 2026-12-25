package com.pltctrl.jms.controller;
import com.pltctrl.jms.database.Login;
import com.pltctrl.jms.dtos.LoginDto;
import com.pltctrl.jms.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/login")

public class LoginController {

    private final LoginService loginService;

    @PostMapping("/access")
    public Login save(@RequestBody LoginDto loginDto) {
        return loginService.save(loginDto);
    }


}
