package com.pltctrl.jms.repository;
import com.pltctrl.jms.database.DailyCount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DailyCountRepository extends
        JpaRepository<DailyCount, Long> {

    List<DailyCount> findByUserId(Long userId);
}
