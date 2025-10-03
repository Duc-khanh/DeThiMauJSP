package com.codegym.repository;


import com.codegym.model.Homestay;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomestayRepository extends JpaRepository<Homestay, Integer> {
}
