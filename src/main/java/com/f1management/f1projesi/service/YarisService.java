package com.f1management.f1projesi.service;

import com.f1management.f1projesi.model.Yaris;
import com.f1management.f1projesi.repository.YarisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class YarisService {

    @Autowired
    private YarisRepository yarisRepository;

    public List<Yaris> tumYarislariGetir() {
        return yarisRepository.findAll();
    }

    public void yarisEkle(Yaris yaris) {
        yarisRepository.save(yaris);
    }

    public void yarisSil(Long id) {
        yarisRepository.deleteById(id);
    }


}