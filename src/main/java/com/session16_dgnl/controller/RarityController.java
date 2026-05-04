package com.session16_dgnl.controller;

import com.session16_dgnl.model.Rarity;
import com.session16_dgnl.service.RarityService;
import com.session16_dgnl.validation.RarityValidator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rarity")
public class RarityController {
    private final RarityService rarityService;
    private final RarityValidator rarityValidator;

    public RarityController(RarityService rarityService, RarityValidator rarityValidator) {
        this.rarityService = rarityService;
        this.rarityValidator = rarityValidator;
    }

    @GetMapping
    public String listRarities(Model model) {
        model.addAttribute("rarities", rarityService.getAllRarities());
        return "rarity/list";
    }


    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("rarity", new Rarity());
        return "rarity/form";
    }

    @GetMapping("/edit/{id}")
    public String editRarity(@PathVariable Long id, Model model) {
        Rarity rarity = rarityService.getRarityById(id);
        model.addAttribute("rarity", rarity);
        return "rarity/form";
    }

    @PostMapping("/save")
    public String saveRarity(@ModelAttribute Rarity rarity, BindingResult result) {
        rarityValidator.validate(rarity, result);
        if (result.hasErrors()) {
            return "rarity/form";
        }
        rarityService.saveRarity(rarity);
        return "redirect:/rarity";
    }

    @GetMapping("/delete/{id}")
    public String deleteRarity(@PathVariable Long id) {
        rarityService.deleteRarity(id);
        return "redirect:/rarity";
    }
}
