package com.devtiro.pickup_game.repositories;

import com.devtiro.pickup_game.domain.entities.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GameRepository extends JpaRepository<Game, UUID> {
    List<Game> findByFieldId(UUID FieldId);
}
