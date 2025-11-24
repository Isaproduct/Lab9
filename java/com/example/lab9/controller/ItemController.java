package com.example.lab9.controller;

import com.example.lab9.entity.Item;
import com.example.lab9.entity.Country;
import com.example.lab9.repository.ItemRepository;
import com.example.lab9.repository.CountryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ItemController {

    private final ItemRepository itemRepository;
    private final CountryRepository countryRepository;

    public ItemController(ItemRepository itemRepository,
                          CountryRepository countryRepository) {
        this.itemRepository = itemRepository;
        this.countryRepository = countryRepository;
    }

    @GetMapping("/items")
    public String listItems(Model model) {
        List<Item> items = itemRepository.findAll();
        model.addAttribute("items", items);
        return "items"; // шаблон items.html
    }

    @GetMapping("/items/new")
    public String showCreateForm(Model model) {
        model.addAttribute("item", new Item());
        model.addAttribute("countries", countryRepository.findAll());
        return "item-form"; // сделаешь item-form.html
    }

    @PostMapping("/items")
    public String createItem(@ModelAttribute Item item,
                             @RequestParam("manufacturerId") Long manufacturerId) {
        Country manufacturer = countryRepository.findById(manufacturerId)
                .orElseThrow(() -> new IllegalArgumentException("Country not found: " + manufacturerId));

        item.setManufacturer(manufacturer);
        itemRepository.save(item);
        return "redirect:/items";
    }
}
