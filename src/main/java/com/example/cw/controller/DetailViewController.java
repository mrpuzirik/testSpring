package com.example.cw.controller;

import com.example.cw.model.Detail;
import com.example.cw.service.DetailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/details")
public class DetailViewController {

    private final DetailService detailService;

    public DetailViewController(DetailService detailService) {
        this.detailService = detailService;
    }

    @GetMapping
    public String getAllDetails(Model model) {
        model.addAttribute("details", detailService.findAll());
        return "details";  // Створити сторінку details.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("detail", new Detail());
        return "detail-form";  // Створити сторінку detail-form.html
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("detail", detailService.findById(id).orElse(null));
        return "detail-form";  // Створити сторінку detail-form.html
    }

    @PostMapping
    public String saveDetail(@ModelAttribute Detail detail) {
        detailService.save(detail);
        return "redirect:/details";
    }

    @GetMapping("/delete/{id}")
    public String deleteDetail(@PathVariable Long id) {
        detailService.delete(id);
        return "redirect:/details";
    }
}
