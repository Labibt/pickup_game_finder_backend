package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.entities.PlayerType;
import com.devtiro.pickup_game.util.PlayerTypeMapperUtil;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface PlayerTypeMapper {

    default String toString(PlayerType type) {
        return PlayerTypeMapperUtil.toString(type);
    }

    default PlayerType fromString(String s) {
        return PlayerTypeMapperUtil.fromString(s);
    }
}
