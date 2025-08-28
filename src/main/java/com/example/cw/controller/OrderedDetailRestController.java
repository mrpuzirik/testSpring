package com.example.cw.controller;

import com.example.cw.model.OrderedDetail;
import com.example.cw.service.OrderedDetailService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordered-details")
public class OrderedDetailRestController {

    private final OrderedDetailService orderedDetailService;

    public OrderedDetailRestController(OrderedDetailService orderedDetailService) {
        this.orderedDetailService = orderedDetailService;
    }

    @GetMapping
    public List<OrderedDetail> getAll() {
        return orderedDetailService.findAll();
    }

    @GetMapping("/{id}")
    public OrderedDetail getById(@PathVariable Long id) {
        return orderedDetailService.findById(id).orElse(null);
    }

    @PostMapping
    public OrderedDetail create(@RequestBody OrderedDetail orderedDetail) {
        return orderedDetailService.save(orderedDetail);
    }

    @PutMapping("/{id}")
    public OrderedDetail update(@PathVariable Long id, @RequestBody OrderedDetail orderedDetail) {
        orderedDetail.setId(id);
        return orderedDetailService.save(orderedDetail);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        orderedDetailService.delete(id);
    }
}
