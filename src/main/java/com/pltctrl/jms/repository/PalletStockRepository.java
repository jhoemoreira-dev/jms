package com.pltctrl.jms.repository;
import com.pltctrl.jms.database.PalletStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PalletStockRepository extends JpaRepository<PalletStock, Long> {
}
