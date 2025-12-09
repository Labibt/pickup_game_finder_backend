package com.devtiro.pickup_game.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FieldDto {
    private UUID id;                 // null in create request, filled in response

    @NotBlank
    private String name;

    private String address;

    @NotNull
    private Double geoLat;

    @NotNull
    private Double geoLng;

    private Integer capacity;

    private LocalDateTime createdAt; // response
}
