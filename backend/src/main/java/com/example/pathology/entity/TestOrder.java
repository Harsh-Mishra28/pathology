package com.example.pathology.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class TestOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String orderNumber;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String patientPhone;

    @ManyToOne(optional = false)
    @JoinColumn(name = "test_id", nullable = false)
    private PathologyTest selectedTest;

    @Column(nullable = false)
    private LocalDate orderDate;

    // Result fields
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    private String resultValue;
    private String technicianNotes;

    public enum OrderStatus {
        PENDING, COMPLETED
    }
}
