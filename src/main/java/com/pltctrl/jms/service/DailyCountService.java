package com.pltctrl.jms.service;

import com.pltctrl.jms.database.DailyCount;
import com.pltctrl.jms.database.Login;
import com.pltctrl.jms.dtos.DailyCountDto;
import com.pltctrl.jms.dtos.responseDto.DailyCountResponseDto;
import com.pltctrl.jms.dtos.responseDto.UserHistoryResponseDto;
import com.pltctrl.jms.repository.DailyCountRepository;
import com.pltctrl.jms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DailyCountService {

    private final DailyCountRepository dailyCountRepository;
    private final UserRepository userRepository;

    public DailyCountResponseDto save(DailyCountDto dto) {
        Login usuario = userRepository
                .findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        DailyCount dailyCount = new DailyCount();
        dailyCount.setUsuario(usuario);
        dailyCount.setDataHora(LocalDateTime.now());

        DailyCount saved = dailyCountRepository.save(dailyCount);

        return new DailyCountResponseDto(
                saved.getId(),
                saved.getDataHora(),
                saved.getUsuario().getId());
    }

    public List<DailyCount> findByUserId(Long userId) {
        return dailyCountRepository.findByUserId(userId);
    }

    public UserHistoryResponseDto findUserHistory(Integer username) {
        Login user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        List<DailyCountResponseDto> history = dailyCountRepository.findByUserId(user.getId())
                .stream()
                .map(dailyCount -> new DailyCountResponseDto(
                        dailyCount.getId(),
                        dailyCount.getDataHora(),
                        dailyCount.getUsuario().getId()))
                .toList();

        return new UserHistoryResponseDto(user.getId(), user.getUsername(), history);
    }
}

















