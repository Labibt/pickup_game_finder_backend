package com.devtiro.pickup_game.domain.dtos;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameDto {
    private UUID id;
    private String fieldId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status; // OPEN | LOCKED | ONGOING | COMPLETED
    private List<TeamDto> teams; // length 2
}
