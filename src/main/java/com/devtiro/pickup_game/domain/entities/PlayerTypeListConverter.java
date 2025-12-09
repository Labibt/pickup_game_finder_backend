package com.devtiro.pickup_game.domain.entities;

import com.devtiro.pickup_game.util.PlayerTypeMapperUtil;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PlayerTypeListConverter implements AttributeConverter<PlayerType, String> {
    @Override
    public String convertToDatabaseColumn(PlayerType attribute) {
        return PlayerTypeMapperUtil.toString(attribute); // call shared util
    }

    @Override
    public PlayerType convertToEntityAttribute(String dbData) {
        return PlayerTypeMapperUtil.fromString(dbData); // call shared util
    }
}
