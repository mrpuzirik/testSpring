package com.example.cw.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "Ordered_Details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class OrderedDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Details_ID")
    private Detail detail;

    @Column(name = "Quantity", nullable = false)
    private int quantity;

    @Column(name = "Order_Date", nullable = false)
    private LocalDate orderDate;

    @Column(name = "Status", nullable = false)
    private String status;
}
