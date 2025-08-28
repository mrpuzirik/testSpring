package com.example.cw.controller;

import com.example.cw.model.Repair;
import com.example.cw.service.CarService;
import com.example.cw.service.DetailService;
import com.example.cw.service.RepairService;
import com.example.cw.service.UsedDetailService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/repairs")
public class RepairViewController {

    private final RepairService repairService;
    private final CarService carService;
    private final DetailService detailService;

    public RepairViewController(RepairService repairService, CarService carService, DetailService detailService) {
        this.repairService = repairService;
        this.carService = carService;
        this.detailService = detailService;
    }

    @GetMapping
    public String getAllRepairs(Model model) {
        model.addAttribute("repairs", repairService.findAll());
        return "repairs";  // Створити сторінку repairs.html
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("repair", new Repair());
        model.addAttribute("cars", carService.findAll());
        model.addAttribute("details", detailService.findAll());
        return "repair-form";  // Створити сторінку repair-form.html
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("repair", repairService.findById(id).orElse(null));
        model.addAttribute("cars", carService.findAll());
        model.addAttribute("details", detailService.findAll());
        return "repair-form";  // Створити сторінку repair-form.html
    }

    @PostMapping
    public String saveRepair(@ModelAttribute Repair repair) {
        repairService.save(repair);
        return "redirect:/repairs";
    }

    @GetMapping("/delete/{id}")
    public String deleteRepair(@PathVariable Long id) {
        repairService.delete(id);
        return "redirect:/repairs";
    }
}
