package com.amaris.vacation_workflow.vacation;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class VacationController {

    private final RuntimeService runtimeService;

    @PostMapping("/request-vacation")
    public String submitRequest(@RequestBody VacationRequest request) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("employeeId", request.getEmployeeId());
        variables.put("days", request.getDays());
        variables.put("managerId", "manager123");
        runtimeService.startProcessInstanceByKey("vacationProcess", variables);
        return "Demande soumise";
    }
}
