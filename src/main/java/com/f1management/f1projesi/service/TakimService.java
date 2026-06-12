package com.f1management.f1projesi.service;

import com.f1management.f1projesi.model.Takim;
import com.f1management.f1projesi.repository.TakimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TakimService {

    @Autowired
    private TakimRepository takimRepository;


    public List<Takim> tumTakimlar() {
        return takimRepository.findAll();
    }

    public void takimKaydet(Takim takim) {
        takimRepository.save(takim);
    }

    public void takimSil(Long id) {
        takimRepository.deleteById(id);
    }

}