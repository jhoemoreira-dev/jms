package com.pltctrl.jms.dtos;

import com.pltctrl.jms.Enums.Perfil;

public class UsuarioDtos {

    public record CriarUsuarioRequest(String matricula, String senha, Perfil perfil) {
    }

    public record RedefinirSenhaRequest(String senha) {
    }

    public record UsuarioResponse(Long id, String matricula, Perfil perfil, boolean ativo) {
    }
}
