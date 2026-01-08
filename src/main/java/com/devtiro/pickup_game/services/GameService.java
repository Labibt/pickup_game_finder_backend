package com.devtiro.pickup_game.services;

import com.devtiro.pickup_game.domain.dtos.JoinRequestDto;
import com.devtiro.pickup_game.domain.entities.Game;
import com.devtiro.pickup_game.domain.entities.Slot;
import jakarta.validation.Valid;

import java.util.Optional;
import java.util.UUID;

public interface GameService {
    Optional<Game> getGameDetails(UUID gameId);

    Slot joinTeam(UUID gameId, UUID teamId, UUID userId, JoinRequestDto dto);
}
