package com.example.multilang.controller;

import com.example.multilang.entity.Language;
import com.example.multilang.service.LanguageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Locale;

@Controller
public class HomeController {

    private final LanguageService languageService;

    @Autowired
    public HomeController(LanguageService languageService) {
        this.languageService = languageService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/about")
    public String about(
            @RequestParam(value = "lang", required = false) String lang,
            Locale locale,
            Model model) {
        
        String languageId = (lang != null && !lang.isEmpty()) ? lang : locale.getLanguage();
        List<Language> languages = languageService.getAllLanguages();
        
        model.addAttribute("languages", languages);
        model.addAttribute("currentLang", languageId);
        
        return "about";
    }

    @GetMapping("/contact")
    public String contact(
            @RequestParam(value = "lang", required = false) String lang,
            Locale locale,
            Model model) {
        
        String languageId = (lang != null && !lang.isEmpty()) ? lang : locale.getLanguage();
        List<Language> languages = languageService.getAllLanguages();
        
        model.addAttribute("languages", languages);
        model.addAttribute("currentLang", languageId);
        
        return "contact";
    }
}