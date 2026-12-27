package com.pltctrl.jms.controller;

import com.pltctrl.jms.database.Usuario;
import com.pltctrl.jms.dtos.UsuarioDtos.CriarUsuarioRequest;
import com.pltctrl.jms.dtos.UsuarioDtos.RedefinirSenhaRequest;
import com.pltctrl.jms.dtos.UsuarioDtos.UsuarioResponse;
import com.pltctrl.jms.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/users")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public UsuarioResponse criar(@RequestBody CriarUsuarioRequest request) {
        try {
            Usuario usuario = usuarioService.criar(request.matricula(), request.senha(), request.perfil());
            return resposta(usuario);
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    @PatchMapping("/{id}/disable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desativar(@PathVariable Long id) {
        usuarioService.desativar(id);
    }

    @PatchMapping("/{id}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void redefinirSenha(@PathVariable Long id, @RequestBody RedefinirSenhaRequest request) {
        try {
            usuarioService.redefinirSenha(id, request.senha());
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage());
        }
    }

    private UsuarioResponse resposta(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getMatricula(), usuario.getPerfil(), usuario.isAtivo());
    }
}
