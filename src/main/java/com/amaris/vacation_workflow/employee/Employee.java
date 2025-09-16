package com.amaris.vacation_workflow.employee;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {
    @Id
    private String id;  // e.g., "emp1"
    private String name;
    private String email;
    private int vacationDays;
}
