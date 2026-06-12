package com.f1management.f1projesi.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.f1management.f1projesi.model.Kullanici;
import com.f1management.f1projesi.repository.KullaniciRepository;

@Component
public class VeriBaslatici implements CommandLineRunner {

    @Autowired
    private KullaniciRepository kullaniciRepo;

    @Autowired
    private PasswordEncoder sifreleleyici;

    @Override
    public void run(String... args) {

       
        if (kullaniciRepo.findByKullaniciAdi("admin").isEmpty()) {
            Kullanici yonetici = new Kullanici();
            yonetici.setKullaniciAdi("admin");
            yonetici.setSifre(sifreleleyici.encode("admin123")); 
            yonetici.setRol("ADMIN");
            kullaniciRepo.save(yonetici);
            System.out.println("Admin kullanıcısı oluşturuldu.");
        }
    }
}