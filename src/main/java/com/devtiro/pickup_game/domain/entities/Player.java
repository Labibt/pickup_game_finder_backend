package com.devtiro.pickup_game.domain.entities;

import jakarta.persistence.*;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "players", uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_playertype", columnNames = {"user_id", "playertype"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlayerType playertype;

//    @Column(nullable = false)
//    private String displayName; // nickname for this identity

    // Stats (updated after games)
    @Column(nullable = false)
    private int goalsScored;

    @Column(nullable = false)
    private int goalsConceded;

    @Column(nullable = false)
    private double rating; // computed by PlayerService.findRating()

    // Physical attributes
    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private double height; // in cm

    @Column(nullable = false)
    private double bmi;

}
