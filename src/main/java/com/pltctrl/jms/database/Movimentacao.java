package com.pltctrl.jms.database;

import com.pltctrl.jms.Enums.Condicao;
import com.pltctrl.jms.Enums.Etapa;
import com.pltctrl.jms.Enums.Operacao;
import com.pltctrl.jms.Enums.TipoPallet;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "movimentacao")
@Getter
@Setter
@NoArgsConstructor
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(name = "operacao", nullable = false, length = 20)
    private Operacao operacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "local_origem_id")
    private Local localOrigem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "local_destino_id")
    private Local localDestino;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pallet", nullable = false, length = 20)
    private TipoPallet tipoPallet;

    @Enumerated(EnumType.STRING)
    @Column(name = "condicao", nullable = false, length = 20)
    private Condicao condicao;

    @Enumerated(EnumType.STRING)
    @Column(name = "etapa_origem", length = 20)
    private Etapa etapaOrigem;

    @Enumerated(EnumType.STRING)
    @Column(name = "etapa_destino", nullable = false, length = 20)
    private Etapa etapaDestino;

    @Column(name = "quantidade", nullable = false)
    private long quantidade;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estornado_de_id", unique = true)
    private Movimentacao estornadoDe;
}