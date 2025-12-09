package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.GameDto;
import com.devtiro.pickup_game.domain.entities.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring", uses = {SlotMapper.class})
public interface GameMapper {

    GameMapper INSTANCE = Mappers.getMapper(GameMapper.class);

    @Mapping(target = "fieldId", expression = "java(game.getField()!=null ? game.getField().getId().toString() : null)")
    @Mapping(target = "status", expression = "java(game.getStatus()!=null ? game.getStatus().name() : null)")
    GameDto toDto(Game game);

    List<GameDto> toDtoList(List<Game> games);
}
