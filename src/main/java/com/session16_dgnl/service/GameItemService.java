package com.session16_dgnl.service;

import com.session16_dgnl.model.GameItem;
import com.session16_dgnl.repository.GameItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameItemService {
    private final GameItemRepository gameItemRepository;

    public GameItemService(GameItemRepository gameItemRepository) {
        this.gameItemRepository = gameItemRepository;
    }

    public Page<GameItem> getAllGameItems(Pageable pageable) {
        return gameItemRepository.findAll(pageable);
    }

    public Page<GameItem> searchGameItems(String itemName, Long rarityId, Pageable pageable) {
        if (itemName == null || itemName.isEmpty()) {
            if (rarityId != null && rarityId > 0) {
                return gameItemRepository.findByRarityId(rarityId, pageable);
            }
            return gameItemRepository.findAll(pageable);
        }
        if (rarityId != null && rarityId > 0) {
            return gameItemRepository.findByItemNameContainingIgnoreCaseAndRarityId(
                    itemName, rarityId, pageable);
        }
        return gameItemRepository.findByItemNameContainingIgnoreCase(itemName, pageable);
    }

    public GameItem getGameItemById(Long id) {
        return gameItemRepository.findById(id).orElse(null);
    }

    public void saveGameItem(GameItem gameItem) {
        gameItemRepository.save(gameItem);
    }

    public void deleteGameItem(Long id) {
        gameItemRepository.deleteById(id);
    }

    public long countGameItems() {
        return gameItemRepository.count();
    }
}
