package com.example.cw.service;

import com.example.cw.model.UsedDetail;
import com.example.cw.repository.UsedDetailRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsedDetailService {

    private final UsedDetailRepository usedDetailRepository;

    public UsedDetailService(UsedDetailRepository usedDetailRepository) {
        this.usedDetailRepository = usedDetailRepository;
    }

    public List<UsedDetail> findAll() {
        return usedDetailRepository.findAll();
    }

    public Optional<UsedDetail> findById(Long id) {
        return usedDetailRepository.findById(id);
    }

    public UsedDetail save(UsedDetail usedDetail) {
        return usedDetailRepository.save(usedDetail);
    }

    public void delete(Long id) {
        usedDetailRepository.deleteById(id);
    }
}