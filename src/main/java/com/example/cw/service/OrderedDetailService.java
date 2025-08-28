package com.example.cw.service;

import com.example.cw.model.OrderedDetail;
import com.example.cw.repository.OrderedDetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderedDetailService {

    private final OrderedDetailRepository orderedDetailRepository;

    public OrderedDetailService(OrderedDetailRepository orderedDetailRepository) {
        this.orderedDetailRepository = orderedDetailRepository;
    }

    public List<OrderedDetail> findAll() {
        return orderedDetailRepository.findAll();
    }

    public Optional<OrderedDetail> findById(Long id) {
        return orderedDetailRepository.findById(id);
    }

    public OrderedDetail save(OrderedDetail orderedDetail) {
        return orderedDetailRepository.save(orderedDetail);
    }

    public void delete(Long id) {
        orderedDetailRepository.deleteById(id);
    }
}
