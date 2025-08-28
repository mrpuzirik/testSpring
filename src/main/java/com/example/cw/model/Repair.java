package com.example.cw.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "Repair")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Repair {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "Car_ID")
    private Car car;

    @Column(name = "Start_Repair_Date", nullable = false)
    private LocalDate startRepairDate;

    @Column(name = "End_Repair_Date")
    private LocalDate endRepairDate;

    @Column(name = "Description", nullable = false)
    private String description;

    @Column(name = "Cost", nullable = false)
    private BigDecimal cost;

    @Column(name = "Warranty_Start")
    private LocalDate warrantyStart;

    @Column(name = "Warranty_End")
    private LocalDate warrantyEnd;

    @OneToMany(mappedBy = "repair", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UsedDetail> usedDetails;

    public String getFormattedUsedDetails() {
        if (usedDetails == null || usedDetails.isEmpty()) {
            return "—";
        }

        return usedDetails.stream()
                .map(ud -> ud.getDetail().getName() + " (" + ud.getQuantity() + ")")
                .collect(Collectors.joining(", "));
    }
}
