package com.pltctrl.jms.repository;

import com.pltctrl.jms.Enums.Area;
import com.pltctrl.jms.database.Local;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocalRepository extends JpaRepository<Local, Long> {

    Optional<Local> findByAreaAndCodigo(Area area, String codigo);

    boolean existsByAreaAndCodigo(Area area, String codigo);
}