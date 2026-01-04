package com.devtiro.pickup_game.services;

import com.devtiro.pickup_game.domain.dtos.GameCreateDto;
import com.devtiro.pickup_game.domain.entities.Field;
import com.devtiro.pickup_game.domain.entities.Game;

import java.util.List;
import java.util.UUID;

public interface FieldService {

    Field createField(Field field);

    List<Field> listFields();

    List<Game> listGamesForField(String fieldId);

    Game createGameInField(String fieldId, GameCreateDto dto, String userId);
}
