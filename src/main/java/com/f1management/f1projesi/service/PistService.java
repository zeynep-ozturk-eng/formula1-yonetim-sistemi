package com.f1management.f1projesi.service;

import com.f1management.f1projesi.model.Pist;
import com.f1management.f1projesi.repository.PistRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PistService {

    private final PistRepository pistRepository;

    public PistService(PistRepository pistRepository) {
        this.pistRepository = pistRepository;
    }

    public List<Pist> tumPistleriGetir() {
        return pistRepository.findAll();
    }

    public Pist pistKaydet(Pist pist) {
        return pistRepository.save(pist);
    }

    public Pist pistBul(Long id) {
        return pistRepository.findById(id).orElse(null);
    }

    public void pistSil(Long id) {
        pistRepository.deleteById(id);
    }
}