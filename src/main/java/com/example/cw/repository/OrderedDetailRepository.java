package com.example.cw.repository;

import com.example.cw.model.OrderedDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderedDetailRepository extends JpaRepository<OrderedDetail, Long> {
}