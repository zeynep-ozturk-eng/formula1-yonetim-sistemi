package com.f1management.f1projesi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pistler")
public class Pist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pist_adi", nullable = false)
    private String pistAdi;

    @Column(name = "ulke")
    private String ulke;

    @Column(name = "uzunluk_km")
    private Double uzunlukKm; 

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPistAdi() { return pistAdi; }
    public void setPistAdi(String pistAdi) { this.pistAdi = pistAdi; }

    public String getUlke() { return ulke; }
    public void setUlke(String ulke) { this.ulke = ulke; }

    public Double getUzunlukKm() { return uzunlukKm; }
    public void setUzunlukKm(Double uzunlukKm) { this.uzunlukKm = uzunlukKm; }
}