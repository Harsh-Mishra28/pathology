package com.example.pathology.dto;

import lombok.Data;

@Data
public class TestOrderDto {
    private String patientName;
    private String patientPhone;
    private Long testId;
}
