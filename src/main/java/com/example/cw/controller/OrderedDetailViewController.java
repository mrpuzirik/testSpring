package com.example.cw.controller;

import com.example.cw.model.OrderedDetail;
import com.example.cw.service.DetailService;
import com.example.cw.service.OrderedDetailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ordered-details")
public class OrderedDetailViewController {

    private final OrderedDetailService orderedDetailService;
    private final DetailService detailService;

    public OrderedDetailViewController(OrderedDetailService orderedDetailService, DetailService detailService) {
        this.orderedDetailService = orderedDetailService;
        this.detailService = detailService;
    }

    @GetMapping
    public String getAllOrderedDetails(Model model) {
        model.addAttribute("orderedDetails", orderedDetailService.findAll());
        return "ordered-details";  // Створити сторінку ordered-details.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("orderedDetail", new OrderedDetail());
        model.addAttribute("details", detailService.findAll());
        return "ordered-detail-form";  // Створити сторінку ordered-detail-form.html
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("orderedDetail", orderedDetailService.findById(id).orElse(null));
        model.addAttribute("details", detailService.findAll());
        return "ordered-detail-form";  // Створити сторінку ordered-detail-form.html
    }

    @PostMapping
    public String saveOrderedDetail(@ModelAttribute OrderedDetail orderedDetail) {
        orderedDetailService.save(orderedDetail);
        return "redirect:/ordered-details";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrderedDetail(@PathVariable Long id) {
        orderedDetailService.delete(id);
        return "redirect:/ordered-details";
    }
}
