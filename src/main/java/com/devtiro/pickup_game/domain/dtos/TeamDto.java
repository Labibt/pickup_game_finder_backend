package com.devtiro.pickup_game.domain.dtos;

import java.util.List;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamDto {
    private UUID id;
    private String side; // "A" or "B"
    private List<SlotDto> slots; // length 7
}
