package com.f1management.f1projesi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.f1management.f1projesi.model.Kullanici;

public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {
 Optional<Kullanici> findByKullaniciAdi(String kullaniciAdi);
}