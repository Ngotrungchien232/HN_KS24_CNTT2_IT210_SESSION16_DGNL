package com.session16_dgnl.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "rarity")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false)
    private Double dropRate;

    @OneToMany(mappedBy = "rarity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GameItem> gameItems;
}
