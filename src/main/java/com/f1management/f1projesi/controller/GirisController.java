package com.f1management.f1projesi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GirisController {

    @GetMapping("/giris")
    public String girisGoster() {
        return "giris"; 
    }
    
    @Controller
    public class DashboardController {

        @GetMapping("/")
        public String dashboard() {
            return "dashboard";
        }
    }
    
}