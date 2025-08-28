package com.example.cw.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class IndexController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("name", "Твоє ім’я");
        model.addAttribute("description", "Короткий опис про тебе: хто ти, чим займаєшся, твої інтереси.");
        return "index"; // index.html
    }
}