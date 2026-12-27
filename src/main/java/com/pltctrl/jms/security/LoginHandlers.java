package com.pltctrl.jms.security;

import com.pltctrl.jms.service.UsuarioService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoginHandlers {

    private final UsuarioService usuarioService;

    public LoginHandlers(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Bean
    AuthenticationSuccessHandler loginSuccessHandler() {
        return (request, response, authentication) -> {
            usuarioService.resetarFalhas(authentication.getName());
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.getWriter().write("{\"authenticated\":true}");
        };
    }

    @Bean
    AuthenticationFailureHandler loginFailureHandler() {
        return (request, response, exception) -> {
            String matricula = request.getParameter("matricula");
            if (!(exception instanceof LockedException) && !(exception instanceof DisabledException)) {
                usuarioService.registrarFalha(matricula);
            }
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            writeError(response, exception);
        };
    }

    private void writeError(HttpServletResponse response, Exception exception) throws IOException {
        if (exception instanceof DisabledException) {
            response.getWriter().write("{\"error\":\"usuario_desativado\"}");
        } else if (exception instanceof LockedException) {
            response.getWriter().write("{\"error\":\"usuario_bloqueado\"}");
        } else {
            response.getWriter().write("{\"error\":\"credenciais_invalidas\"}");
        }
    }
}
