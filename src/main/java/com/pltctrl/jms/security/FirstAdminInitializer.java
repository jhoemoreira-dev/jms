package com.pltctrl.jms.security;

import com.pltctrl.jms.Enums.Perfil;
import com.pltctrl.jms.repository.UsuarioRepository;
import com.pltctrl.jms.service.UsuarioService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class FirstAdminInitializer implements ApplicationRunner {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;
    private final String matricula;
    private final String senha;

    public FirstAdminInitializer(
            UsuarioRepository usuarioRepository,
            UsuarioService usuarioService,
            @Value("${jms.admin.matricula:}") String matricula,
            @Value("${jms.admin.password:}") String senha) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
        this.matricula = matricula;
        this.senha = senha;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (usuarioRepository.count() != 0) {
            return;
        }
        if (matricula.isBlank() || senha.isBlank()) {
            return;
        }
        usuarioService.criar(matricula, senha, Perfil.ADM);
    }
}
