package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.GameDto;
import com.devtiro.pickup_game.domain.dtos.TeamDto;
import com.devtiro.pickup_game.domain.entities.Game;
import com.devtiro.pickup_game.domain.entities.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring", uses = {TeamMapper.class})
public interface GameMapper {

    //GameMapper INSTANCE = Mappers.getMapper(GameMapper.class);

    @Mapping(target = "fieldId", source = "field.id")
    @Mapping(target = "status", expression = "java(game.getStatus().name())")
    GameDto toDto(Game game);

    List<GameDto> toDtoList(List<Game> games);
}
