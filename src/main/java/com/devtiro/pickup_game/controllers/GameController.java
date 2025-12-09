package com.devtiro.pickup_game.controllers;

import static com.devtiro.pickup_game.util.JwtUtil.parseUserId;

import com.devtiro.pickup_game.domain.dtos.GameDto;
import com.devtiro.pickup_game.domain.dtos.JoinRequestDto;
import com.devtiro.pickup_game.domain.dtos.SlotDto;
import com.devtiro.pickup_game.mappers.GameMapper;
import com.devtiro.pickup_game.mappers.SlotMapper;
import com.devtiro.pickup_game.services.GameService;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;
    private final GameMapper gameMapper;
    private final SlotMapper slotMapper;

    // Get game details (teams + slots)
    @GetMapping("/{gameId}")
    public ResponseEntity<GameDto> getGame(@PathVariable UUID gameId) {
        var gameOpt = gameService.getGameDetails(gameId);
        return gameOpt.map(gameMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Join a team: authenticated user + playerId provided in body
    @PostMapping("/{gameId}/teams/{teamId}/join")
    public ResponseEntity<SlotDto> joinTeam(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID gameId,
            @PathVariable UUID teamId,
            @Valid @RequestBody JoinRequestDto dto
    ) {
        String userId = parseUserId(jwt);
        var assignedSlot = gameService.joinTeam(gameId, teamId, userId, dto);
        return new ResponseEntity<>(slotMapper.toDto(assignedSlot), HttpStatus.CREATED);
    }
}
