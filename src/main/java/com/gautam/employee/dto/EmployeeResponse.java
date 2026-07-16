package com.gautam.employee.dto;

import java.time.LocalDate;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String department;

    private Double salary;

    private String position;

    private LocalDate dateOfJoining;
}