package com.devtiro.pickup_game.domain.entities;

import com.devtiro.pickup_game.domain.entities.PlayerType;
import com.devtiro.pickup_game.domain.entities.SlotStatus;
import com.devtiro.pickup_game.domain.entities.PlayertypeListConverter;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.*;

@Entity
@Table(
        name = "slots",
        indexes = {
                @Index(name = "idx_slot_team", columnList = "team_id")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_team_slot_idx", columnNames = {"team_id", "slot_index"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(name = "slot_index", nullable = false)
    private int slotIndex; // 1..7

    // preferred order of playertypes for this slot (size 4), stored as CSV in DB
    @Convert(converter = PlayertypeListConverter.class)
    @Column(name = "preferred_order", length = 100)
    private List<PlayerType> preferredOrder = defaultPreferredOrder();

    @Enumerated(EnumType.STRING)
    @Column(name = "playertype_assigned")
    private PlayerType playertypeAssigned; // null until startGame assigns

    // booking info
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "joined_user_id")
    private User joinedUser; // user who booked this slot (nullable until booked)

    @Column(name = "joined_at")
    private LocalDateTime joinedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SlotStatus status = SlotStatus.OPEN;

    @Version
    @Column(name = "version")
    private Long version; // optimistic locking

    @PrePersist
    protected void onCreate() {
        if (preferredOrder == null || preferredOrder.isEmpty()) {
            preferredOrder = defaultPreferredOrder();
        }
    }

    private static List<PlayerType> defaultPreferredOrder() {
        List<PlayerType> l = new ArrayList<>(4);
        l.add(PlayerType.GK);
        l.add(PlayerType.DEF);
        l.add(PlayerType.MID);
        l.add(PlayerType.FWD);
        return l;
    }

}

