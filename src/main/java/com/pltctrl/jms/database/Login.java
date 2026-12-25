package com.pltctrl.jms.database;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "CREDENTIALS")
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor

public class Login {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer username;

    @Column(nullable = false)
    private Integer password;





}
