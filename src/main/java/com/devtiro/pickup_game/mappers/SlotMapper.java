package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.SlotDto;
import com.devtiro.pickup_game.domain.entities.Slot;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = PlayerTypeListMapper.class)
public interface SlotMapper {

    @Mapping(target = "teamId", source = "team.id")
    @Mapping(target = "preferredOrder", expression = "java(slot.getPreferredOrder() != null ? slot.getPreferredOrder().stream().map(pt -> pt.name()).collect(Collectors.toList()) : null)")
    @Mapping(target = "playertypeAssigned", expression = "java(slot.getPlayertypeAssigned() != null ? slot.getPlayertypeAssigned().name() : null)")
    @Mapping(target = "joinedUserId", expression = "java(slot.getJoinedUser() != null ? slot.getJoinedUser().getId() : null)")
    @Mapping(target = "joinedPlayerId", expression = "java(slot.getJoinedPlayer() != null ? slot.getJoinedPlayer().getId() : null)")
    @Mapping(target = "joinedAt", source = "joinedAt")
    @Mapping(target = "status", expression = "java(slot.getStatus() != null ? slot.getStatus().name() : null)")
    SlotDto toDto(Slot slot);

    List<SlotDto> toDtoList(List<Slot> slots);
}
