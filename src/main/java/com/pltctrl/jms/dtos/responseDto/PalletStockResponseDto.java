package com.pltctrl.jms.dtos.responseDto;
import com.pltctrl.jms.database.DailyCount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import com.pltctrl.jms.Enums.PalletStatus;
import com.pltctrl.jms.Enums.PalletsLocation;

@Getter
@AllArgsConstructor
public class PalletStockResponseDto {

    private Long id;
    private String quantity;
    private PalletStatus palletStatus;
    private PalletsLocation palletsLocation;
    private Long dailyCountId;
}
