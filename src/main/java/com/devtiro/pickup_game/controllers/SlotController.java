package com.devtiro.pickup_game.controllers;

import static com.devtiro.pickup_game.util.JwtUtil.parseUserId;

import com.devtiro.pickup_game.domain.dtos.SlotDto;
import com.devtiro.pickup_game.mappers.SlotMapper;
import com.devtiro.pickup_game.services.SlotService;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/slots")
@RequiredArgsConstructor
public class SlotController {

    private final SlotService slotService;
    private final SlotMapper slotMapper;

    // Mark slot READY: will evaluate start conditions and trigger game start/lineup if needed
    @PostMapping("/{slotId}/ready")
    public ResponseEntity<SlotDto> markSlotReady(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID slotId
    ) {
        String userId = parseUserId(jwt);
        var slot = slotService.markReady(slotId, userId);
        return ResponseEntity.ok(slotMapper.toDto(slot));
    }

    // Get slot details
    @GetMapping("/{slotId}")
    public ResponseEntity<SlotDto> getSlot(@PathVariable UUID slotId) {
        return slotService.getSlot(slotId)
                .map(slotMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
