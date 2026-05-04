package com.session16_dgnl.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "game_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String itemName;

    @Column(nullable = false, length = 100)
    private String gameTitle;

    @Column(nullable = false)
    private Double marketPrice;

    @Column(nullable = false)
    private LocalDate dropDate;

    @Column(length = 255)
    private String itemImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;

    @Column(nullable = false)
    private Boolean isTradeable = true;
}
