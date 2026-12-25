package com.pltctrl.jms.database;

import com.pltctrl.jms.Enums.Area;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "local", uniqueConstraints = {
        @UniqueConstraint(name = "uk_local_area_codigo", columnNames = {"area", "codigo"})
})
@Getter
@Setter
@NoArgsConstructor
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "area", nullable = false, length = 30)
    private Area area;

    @Column(name = "codigo", nullable = false, length = 50)
    private String codigo;
}