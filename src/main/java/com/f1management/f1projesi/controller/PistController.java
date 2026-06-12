package com.f1management.f1projesi.controller;

import com.f1management.f1projesi.model.Pist;
import com.f1management.f1projesi.service.PistService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pistler")
public class PistController {

    private final PistService pistService;

    public PistController(PistService pistService) {
        this.pistService = pistService;
    }

    @GetMapping
    public String listele(Model model) {
        model.addAttribute("pistler", pistService.tumPistleriGetir());
        return "pist-listesi";
    }

    @GetMapping("/ekle")
    public String ekleFormu(Model model) {
        model.addAttribute("pist", new Pist());
        return "pist-ekle";
    }

    @PostMapping("/kaydet")
    public String kaydet(@ModelAttribute Pist pist) {
        pistService.pistKaydet(pist);
        return "redirect:/pistler";
    }
}