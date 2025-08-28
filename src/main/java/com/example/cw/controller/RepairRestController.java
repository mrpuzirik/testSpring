package com.example.cw.controller;

import com.example.cw.model.Repair;
import com.example.cw.service.RepairService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repairs")
public class RepairRestController {

    private final RepairService repairService;

    public RepairRestController(RepairService repairService) {
        this.repairService = repairService;
    }

    @GetMapping
    public List<Repair> getAll() {
        return repairService.findAll();
    }

    @GetMapping("/{id}")
    public Repair getById(@PathVariable Long id) {
        return repairService.findById(id).orElse(null);
    }

    @PostMapping
    public Repair create(@RequestBody Repair repair) {
        return repairService.save(repair);
    }

    @PutMapping("/{id}")
    public Repair update(@PathVariable Long id, @RequestBody Repair repair) {
        repair.setId(id);
        return repairService.save(repair);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repairService.delete(id);
    }
}