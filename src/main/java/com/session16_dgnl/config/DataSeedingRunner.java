package com.session16_dgnl.config;

import com.session16_dgnl.model.GameItem;
import com.session16_dgnl.model.Rarity;
import com.session16_dgnl.repository.GameItemRepository;
import com.session16_dgnl.repository.RarityRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataSeedingRunner implements CommandLineRunner {
    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;

    public DataSeedingRunner(RarityRepository rarityRepository, GameItemRepository gameItemRepository) {
        this.rarityRepository = rarityRepository;
        this.gameItemRepository = gameItemRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (gameItemRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        // Create Rarity
        Rarity immortal = new Rarity();
        immortal.setName("Immortal");
        immortal.setDropRate(0.1);
        Rarity immortalSaved = rarityRepository.save(immortal);

        Rarity legendary = new Rarity();
        legendary.setName("Legendary");
        legendary.setDropRate(0.5);
        Rarity legendarySaved = rarityRepository.save(legendary);

        Rarity covert = new Rarity();
        covert.setName("Covert");
        covert.setDropRate(1.5);
        Rarity covertSaved = rarityRepository.save(covert);
// dữ liệu mẫu

        createGameItem("Dragon Lore Skin", "CS:GO", 5000.0, LocalDate.now(), immortalSaved);
        createGameItem("Souvenir Dragon Lore", "CS:GO", 10000.0, LocalDate.now().minusMonths(1), immortalSaved);
        createGameItem("Karambit Fade", "CS:GO", 2000.0, LocalDate.now().minusMonths(2), immortalSaved);
        createGameItem("M9 Bayonet Fade", "CS:GO", 1800.0, LocalDate.now().minusMonths(3), immortalSaved);


        createGameItem("Akali K/DA Skin", "League of Legends", 1350.0, LocalDate.now(), legendarySaved);
        createGameItem("Prestige Edition Skin", "League of Legends", 2200.0, LocalDate.now().minusMonths(1), legendarySaved);
        createGameItem("Pulsefire Ekko", "League of Legends", 1820.0, LocalDate.now().minusMonths(2), legendarySaved);
        createGameItem("Star Guardian Jinx", "League of Legends", 1550.0, LocalDate.now().minusMonths(3), legendarySaved);


        createGameItem("T-Side Bomb", "Valorant", 199.0, LocalDate.now(), covertSaved);
        createGameItem("Sovereign Phantom", "Valorant", 2475.0, LocalDate.now().minusMonths(1), covertSaved);
        createGameItem("Reaver Guardian", "Valorant", 1799.0, LocalDate.now().minusMonths(2), covertSaved);
        createGameItem("Elderflame Vandal", "Valorant", 2475.0, LocalDate.now().minusMonths(3), covertSaved);
    }

    private void createGameItem(String name, String gameTitle, Double price, LocalDate date, Rarity rarity) {
        GameItem item = new GameItem();
        item.setItemName(name);
        item.setGameTitle(gameTitle);
        item.setMarketPrice(price);
        item.setDropDate(date);
        item.setRarity(rarity);
        item.setIsTradeable(true);
        item.setItemImage("/uploads/default.png");
        gameItemRepository.save(item);
    }
}
