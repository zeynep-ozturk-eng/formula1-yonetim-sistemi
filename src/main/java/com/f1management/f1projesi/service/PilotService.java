package com.f1management.f1projesi.service;

import com.f1management.f1projesi.model.Pilot;
import com.f1management.f1projesi.repository.PilotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PilotService {

    @Autowired
    private PilotRepository pilotRepository;

    public List<Pilot> tumPilotlar() {
        return pilotRepository.findAll();
    }

    public void pilotKaydet(Pilot pilot) {
        pilotRepository.save(pilot);
    }

    public void pilotSil(Long id) {
        pilotRepository.deleteById(id);
    }

	
}