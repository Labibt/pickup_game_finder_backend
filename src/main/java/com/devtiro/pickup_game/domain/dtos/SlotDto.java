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
public class SlotDto {
    private UUID id;
    private UUID teamId;
    private int slotIndex; // 1..7
    private List<String> preferredOrder; // e.g., ["GK","DEF","MID","FWD"]
    private String playertypeAssigned; // null until assigned by lineup
    private String joinedUserId; // Keycloak id of user who booked (nullable)
    private UUID joinedPlayerId; // player identity id (nullable)
    private LocalDateTime joinedAt; // nullable
    private String status; // OPEN, BOOKED, ASSIGNED, READY
}
