package com.example.digital_heroes.page_pulse.controller;


import com.example.digital_heroes.page_pulse.dto.AuditResponse;
import com.example.digital_heroes.page_pulse.dto.AuditRequest;
import com.example.digital_heroes.page_pulse.service.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
@Tag(name = "Page Pulse API", description = "Website auditing endpoints")
@CrossOrigin(origins = "http://localhost:5173")
public class AuditController {

    private final AuditService auditService;

    @PostMapping
    @Operation(summary = "Audit a website URL")
    public ResponseEntity<AuditResponse> auditWebsite(
            @Valid @RequestBody AuditRequest request) {

        AuditResponse response = auditService.auditWebsite(request.getUrl());

        return ResponseEntity.ok(response);
    }
}