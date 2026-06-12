package com.f1management.f1projesi.repository;

import com.f1management.f1projesi.model.Yaris;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YarisRepository extends JpaRepository<Yaris, Long> {
}