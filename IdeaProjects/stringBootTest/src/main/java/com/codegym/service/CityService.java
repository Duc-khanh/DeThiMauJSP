package com.codegym.service;


import com.codegym.model.City;
import com.codegym.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {

    @Autowired
    private CityRepository cityRepository;

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public Optional<City> getCityById(int id) {
        return cityRepository.findById(id);
    }

    public void saveCity(City city) {
        cityRepository.save(city);
    }

    public void deleteCity(int id) {
        cityRepository.deleteById(id);
    }
}

