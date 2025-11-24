package com.example.lab9.controller;

import com.example.lab9.entity.Country;
import com.example.lab9.repository.CountryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CountryController {

    private final CountryRepository countryRepository;

    public CountryController(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @GetMapping("/countries")
    public String listCountries(Model model) {
        model.addAttribute("countries", countryRepository.findAll());
        return "countries"; // шаблон countries.html
    }

    @GetMapping("/countries/new")
    public String showCreateForm(Model model) {
        model.addAttribute("country", new Country());
        return "country-form"; // сделаешь country-form.html
    }

    @PostMapping("/countries")
    public String createCountry(@ModelAttribute Country country) {
        countryRepository.save(country);
        return "redirect:/countries";
    }
}
