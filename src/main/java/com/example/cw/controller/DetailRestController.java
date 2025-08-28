package com.example.cw.controller;

import com.example.cw.model.Detail;
import com.example.cw.service.DetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/details")
public class DetailRestController {

    private final DetailService detailService;

    public DetailRestController(DetailService detailService) {
        this.detailService = detailService;
    }

    @GetMapping
    public List<Detail> getAll() {
        return detailService.findAll();
    }

    @GetMapping("/{id}")
    public Detail getById(@PathVariable Long id) {
        return detailService.findById(id).orElse(null);
    }

    @PostMapping
    public Detail create(@RequestBody Detail detail) {
        return detailService.save(detail);
    }

    @PutMapping("/{id}")
    public Detail update(@PathVariable Long id, @RequestBody Detail detail) {
        detail.setId(id);
        return detailService.save(detail);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        detailService.delete(id);
    }
}
