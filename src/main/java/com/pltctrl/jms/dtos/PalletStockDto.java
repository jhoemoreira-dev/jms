package com.pltctrl.jms.dtos;

import com.pltctrl.jms.Enums.PalletStatus;
import com.pltctrl.jms.Enums.PalletsLocation;
import lombok.*;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor

public class PalletStockDto {
    private String quantity;
    private PalletStatus palletStatus;
    private PalletsLocation palletsLocation;
    private Long dailyCountId;
}
