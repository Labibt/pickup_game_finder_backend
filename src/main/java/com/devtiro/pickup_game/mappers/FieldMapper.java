package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.FieldDto;
import com.devtiro.pickup_game.domain.dtos.GameDto;
import com.devtiro.pickup_game.domain.entities.Field;
import com.devtiro.pickup_game.domain.entities.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {GameMapper.class})
public interface FieldMapper {

    // Field creation: ignore id/timestamps
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Field fromDto(FieldDto dto);

    // Field -> DTO
    FieldDto toDto(Field field);

    List<FieldDto> toDtoList(List<Field> fields);

    // List of Games -> List of GameDto
    List<GameDto> toGameDtoList(List<Game> games);

    GameDto toGameDto(Game game);
}
