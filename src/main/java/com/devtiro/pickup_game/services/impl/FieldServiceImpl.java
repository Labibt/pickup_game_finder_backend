package com.devtiro.pickup_game.services.impl;

import com.devtiro.pickup_game.domain.dtos.GameCreateDto;
import com.devtiro.pickup_game.domain.entities.*;
import com.devtiro.pickup_game.repositories.FieldRepository;
import com.devtiro.pickup_game.repositories.GameRepository;
import com.devtiro.pickup_game.services.FieldService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FieldServiceImpl implements FieldService {

    private final FieldRepository fieldRepository;
    private final GameRepository gameRepository;

    @Override
    public Field createField(Field field) {
        // Business ownership belongs here

        return fieldRepository.save(field);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Field> listFields() {
        return fieldRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Game> listGamesForField(String fieldId) {
        UUID id = UUID.fromString(fieldId);
        return gameRepository.findByFieldId(id);
    }

    @Override
    public Game createGameInField(UUID fieldId, GameCreateDto dto) {
        // 1. Load field (fail fast)
        Field field = fieldRepository.findById(fieldId)
                .orElseThrow(() -> new IllegalArgumentException("Field not found"));

        // 2. Create game
        Game game = Game.builder()
                .field(field)
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .status(GameStatus.OPEN)
                .build();

        // 3. Create teams
        Team teamA = createTeam(game, "A");
        Team teamB = createTeam(game, "B");

        game.getTeams().add(teamA);
        game.getTeams().add(teamB);

        // 4. Persist once (cascade does the rest)
        return gameRepository.save(game);
    }

    private Team createTeam(Game game, String side) {

        Team team = Team.builder()
                .game(game)
                .side(side)
                .build();

        // create 7 empty slots
        for (int i = 1; i <= 7; i++) {
            Slot slot = Slot.builder()
                    .team(team)
                    .slotIndex(i)
                    .build();

            team.getSlots().add(slot);
        }

        return team;
    }

}
