package com.f1management.f1projesi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.f1management.f1projesi.model.Kullanici;
import com.f1management.f1projesi.repository.KullaniciRepository;

@Service
public class KullaniciDetayService implements UserDetailsService {

    @Autowired
    private KullaniciRepository kullaniciRepo;

    @Override
    public UserDetails loadUserByUsername(String kullaniciAdi) throws UsernameNotFoundException {

        Kullanici kullanici = kullaniciRepo.findByKullaniciAdi(kullaniciAdi)
            .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı: " + kullaniciAdi));

        return org.springframework.security.core.userdetails.User
            .withUsername(kullanici.getKullaniciAdi())
            .password(kullanici.getSifre())
            .roles(kullanici.getRol())
            .build();
    }
}
