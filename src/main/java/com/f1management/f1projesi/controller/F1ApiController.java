package com.f1management.f1projesi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import ch.qos.logback.core.model.Model;

@Controller
@CrossOrigin(origins = "*")
public class F1ApiController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/dashboard")
    public String openDashboard() {
        return "dashboard";
    }

    @GetMapping("/api/external/standings")
    @ResponseBody 
    public Object getDriverStandings(@RequestParam(defaultValue = "2024") String year) {
        String url = "https://api.jolpi.ca/ergast/f1/" + year + "/driverStandings.json";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"Jolpica API hatası: " + e.getMessage() + "\"}";
        }
    }

    @GetMapping("/api/external/weather")
    @ResponseBody
    public Object getWeatherData(@RequestParam(defaultValue = "9158") String sessionKey) {
        String url = "https://api.openf1.org/v1/weather?session_key=" + sessionKey;
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"OpenF1 API hatası: " + e.getMessage() + "\"}";
        }
    }
    
    @GetMapping("/api/external/latest-session")
    @ResponseBody
    public Object getLatestSession() {
        String url = "https://api.openf1.org/v1/sessions?year=2026";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }
    
    @GetMapping("/api/external/last-race")
    @ResponseBody
    public Object getLastRaceResult() {
        String url = "https://api.jolpi.ca/ergast/f1/2026/last/results.json";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }

    @GetMapping("/api/external/champion")
    @ResponseBody
    public Object getLastChampion() {
        String url = "https://api.jolpi.ca/ergast/f1/2025/driverStandings/1.json";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }
    


    @GetMapping("/circuits")
    public String openCircuits() {
        return "pistler-arabalar";
    }

    @GetMapping("/api/external/circuits")
    @ResponseBody
    public Object getCircuits() {
        String url = "https://api.jolpi.ca/ergast/f1/2026/circuits.json";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }

    @GetMapping("/api/external/constructors")
    @ResponseBody
    public Object getConstructors() {
        String url = "https://api.jolpi.ca/ergast/f1/2026/constructors.json";
        try {
            return restTemplate.getForObject(url, Object.class);
        } catch (Exception e) {
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }
}