package com.amaris.vacation_workflow.vacation;

import lombok.Data;

@Data
public class VacationRequest {
    private String employeeId;
    private int days;
}
