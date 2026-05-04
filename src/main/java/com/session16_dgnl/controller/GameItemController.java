package com.session16_dgnl.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.session16_dgnl.model.GameItem;
import com.session16_dgnl.service.FileUploadService;
import com.session16_dgnl.service.GameItemService;
import com.session16_dgnl.service.RarityService;
import com.session16_dgnl.validation.GameItemValidator;

import java.io.IOException;

@Controller
@RequestMapping("/gameitem")
public class GameItemController {

    private final GameItemService gameItemService;
    private final RarityService rarityService;
    private final FileUploadService fileUploadService;
    private final GameItemValidator gameItemValidator;

    private static final int PAGE_SIZE = 5;

    public GameItemController(GameItemService gameItemService,
                              RarityService rarityService,
                              FileUploadService fileUploadService,
                              GameItemValidator gameItemValidator) {
        this.gameItemService = gameItemService;
        this.rarityService = rarityService;
        this.fileUploadService = fileUploadService;
        this.gameItemValidator = gameItemValidator;
    }

    // LIST + SEARCH + PAGING
    @GetMapping("/list")
    public String listGameItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long rarity,
            Model model) {

        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<GameItem> gameItems = gameItemService.searchGameItems(search, rarity, pageable);

        model.addAttribute("gameItems", gameItems);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", gameItems.getTotalPages());
        model.addAttribute("search", search);
        model.addAttribute("rarities", rarityService.getAllRarities());
        model.addAttribute("selectedRarity", rarity);

        return "gameitem/list";
    }

    // FORM ADD
    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("gameItem", new GameItem());
        model.addAttribute("rarities", rarityService.getAllRarities());
        return "gameitem/form";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String editGameItem(@PathVariable Long id, Model model) {
        GameItem gameItem = gameItemService.getGameItemById(id);

        if (gameItem == null) {
            return "redirect:/gameitem/list";
        }

        model.addAttribute("gameItem", gameItem);
        model.addAttribute("rarities", rarityService.getAllRarities());
        return "gameitem/form";
    }

    // SAVE
    @PostMapping("/save")
    public String saveGameItem(@Valid @ModelAttribute GameItem gameItem,
                               BindingResult result,
                               @RequestParam(required = false) MultipartFile imageFile,
                               Model model) throws IOException {

        gameItemValidator.validate(gameItem, result);

        if (result.hasErrors()) {
            model.addAttribute("rarities", rarityService.getAllRarities());
            return "gameitem/form";
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            if (gameItem.getItemImage() != null) {
                fileUploadService.deleteFile(gameItem.getItemImage());
            }
            String imagePath = fileUploadService.uploadFile(imageFile);
            gameItem.setItemImage(imagePath);
        }

        gameItemService.saveGameItem(gameItem);
        return "redirect:/gameitem/list";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteGameItem(@PathVariable Long id) {
        GameItem gameItem = gameItemService.getGameItemById(id);

        if (gameItem != null && gameItem.getItemImage() != null) {
            try {
                fileUploadService.deleteFile(gameItem.getItemImage());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        gameItemService.deleteGameItem(id);
        return "redirect:/gameitem/list";
    }
}