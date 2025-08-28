package com.example.cw.controller;

import com.example.cw.model.Repair;
import com.example.cw.model.Detail;
import com.example.cw.model.UsedDetail;
import com.example.cw.service.RepairService;
import com.example.cw.service.DetailService;
import com.example.cw.service.UsedDetailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping({"/used-details", "/repairs"})
public class UsedDetailViewController {

    private final UsedDetailService usedDetailService;
    private final RepairService repairService;
    private final DetailService detailService;

    public UsedDetailViewController(UsedDetailService usedDetailService, RepairService repairService, DetailService detailService) {
        this.usedDetailService = usedDetailService;
        this.repairService = repairService;
        this.detailService = detailService;
    }

    // Сторінка для додавання деталі до ремонту
    @GetMapping("/add/{repairId}")
    public String showAddDetailForm(@PathVariable Long repairId, Model model) {
        // Отримуємо ремонт
        Repair repair = repairService.findById(repairId).orElseThrow(() -> new RuntimeException("Repair not found"));

        // Отримуємо всі доступні деталі
        List<Detail> details = detailService.findAll();

        // Додаємо об'єкти в модель
        model.addAttribute("repair", repair);
        model.addAttribute("details", details);

        // Повертаємо сторінку з формою додавання деталі
        return "add-detail-form";  // Назва шаблону (add-detail-form.html)
    }

    // Збереження деталі
    @PostMapping("/add")
    public String saveUsedDetail(@RequestParam Long repairId, @RequestParam List<Long> detailIds, @RequestParam List<Integer> quantities) {
        Repair repair = repairService.findById(repairId).orElseThrow(() -> new RuntimeException("Repair not found"));
        for (int i = 0; i < detailIds.size(); i++) {
            Long detailId = detailIds.get(i);
            Integer quantity = quantities.get(i);

            Detail detail = detailService.findById(detailId).orElseThrow(() -> new RuntimeException("Detail not found"));

            UsedDetail usedDetail = new UsedDetail();
            usedDetail.setRepair(repair);
            usedDetail.setDetail(detail);
            usedDetail.setQuantity(quantity);

            usedDetailService.save(usedDetail);
        }

        return "redirect:/repairs";  // Перехід на сторінку ремонту
    }
}