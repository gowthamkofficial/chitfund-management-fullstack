package com.chitfund.controller;

import com.chitfund.dto.PaymentDTO;
import com.chitfund.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/chit-funds/{chitFundId}/installments/{installmentId}/payments")
@Tag(name = "Payments", description = "Payment tracking endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Record a payment for an installment")
    public ResponseEntity<PaymentDTO> recordPayment(
            @PathVariable Long chitFundId,
            @PathVariable Long installmentId,
            @Valid @RequestBody PaymentDTO paymentDTO) {
        PaymentDTO created = paymentService.recordPayment(chitFundId, installmentId, paymentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Get all payments for an installment")
    public ResponseEntity<List<PaymentDTO>> getPayments(@PathVariable Long chitFundId, @PathVariable Long installmentId) {
        List<PaymentDTO> payments = paymentService.getPaymentsByInstallment(installmentId);
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/{paymentId}")
    @Operation(summary = "Get payment by ID")
    public ResponseEntity<PaymentDTO> getPayment(
            @PathVariable Long chitFundId,
            @PathVariable Long installmentId,
            @PathVariable Long paymentId) {
        PaymentDTO payment = paymentService.getPaymentById(paymentId);
        return ResponseEntity.ok(payment);
    }

    @GetMapping("/participant/{participantId}")
    @Operation(summary = "Get payments by participant for an installment")
    public ResponseEntity<List<PaymentDTO>> getPaymentsByParticipant(
            @PathVariable Long chitFundId,
            @PathVariable Long installmentId,
            @PathVariable Long participantId) {
        List<PaymentDTO> payments = paymentService.getPaymentsByInstallmentAndParticipant(installmentId, participantId);
        return ResponseEntity.ok(payments);
    }

    @PutMapping("/{paymentId}/status/{status}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Update payment status")
    public ResponseEntity<PaymentDTO> updatePaymentStatus(
            @PathVariable Long chitFundId,
            @PathVariable Long installmentId,
            @PathVariable Long paymentId,
            @PathVariable String status) {
        PaymentDTO updated = paymentService.updatePaymentStatus(paymentId, status);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/overdue/chit-fund")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @Operation(summary = "Get all overdue payments for a chit fund")
    public ResponseEntity<List<PaymentDTO>> getOverduePayments(@PathVariable Long chitFundId) {
        List<PaymentDTO> payments = paymentService.getOverduePayments(chitFundId);
        return ResponseEntity.ok(payments);
    }
}
