package com.pltctrl.jms.repository;

import com.pltctrl.jms.Enums.Condicao;
import com.pltctrl.jms.Enums.Etapa;
import com.pltctrl.jms.Enums.TipoPallet;
import com.pltctrl.jms.database.Saldo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SaldoRepository extends JpaRepository<Saldo, Long> {

    Optional<Saldo> findByLocal_IdAndTipoPalletAndCondicaoAndEtapa(
            Long localId, TipoPallet tipoPallet, Condicao condicao, Etapa etapa);

    List<Saldo> findByLocal_Id(Long localId);
}