package com.spring.henallux.hecathlon.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LegalController {
    @GetMapping("/confidentialite")
    public String privacy(Model model) {
        return legalPage(model, "privacy", 7);
    }

    @GetMapping("/cookies")
    public String cookies(Model model) {
        return legalPage(model, "cookies", 3);
    }

    @GetMapping("/conditions-generales")
    public String terms(Model model) {
        return legalPage(model, "terms", 8);
    }

    @GetMapping("/mentions-legales")
    public String notice(Model model) {
        return legalPage(model, "notice", 5);
    }

    // Les textes sont dans les traductions : legal.<page>.<numéro>.title et legal.<page>.<numéro>.text
    private String legalPage(Model model, String page, int sectionCount) {
        model.addAttribute("title", "Hecathlon");
        model.addAttribute("page", page);
        model.addAttribute("sectionCount", sectionCount);
        return "legal";
    }
}
