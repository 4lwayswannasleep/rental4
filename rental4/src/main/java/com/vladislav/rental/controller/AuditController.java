package com.vladislav.rental.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vladislav.rental.repository.AuditLogRepository;

@Controller
public class AuditController {

    private final AuditLogRepository auditRepo;

    public AuditController(AuditLogRepository auditRepo) {
        this.auditRepo = auditRepo;
    }

    @GetMapping("/admin/audit")
    public String auditPage(Model model) {
        model.addAttribute("logs", auditRepo.findAll());
        return "audit";
    }
}
