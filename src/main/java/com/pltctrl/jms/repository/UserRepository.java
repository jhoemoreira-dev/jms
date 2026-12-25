package com.pltctrl.jms.repository;
import com.pltctrl.jms.database.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Login, Long> {

    Optional<Login> findByUsername(Integer username);
}
