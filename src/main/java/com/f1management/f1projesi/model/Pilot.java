package com.f1management.f1projesi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pilotlar")
public class Pilot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "adi", nullable = false)
    private String pilotAdi;

    @Column(name = "ulke")
    private String ulke;

    @Column(name = "yaris_numarasi")
    private Integer yarisNumarasi;

    @Column(name = "takim")
    private String takim;

    @Column(name = "toplam_puan")
    private Integer toplamPuan;

    @Column(name = "sampiyonluk_sayisi")
    private Integer sampiyonlukSayisi;

    @Column(name = "pilot_resmi")
    private String pilotResmi;

    @Column(name = "takim_rengi")
    private String takimRengi;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPilotAdi() { return pilotAdi; }
    public void setPilotAdi(String pilotAdi) { this.pilotAdi = pilotAdi; }

    public String getUlke() { return ulke; }
    public void setUlke(String ulke) { this.ulke = ulke; }

    public Integer getYarisNumarasi() { return yarisNumarasi; }
    public void setYarisNumarasi(Integer yarisNumarasi) { this.yarisNumarasi = yarisNumarasi; }

    public String getTakim() { return takim; }
    public void setTakim(String takim) { this.takim = takim; }

    public Integer getToplamPuan() { return toplamPuan; }
    public void setToplamPuan(Integer toplamPuan) { this.toplamPuan = toplamPuan; }

    public Integer getSampiyonlukSayisi() { return sampiyonlukSayisi; }
    public void setSampiyonlukSayisi(Integer sampiyonlukSayisi) { this.sampiyonlukSayisi = sampiyonlukSayisi; }

    public String getPilotResmi() { return pilotResmi; }
    public void setPilotResmi(String pilotResmi) { this.pilotResmi = pilotResmi; }

    public String getTakimRengi() { return takimRengi; }
    public void setTakimRengi(String takimRengi) { this.takimRengi = takimRengi; }
}