package com.f1management.f1projesi.controller;

import com.f1management.f1projesi.model.Pilot;
import com.f1management.f1projesi.service.PilotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PilotController {

    @Autowired
    private PilotService pilotService;

    @GetMapping("/pilotlar")
    public String pilotlar(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth != null && auth.isAuthenticated()
                          && !auth.getName().equals("anonymousUser");
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("pilotlar", pilotService.tumPilotlar());
        model.addAttribute("yeniPilot", new Pilot());
        return "pilotlar";
    }

    @PostMapping("/pilotlar/ekle")
    public String ekle(@ModelAttribute("yeniPilot") Pilot pilot) {
        pilotService.pilotKaydet(pilot);
        return "redirect:/pilotlar"; 
    }

    @GetMapping("/pilotlar/sil/{id}")
    public String sil(@PathVariable Long id) {
        pilotService.pilotSil(id);
        return "redirect:/pilotlar";
    }
}