package com.chitfund.controller;

import com.chitfund.dto.InstallmentDTO;
import com.chitfund.service.InstallmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chit-funds/{chitFundId}/installments")
@Tag(name = "Installments", description = "Installment management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class InstallmentController {

    @Autowired
    private InstallmentService installmentService;

    @GetMapping
    @Operation(summary = "Get all installments for a chit fund")
    public ResponseEntity<List<InstallmentDTO>> getInstallments(@PathVariable Long chitFundId) {
        List<InstallmentDTO> installments = installmentService.getInstallmentsByChitFund(chitFundId);
        return ResponseEntity.ok(installments);
    }

    @GetMapping("/{installmentId}")
    @Operation(summary = "Get installment by ID")
    public ResponseEntity<InstallmentDTO> getInstallment(@PathVariable Long chitFundId, @PathVariable Long installmentId) {
        InstallmentDTO installment = installmentService.getInstallmentById(installmentId);
        return ResponseEntity.ok(installment);
    }

    @GetMapping("/overdue")
    @Operation(summary = "Get overdue installments")
    public ResponseEntity<List<InstallmentDTO>> getOverdueInstallments(@PathVariable Long chitFundId) {
        List<InstallmentDTO> overdueInstallments = installmentService.getOverdueInstallments(chitFundId);
        return ResponseEntity.ok(overdueInstallments);
    }

    @PutMapping("/{installmentId}/status/{status}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update installment status")
    public ResponseEntity<Void> updateInstallmentStatus(
            @PathVariable Long chitFundId,
            @PathVariable Long installmentId,
            @PathVariable String status) {
        installmentService.updateInstallmentStatus(installmentId, status);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/check-overdue")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Check and update overdue installments")
    public ResponseEntity<Void> checkOverdueInstallments(@PathVariable Long chitFundId) {
        installmentService.checkAndUpdateOverdueInstallments(chitFundId);
        return ResponseEntity.ok().build();
    }
}
