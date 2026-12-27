package com.pltctrl.jms;

import com.pltctrl.jms.Enums.Area;
import com.pltctrl.jms.Enums.Condicao;
import com.pltctrl.jms.Enums.Etapa;
import com.pltctrl.jms.Enums.Operacao;
import com.pltctrl.jms.Enums.Perfil;
import com.pltctrl.jms.Enums.TipoPallet;
import com.pltctrl.jms.database.Local;
import com.pltctrl.jms.database.Movimentacao;
import com.pltctrl.jms.database.Saldo;
import com.pltctrl.jms.database.Usuario;
import com.pltctrl.jms.repository.LocalRepository;
import com.pltctrl.jms.repository.MovimentacaoRepository;
import com.pltctrl.jms.repository.SaldoRepository;
import com.pltctrl.jms.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:jms_repository_tests;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "jms.admin.matricula=000001",
        "jms.admin.password=123456"
})
@Transactional
class InventoryRepositoryTests {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LocalRepository localRepository;

    @Autowired
    private SaldoRepository saldoRepository;

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    @Test
    void usuarioRepositoryFindsUserByMatricula() {
        Usuario usuario = new Usuario();
        usuario.setMatricula("12345");
        usuario.setSenhaHash("hash-de-teste");
        usuario.setPerfil(Perfil.COLABORADOR);

        Usuario salvo = usuarioRepository.saveAndFlush(usuario);

        assertTrue(usuarioRepository.findByMatricula("12345").isPresent());
        assertEquals(salvo.getId(), usuarioRepository.findByMatricula("12345").orElseThrow().getId());
    }

    @Test
    void localRepositoryFindsLocationByAreaAndCodeAndRejectsDuplicate() {
        Local local = novoLocal(Area.PICKING, "P-01");
        localRepository.saveAndFlush(local);

        assertTrue(localRepository.existsByAreaAndCodigo(Area.PICKING, "P-01"));
        assertEquals(local.getId(), localRepository.findByAreaAndCodigo(Area.PICKING, "P-01").orElseThrow().getId());
        assertThrows(DataIntegrityViolationException.class,
                () -> localRepository.saveAndFlush(novoLocal(Area.PICKING, "P-01")));
    }

    @Test
    void saldoRepositoryFindsBalanceByItsDimensionsAndRejectsNegativeQuantity() {
        Local local = localRepository.saveAndFlush(novoLocal(Area.RUAS, "R-02"));
        Saldo saldo = novoSaldo(local, 12);
        saldoRepository.saveAndFlush(saldo);

        Saldo encontrado = saldoRepository.findByLocal_IdAndTipoPalletAndCondicaoAndEtapa(
                local.getId(), TipoPallet.PBR, Condicao.BOM, Etapa.ARMAZENADO).orElseThrow();
        assertEquals(12, encontrado.getQuantidade());
        assertEquals(1, saldoRepository.findByLocal_Id(local.getId()).size());

        Saldo saldoNegativo = novoSaldo(local, -1);
        assertThrows(DataIntegrityViolationException.class, () -> saldoRepository.saveAndFlush(saldoNegativo));
    }

    @Test
    void movimentacaoRepositoryFindsUserHistory() {
        Usuario usuario = new Usuario();
        usuario.setMatricula("54321");
        usuario.setSenhaHash("hash-de-teste");
        usuario.setPerfil(Perfil.ADM);
        usuario = usuarioRepository.saveAndFlush(usuario);
        Local destino = localRepository.saveAndFlush(novoLocal(Area.RECEBIMENTO, "D-01"));

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setUsuario(usuario);
        movimentacao.setOperacao(Operacao.RECEBIMENTO);
        movimentacao.setLocalDestino(destino);
        movimentacao.setTipoPallet(TipoPallet.FOODS);
        movimentacao.setCondicao(Condicao.BOM);
        movimentacao.setEtapaDestino(Etapa.A_RECEBER);
        movimentacao.setQuantidade(5);
        movimentacao.setDataHora(LocalDateTime.of(2026, 12, 25, 10, 0));
        movimentacaoRepository.saveAndFlush(movimentacao);

        assertEquals(1, movimentacaoRepository.findByUsuario_IdOrderByDataHoraDesc(usuario.getId()).size());
        assertFalse(movimentacaoRepository.findByEstornadoDe_Id(movimentacao.getId()).iterator().hasNext());
    }

    private Local novoLocal(Area area, String codigo) {
        Local local = new Local();
        local.setArea(area);
        local.setCodigo(codigo);
        return local;
    }

    private Saldo novoSaldo(Local local, long quantidade) {
        Saldo saldo = new Saldo();
        saldo.setLocal(local);
        saldo.setTipoPallet(TipoPallet.PBR);
        saldo.setCondicao(Condicao.BOM);
        saldo.setEtapa(Etapa.ARMAZENADO);
        saldo.setQuantidade(quantidade);
        return saldo;
    }
}