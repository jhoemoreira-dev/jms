package com.pltctrl.jms.controller;
import com.pltctrl.jms.database.Login;
import com.pltctrl.jms.dtos.LoginDto;
import com.pltctrl.jms.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/login")
@Tag(name = "Autenticação", description = "Acesso de usuários")
public class LoginController {

    private final LoginService loginService;

    @Operation(summary = "Acessar o sistema", description = "Valida as credenciais do usuário informadas no corpo da requisição.")
    @PostMapping("/access")
    public Login save(@RequestBody LoginDto loginDto) {
        return loginService.save(loginDto);
    }


}
