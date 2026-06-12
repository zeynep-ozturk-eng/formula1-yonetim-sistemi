package com.f1management.f1projesi.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import com.f1management.f1projesi.service.KullaniciDetayService;

@Configuration
@EnableWebSecurity
public class GuvenlikAyarlari {

    @Autowired
    private KullaniciDetayService kullaniciDetayServisi;

    @Bean
    public SecurityFilterChain guvenlikZinciri(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(yetki -> yetki
            	    .requestMatchers(
            	        "/giris",
            	        "/css/**", "/js/**",
            	        "/*.css", "/*.js",
            	        "/images/**",
            	        "/style.css", "/takim.css", "/yaris.css", 
            	        "/pilotlar", "/takimlar", "/yarislar",
            	        "/circuits", "/dashboard",
            	        "/api/external/**"
            	    ).permitAll()
            	    .requestMatchers(
            	        "/pilotlar/ekle", "/pilotlar/sil/**",
            	        "/takimlar/ekle", "/takimlar/sil/**",
            	        "/yarislar/ekle", "/yarislar/sil/**"
            	    ).authenticated()  
            	    .anyRequest().permitAll()  
            	)
            .formLogin(form -> form
                .loginPage("/giris")
                .loginProcessingUrl("/giris")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(cikis -> cikis
                .logoutSuccessUrl("/giris?cikisYapildi")
            );
        return http.build();
    }    
    @Bean
    public PasswordEncoder sifreleleyici() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager kimlikDogrulamaYoneticisi(
            AuthenticationConfiguration ayarlar) throws Exception {
        return ayarlar.getAuthenticationManager();
    }
}