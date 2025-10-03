package com.codegym.service;


import com.codegym.model.Homestay;
import com.codegym.repository.HomestayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HomestayService {

    @Autowired
    private HomestayRepository homestayRepository;

    public List<Homestay> getAllHomestays() {
        return homestayRepository.findAll();
    }

    public Optional<Homestay> getHomestayById(int id) {
        return homestayRepository.findById(id);
    }

    public void saveHomestay(Homestay homestay) {
        homestayRepository.save(homestay);

    }

    public void deleteHomestay(int id) {
        homestayRepository.deleteById(id);
    }
}

