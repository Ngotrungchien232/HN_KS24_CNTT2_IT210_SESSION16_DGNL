package com.session16_dgnl.repository;

import com.session16_dgnl.model.Rarity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RarityRepository extends JpaRepository<Rarity, Long> {
    Rarity findByName(String name);
}
