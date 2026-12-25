package com.pltctrl.jms.database;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@RequiredArgsConstructor

@Table(name = "DAILY_COUNT")
public class DailyCount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "DATA_HORA", nullable = false)
    private LocalDateTime dataHora;


    @ManyToOne
    @JoinColumn(name = "username_id", nullable = false)
    private Login usuario;
    }
