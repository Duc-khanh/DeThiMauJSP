package com.codegym.model;

import jakarta.persistence.*;


@Entity
@Table(name = "city")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maThanhPho;

    private String tenThanhPho;


    public City() {
    }

    public City(int maThanhPho, String tenThanhPho) {
        this.maThanhPho = maThanhPho;
        this.tenThanhPho = tenThanhPho;
    }

    public int getMaThanhPho() {
        return maThanhPho;
    }

    public void setMaThanhPho(int maThanhPho) {
        this.maThanhPho = maThanhPho;
    }

    public String getTenThanhPho() {
        return tenThanhPho;
    }

    public void setTenThanhPho(String tenThanhPho) {
        this.tenThanhPho = tenThanhPho;
    }

    @Override
    public String toString() {
        return "City{" +
                "maThanhPho=" + maThanhPho +
                ", tenThanhPho='" + tenThanhPho + '\'' +
                '}';
    }
}
