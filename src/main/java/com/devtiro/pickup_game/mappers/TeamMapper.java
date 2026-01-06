package com.devtiro.pickup_game.mappers;

import com.devtiro.pickup_game.domain.dtos.SlotDto;
import com.devtiro.pickup_game.domain.dtos.TeamDto;
import com.devtiro.pickup_game.domain.entities.Team;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {SlotMapper.class})
public interface TeamMapper {
    TeamDto toDto(Team team);
    List<TeamDto> toDtoList(List<Team> teams);
}
