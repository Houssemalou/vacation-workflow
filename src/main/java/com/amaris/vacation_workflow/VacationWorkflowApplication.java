package com.amaris.vacation_workflow;

import com.amaris.vacation_workflow.employee.Employee;
import com.amaris.vacation_workflow.employee.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VacationWorkflowApplication {

	public static void main(String[] args) {
		SpringApplication.run(VacationWorkflowApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(EmployeeRepository repository) {
		return args -> {
			Employee emp = new Employee();
			emp.setId("emp1");
			emp.setName("aloui houssem");
			emp.setEmail("alouihoussem772@gmail.com");
			emp.setVacationDays(20);
			repository.save(emp);
		};
	}

}
