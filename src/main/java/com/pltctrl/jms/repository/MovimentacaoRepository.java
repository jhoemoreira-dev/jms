package com.pltctrl.jms.repository;

import com.pltctrl.jms.database.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByUsuario_IdOrderByDataHoraDesc(Long usuarioId);

    List<Movimentacao> findByEstornadoDe_Id(Long movimentacaoId);
}