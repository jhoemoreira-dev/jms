package com.pltctrl.jms.database;
import com.pltctrl.jms.Enums.PalletStatus;
import com.pltctrl.jms.Enums.PalletsLocation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PALLET_STOCK")
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class PalletStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "QUANTIDADE", nullable = false)
    private String quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private PalletStatus palletStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "LOCATION", nullable = false)
    private PalletsLocation palletsLocation;

    @ManyToOne
    @JoinColumn(name= "daily_count_id")
    private DailyCount dailyCount;

}
