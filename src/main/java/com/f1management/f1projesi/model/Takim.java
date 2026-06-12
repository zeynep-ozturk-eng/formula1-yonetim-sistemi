package com.f1management.f1projesi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "takimlar")
public class Takim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "takim_adi", nullable = false)
    private String takimAdi;

    @Column(name = "takim_patronu")
    private String takimPatronu;

    @Column(name = "surucu_1")
    private String surucu1; 

    @Column(name = "surucu_2")
    private String surucu2; 

    @Column(name = "motor")
    private String motor; 

    @Column(name = "takim_rengi")
    private String takimRengi; 

    @Column(name = "takim_rengi_koyu")
    private String takimRengiKoyu; 

    @Column(name = "toplam_puan")
    private Integer toplamPuan = 0;

    @Column(name = "arac_resmi")
    private String aracResmi; 


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTakimAdi() { return takimAdi; }
    public void setTakimAdi(String takimAdi) { this.takimAdi = takimAdi; }

    public String getTakimPatronu() { return takimPatronu; }
    public void setTakimPatronu(String takimPatronu) { this.takimPatronu = takimPatronu; }

    public String getSurucu1() { return surucu1; }
    public void setSurucu1(String surucu1) { this.surucu1 = surucu1; }

    public String getSurucu2() { return surucu2; }
    public void setSurucu2(String surucu2) { this.surucu2 = surucu2; }

    public String getMotor() { return motor; }
    public void setMotor(String motor) { this.motor = motor; }

    public String getTakimRengi() { return takimRengi; }
    public void setTakimRengi(String takimRengi) { this.takimRengi = takimRengi; }

    public String getTakimRengiKoyu() { return takimRengiKoyu; }
    public void setTakimRengiKoyu(String takimRengiKoyu) { this.takimRengiKoyu = takimRengiKoyu; }

    public Integer getToplamPuan() { return toplamPuan; }
    public void setToplamPuan(Integer toplamPuan) { this.toplamPuan = toplamPuan; }
    
    public String getAracResmi() { return aracResmi; }
    public void setAracResmi(String aracResmi) { this.aracResmi = aracResmi; }
}