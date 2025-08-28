package com.example.cw.service;

import com.example.cw.model.Detail;
import com.example.cw.repository.DetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetailService {

    private final DetailRepository detailRepository;

    public DetailService(DetailRepository detailRepository) {
        this.detailRepository = detailRepository;
    }

    public List<Detail> findAll() {
        return detailRepository.findAll();
    }

    public Optional<Detail> findById(Long id) {
        return detailRepository.findById(id);
    }

    public Detail save(Detail detail) {
        return detailRepository.save(detail);
    }

    public void delete(Long id) {
        detailRepository.deleteById(id);
    }
}
