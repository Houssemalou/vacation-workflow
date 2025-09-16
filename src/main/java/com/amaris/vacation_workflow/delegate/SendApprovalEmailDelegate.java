package com.amaris.vacation_workflow.delegate;

import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendApprovalEmailDelegate implements JavaDelegate {

    private final JavaMailSender mailSender;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String employeeEmail = (String) execution.getVariable("employeeEmail");
        int days = (int) execution.getVariable("days");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(employeeEmail);
        message.setSubject("Demande de congé approuvée");
        message.setText("Votre demande de " + days + " jours de congé a été approuvée.");
        mailSender.send(message);
    }
}
