package com.f1management.f1projesi.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Yarislar")
public class Yaris {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "yaris_adi")
    private String ad;

    @Column(name = "tur_sayisi")
    private Integer turSayisi;

    @Column(name = "mesafe_km")
    private Double mesafeKm;

    @Column(name = "durum")
    private String durum = "PLANLANMIS";

    @Column(name = "yaris_tarihi")
    private LocalDate tarihi;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }
    public Integer getTurSayisi() { return turSayisi; }
    public void setTurSayisi(Integer turSayisi) { this.turSayisi = turSayisi; }
    public Double getMesafeKm() { return mesafeKm; }
    public void setMesafeKm(Double mesafeKm) { this.mesafeKm = mesafeKm; }
    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
    public LocalDate getTarihi() { return tarihi; }
    public void setTarihi(LocalDate tarihi) { this.tarihi = tarihi; }
}