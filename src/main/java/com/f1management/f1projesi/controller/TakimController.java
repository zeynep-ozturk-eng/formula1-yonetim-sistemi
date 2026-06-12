package com.f1management.f1projesi.controller;

import com.f1management.f1projesi.model.Takim;
import com.f1management.f1projesi.service.TakimService;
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
public class TakimController {

    @Autowired
    private TakimService takimService;

    @GetMapping("/takimlar")
    public String takimlar(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth != null && auth.isAuthenticated()
                          && !auth.getName().equals("anonymousUser");
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("takimlar", takimService.tumTakimlar());
        model.addAttribute("yeniTakim", new Takim());
        return "takimlar";
    }

    @PostMapping("/takimlar/ekle")
    public String ekle(@ModelAttribute("yeniTakim") Takim takim) {
        takimService.takimKaydet(takim);
        return "redirect:/takimlar";
    }

    @GetMapping("/takimlar/sil/{id}")
    public String sil(@PathVariable Long id) {
        takimService.takimSil(id);
        return "redirect:/takimlar";
    }
}