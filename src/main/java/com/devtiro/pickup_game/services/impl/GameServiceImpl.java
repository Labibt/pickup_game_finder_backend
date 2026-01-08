package com.devtiro.pickup_game.services.impl;

import com.devtiro.pickup_game.domain.dtos.JoinRequestDto;
import com.devtiro.pickup_game.domain.entities.Game;
import com.devtiro.pickup_game.domain.entities.Slot;
import com.devtiro.pickup_game.repositories.GameRepository;
import com.devtiro.pickup_game.repositories.SlotRepository;
import com.devtiro.pickup_game.repositories.TeamRepository;
import com.devtiro.pickup_game.services.GameService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor

public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;
    private final TeamRepository teamRepository;
    private  final SlotRepository slotRepository;

    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public Optional<Game> getGameDetails(UUID gameId) {
        return gameRepository.findById(gameId);
    }

    @Override
    public Slot joinTeam(UUID gameId, UUID teamId, UUID userId, JoinRequestDto dto) {
        return null;
    }
}
