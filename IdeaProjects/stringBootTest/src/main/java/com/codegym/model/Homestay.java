package com.codegym.model;
import jakarta.persistence.*;


@Entity
@Table(name = "homestay")
public class Homestay {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maHomestay;

    private String tenHomestay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "maThanhPho")
    private City thanhPho;

    private Integer soPhongNgu;
    private Double gia;
    private Integer soPhongVeSinh;
    private String moTa;





    public Homestay() {
    }

    public Homestay(String tenHomestay, City thanhPho, int soPhongNgu, Double gia, int soPhongVeSinh, String moTa) {
        this.tenHomestay = tenHomestay;
        this.thanhPho = thanhPho;
        this.soPhongNgu = soPhongNgu;
        this.gia = gia;
        this.soPhongVeSinh = soPhongVeSinh;
        this.moTa = moTa;
    }

    public Homestay(int maHomestay, String tenHomestay, City thanhPho, int soPhongNgu, Double gia, int soPhongVeSinh, String moTa) {
        this.maHomestay = maHomestay;
        this.tenHomestay = tenHomestay;
        this.thanhPho = thanhPho;
        this.soPhongNgu = soPhongNgu;
        this.gia = gia;
        this.soPhongVeSinh = soPhongVeSinh;
        this.moTa = moTa;
    }

    public int getMaHomestay() {
        return maHomestay;
    }

    public void setMaHomestay(int maHomestay) {
        this.maHomestay = maHomestay;
    }

    public String getTenHomestay() {
        return tenHomestay;
    }

    public void setTenHomestay(String tenHomestay) {
        this.tenHomestay = tenHomestay;
    }

    public City getThanhPho() {
        return thanhPho;
    }

    public void setThanhPho(City thanhPho) {
        this.thanhPho = thanhPho;
    }

    public int getSoPhongNgu() {
        return soPhongNgu;
    }

    public void setSoPhongNgu(int soPhongNgu) {
        this.soPhongNgu = soPhongNgu;
    }

    public Double getGia() {
        return gia;
    }

    public void setGia(Double gia) {
        this.gia = gia;
    }

    public int getSoPhongVeSinh() {
        return soPhongVeSinh;
    }

    public void setSoPhongVeSinh(int soPhongVeSinh) {
        this.soPhongVeSinh = soPhongVeSinh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    @Override
    public String toString() {
        return "Homestay{" +
                "maHomestay=" + maHomestay +
                ", tenHomestay='" + tenHomestay + '\'' +
                ", thanhPho=" + thanhPho +
                ", soPhongNgu=" + soPhongNgu +
                ", gia=" + gia +
                ", soPhongVeSinh=" + soPhongVeSinh +
                ", moTa='" + moTa + '\'' +
                '}';
    }
}
