package com.example.lab9.service;

import com.example.lab9.entity.Country;

import java.util.List;

public interface CountryService {
    List<Country> findAll();
    Country save(Country country);
    Country findById(Long id);
}
