package com.pltctrl.jms.repository;

import com.pltctrl.jms.database.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByMatricula(Integer matricula);
}