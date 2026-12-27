package com.pltctrl.jms.service;

import com.pltctrl.jms.Enums.Perfil;
import com.pltctrl.jms.database.Usuario;
import com.pltctrl.jms.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UsuarioService {

    private static final int MAXIMO_FALHAS = 5;
    private static final int MINUTOS_BLOQUEIO = 15;

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario criar(String matricula, String senha, Perfil perfil) {
        validarMatricula(matricula);
        validarSenha(senha);
        if (usuarioRepository.findByMatricula(matricula).isPresent()) {
            throw new IllegalArgumentException("Matrícula já cadastrada");
        }
        Usuario usuario = new Usuario();
        usuario.setMatricula(matricula);
        usuario.setSenhaHash(passwordEncoder.encode(senha));
        usuario.setPerfil(perfil);
        usuario.setAtivo(true);
        usuario.setTentativasFalhas(0);
        return usuarioRepository.save(usuario);
    }

    @Transactional
    public void desativar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        usuario.setAtivo(false);
    }

    @Transactional
    public void redefinirSenha(Long id, String senha) {
        validarSenha(senha);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
        usuario.setSenhaHash(passwordEncoder.encode(senha));
        usuario.setTentativasFalhas(0);
        usuario.setBloqueadoAte(null);
    }

    @Transactional
    public void registrarFalha(String matricula) {
        if (matricula == null) {
            return;
        }
        usuarioRepository.findByMatricula(matricula).ifPresent(usuario -> {
            if (!usuario.isAtivo()) {
                return;
            }
            int tentativas = usuario.getTentativasFalhas() + 1;
            usuario.setTentativasFalhas(tentativas);
            if (tentativas >= MAXIMO_FALHAS) {
                usuario.setBloqueadoAte(LocalDateTime.now().plusMinutes(MINUTOS_BLOQUEIO));
                usuario.setTentativasFalhas(0);
            }
        });
    }

    @Transactional
    public void resetarFalhas(String matricula) {
        usuarioRepository.findByMatricula(matricula).ifPresent(usuario -> {
            usuario.setTentativasFalhas(0);
            usuario.setBloqueadoAte(null);
        });
    }

    public void validarMatricula(String matricula) {
        if (matricula == null || !matricula.matches("\\d+")) {
            throw new IllegalArgumentException("Matrícula deve conter somente números");
        }
    }

    public void validarSenha(String senha) {
        if (senha == null || !senha.matches("\\d{6,}")) {
            throw new IllegalArgumentException("Senha deve conter somente números e ter pelo menos 6 dígitos");
        }
    }
}
