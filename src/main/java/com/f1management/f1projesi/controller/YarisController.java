package com.f1management.f1projesi.controller;

import com.f1management.f1projesi.model.Yaris;
import com.f1management.f1projesi.service.YarisService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class YarisController {

    @Autowired
    private YarisService yarisService;

    @GetMapping("/yarislar")
    public String yarislar(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth != null && auth.isAuthenticated()
                          && !auth.getName().equals("anonymousUser");
        
        List<Yaris> yarislar = yarisService.tumYarislariGetir();

        long tamamlanan = yarislar.stream()
                .filter(y -> "TAMAMLANDI".equals(y.getDurum()))
                .count();
        
        model.addAttribute("isAdmin", isAdmin);
        model.addAttribute("yarislar", yarislar);
        model.addAttribute("tamamlananSayisi", tamamlanan);
        model.addAttribute("yeniYaris", new Yaris());
        return "yarislar";
    }

    @PostMapping("/yarislar/ekle")
    public String yarisEkle(@ModelAttribute Yaris yeniYaris,
                            RedirectAttributes redirectAttributes) {
        yarisService.yarisEkle(yeniYaris);
        redirectAttributes.addFlashAttribute("successMessage",
                "\"" + yeniYaris.getAd() + "\" takvime eklendi.");
        return "redirect:/yarislar";
    }

    @GetMapping("/yarislar/sil/{id}")
    public String sil(@PathVariable Long id,
                      RedirectAttributes redirectAttributes) {
        yarisService.yarisSil(id);
        redirectAttributes.addFlashAttribute("successMessage", "Yarış başarıyla silindi.");
        return "redirect:/yarislar";
    }
}