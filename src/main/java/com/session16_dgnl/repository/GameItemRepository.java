package com.session16_dgnl.repository;

import com.session16_dgnl.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameItemRepository extends JpaRepository<GameItem, Long> {
    Page<GameItem> findByItemNameContainingIgnoreCaseAndRarityId(
            String itemName, Long rarityId, Pageable pageable);

    Page<GameItem> findByItemNameContainingIgnoreCase(String itemName, Pageable pageable);

    Page<GameItem> findByRarityId(Long rarityId, Pageable pageable);
}
