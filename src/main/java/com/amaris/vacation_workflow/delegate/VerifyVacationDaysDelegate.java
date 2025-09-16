package com.amaris.vacation_workflow.delegate;

import com.amaris.vacation_workflow.employee.Employee;
import com.amaris.vacation_workflow.employee.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerifyVacationDaysDelegate implements JavaDelegate {

    private final EmployeeRepository employeeRepository;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String employeeId = (String) execution.getVariable("employeeId");
        int requestedDays = (int) execution.getVariable("days");

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé"));

        boolean hasEnoughDays = employee.getVacationDays() >= requestedDays;
        execution.setVariable("hasEnoughDays", hasEnoughDays);
        execution.setVariable("employeeEmail", employee.getEmail());
    }
}
