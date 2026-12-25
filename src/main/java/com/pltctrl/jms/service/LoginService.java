package com.pltctrl.jms.service;
import com.pltctrl.jms.database.Login;
import com.pltctrl.jms.dtos.LoginDto;
import com.pltctrl.jms.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;

import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
@AllArgsConstructor

public class LoginService {

    private final UserRepository userRepository;

    public Login save(LoginDto loginDto) {

        var login = new Login();


        login.setUsername(loginDto.getUsername());
        login.setPassword(loginDto.getPassword());

        return userRepository.save(login);
    }
}
