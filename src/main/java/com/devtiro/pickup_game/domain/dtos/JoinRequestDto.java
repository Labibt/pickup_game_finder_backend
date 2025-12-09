package com.devtiro.pickup_game.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JoinRequestDto {

    @NotBlank
    private String playerId; // UUID string of Player identity (must belong to authenticated user)

    // optional preferred order (size 4). If absent, server uses default [GK,DEF,MID,FWD]
    private List<@NotNull String> preferredOrder;
}
