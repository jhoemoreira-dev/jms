package com.pltctrl.jms.repository;
import com.pltctrl.jms.database.DailyCount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DailyCountRepository extends
        JpaRepository<DailyCount, Long> {

    @Query("SELECT dailyCount FROM DailyCount dailyCount WHERE dailyCount.usuario.id = :userId")
    List<DailyCount> findByUserId(@Param("userId") Long userId);
}
