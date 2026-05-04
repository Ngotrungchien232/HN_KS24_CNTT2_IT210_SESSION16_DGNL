package com.session16_dgnl.service;

import com.session16_dgnl.model.Rarity;
import com.session16_dgnl.repository.RarityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RarityService {
    private final RarityRepository rarityRepository;

    public RarityService(RarityRepository rarityRepository) {
        this.rarityRepository = rarityRepository;
    }

    public List<Rarity> getAllRarities() {
        return rarityRepository.findAll();
    }

    public Rarity getRarityById(Long id) {
        return rarityRepository.findById(id).orElse(null);
    }

    public void saveRarity(Rarity rarity) {
        rarityRepository.save(rarity);
    }

    @Transactional
    public void deleteRarity(Long id) {
        Rarity rarity = rarityRepository.findById(id).orElse(null);
        if (rarity != null) {
            // Set rarity_id to null for all game items
            rarity.getGameItems().forEach(item -> item.setRarity(null));
            // Then delete rarity
            rarityRepository.deleteById(id);
        }
    }

    public long countRarities() {
        return rarityRepository.count();
    }
}
