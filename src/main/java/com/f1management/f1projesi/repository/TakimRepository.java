package com.f1management.f1projesi.repository;

import com.f1management.f1projesi.model.Takim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TakimRepository extends JpaRepository<Takim, Long> {
    
    List<Takim> findAllByOrderByToplamPuanDesc();
}