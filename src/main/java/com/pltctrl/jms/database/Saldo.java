package com.pltctrl.jms.database;

import com.pltctrl.jms.Enums.Condicao;
import com.pltctrl.jms.Enums.Etapa;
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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "saldo", uniqueConstraints = {
        @UniqueConstraint(name = "uk_saldo_dimensoes", columnNames = {
                "local_id", "tipo_pallet", "condicao", "etapa"
        })
})
@Getter
@Setter
@NoArgsConstructor
public class Saldo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "local_id", nullable = false)
    private Local local;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pallet", nullable = false, length = 20)
    private TipoPallet tipoPallet;

    @Enumerated(EnumType.STRING)
    @Column(name = "condicao", nullable = false, length = 20)
    private Condicao condicao;

    @Enumerated(EnumType.STRING)
    @Column(name = "etapa", nullable = false, length = 20)
    private Etapa etapa;

    @Column(name = "quantidade", nullable = false)
    private long quantidade;
}