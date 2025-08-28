package com.example.cw.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Used_Details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UsedDetail {
    @ManyToOne
    @JoinColumn(name = "Repair_ID")
    private Repair repair;

    @ManyToOne
    @JoinColumn(name = "Details_ID")
    private Detail detail;

    @Column(name = "Quantity", nullable = false)
    private int quantity;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

}
