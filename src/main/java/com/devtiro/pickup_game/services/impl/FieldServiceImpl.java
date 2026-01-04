package com.devtiro.pickup_game.services.impl;

import com.devtiro.pickup_game.domain.dtos.GameCreateDto;
import com.devtiro.pickup_game.domain.entities.Field;
import com.devtiro.pickup_game.domain.entities.Game;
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
    public List<Game> listGamesForField(UUID fieldId) {
        return gameRepository.findByFieldId(fieldId);
    }

    @Override
    public Game createGameInField(UUID fieldId, GameCreateDto dto, UUID userId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
