package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.FieldDto;
import com.devtiro.pickup_game.domain.entities.Field;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface FieldMapper {

    FieldMapper INSTANCE = Mappers.getMapper(FieldMapper.class);

    // from DTO -> entity (creation); ignore id/createdAt
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Field fromDto(FieldDto dto, String creatorId);

    // entity -> dto
    @Mapping(target = "id", source = "id")
    @Mapping(target = "createdAt", source = "createdAt")
    FieldDto toDto(Field entity);

    List<FieldDto> toDtoList(List<Field> list);
}
