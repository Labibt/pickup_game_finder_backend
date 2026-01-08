package com.devtiro.pickup_game.controllers;

import static com.devtiro.pickup_game.util.JwtUtil.parseUserId;

import com.devtiro.pickup_game.domain.dtos.FieldDto;
import com.devtiro.pickup_game.domain.dtos.GameCreateDto;
import com.devtiro.pickup_game.domain.dtos.GameDto;
import com.devtiro.pickup_game.domain.entities.Field;
import com.devtiro.pickup_game.domain.entities.Game;
import com.devtiro.pickup_game.mappers.FieldMapper;
import com.devtiro.pickup_game.mappers.GameMapper;
import com.devtiro.pickup_game.services.FieldService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/fields")
@RequiredArgsConstructor
public class

FieldController {

    private final FieldService fieldService;
    private final FieldMapper fieldMapper;
    private final GameMapper gameMapper;

    // Create Field (creator userId optional; recorded if needed)
    @PostMapping
    public ResponseEntity<FieldDto> createField(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody FieldDto dto
    ) {
        UUID userId = parseUserId(jwt) ; // optional: pass to service if you want to store creator
        Field entity = fieldMapper.fromDto(dto);
         // set manually, MapStruct does not handle extra params
        Field created = fieldService.createField(entity);
        return new ResponseEntity<>(fieldMapper.toDto(created), HttpStatus.CREATED);
    }

    // List all fields
    @GetMapping
    public ResponseEntity<List<FieldDto>> listFields() {
        var fields = fieldService.listFields();
        return ResponseEntity.ok(fieldMapper.toDtoList(fields));
    }

    // List games for a field
    @GetMapping("/{fieldId}/games")
    public ResponseEntity<List<GameDto>> listFieldGames(@PathVariable String fieldId) {
        var games = fieldService.listGamesForField(fieldId);
        return ResponseEntity.ok(fieldMapper.toGameDtoList(games));
    }

    // Create a game in a field (auto creates teams + slots)
    @PostMapping("/{fieldId}/games")
    public ResponseEntity<GameDto> createGame(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID fieldId,
            @Valid @RequestBody GameCreateDto dto
    ) {
        UUID userId = parseUserId(jwt);

        Game createdGame = fieldService.createGameInField(fieldId, dto);

        return new ResponseEntity<>(
                gameMapper.toDto(createdGame),
                HttpStatus.CREATED
        );
    }
}
