package com.chitfund.service;

import com.chitfund.entity.*;
import com.chitfund.repository.InstallmentRepository;
import com.chitfund.repository.PaymentRepository;
import com.chitfund.dto.InstallmentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class InstallmentService {

    @Autowired
    private InstallmentRepository installmentRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    /**
     * Generate installments for a chit fund based on frequency and count
     */
    public List<Installment> generateInstallments(ChitFund chitFund) {
        List<Installment> installments = new ArrayList<>();
        LocalDate currentDate = chitFund.getStartDate();

        int gapDays = getGapDays(chitFund.getInstallmentFrequency(), chitFund.getCustomGapDays());

        for (int i = 1; i <= chitFund.getNumberOfInstallments(); i++) {
            Installment installment = Installment.builder()
                    .chitFund(chitFund)
                    .installmentNumber(i)
                    .dueDate(currentDate)
                    .status(Installment.InstallmentStatus.PENDING)
                    .build();

            installments.add(installment);
            currentDate = currentDate.plusDays(gapDays);
        }

        return installmentRepository.saveAll(installments);
    }

    /**
     * Generate payments for all participants for all installments
     */
    public void generatePaymentsForInstallments(ChitFund chitFund, List<Participant> participants) {
        List<Installment> installments = installmentRepository.findByChitFundIdOrderByInstallmentNumber(chitFund.getId());

        BigDecimal amountPerParticipant = chitFund.getAmount().divide(
                new java.math.BigDecimal(participants.size()),
                java.math.RoundingMode.HALF_UP
        );

        for (Installment installment : installments) {
            for (Participant participant : participants) {
                Payment payment = Payment.builder()
                        .installment(installment)
                        .participant(participant)
                        .chitFund(chitFund)
                        .amount(amountPerParticipant)
                        .dueDate(installment.getDueDate())
                        .status(Payment.PaymentStatus.PENDING)
                        .build();

                paymentRepository.save(payment);
            }
        }
    }

    /**
     * Get the number of days between installments based on frequency
     */
    private int getGapDays(InstallmentFrequency frequency, Integer customGapDays) {
        return switch (frequency) {
            case MONTHLY -> 30;
            case BIMONTHLY -> 60;
            case QUARTERLY -> 90;
            case SEMIANNUAL -> 180;
            case CUSTOM -> customGapDays != null ? customGapDays : 30;
        };
    }

    /**
     * Get all installments for a chit fund
     */
    public List<InstallmentDTO> getInstallmentsByChitFund(Long chitFundId) {
        return installmentRepository.findByChitFundIdOrderByInstallmentNumber(chitFundId)
                .stream()
                .map(InstallmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get installment by ID
     */
    public InstallmentDTO getInstallmentById(Long id) {
        Installment installment = installmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Installment not found with ID: " + id));
        return InstallmentDTO.fromEntity(installment);
    }

    /**
     * Update installment status
     */
    public void updateInstallmentStatus(Long installmentId, String status) {
        Installment installment = installmentRepository.findById(installmentId)
                .orElseThrow(() -> new RuntimeException("Installment not found with ID: " + installmentId));
        installment.setStatus(Installment.InstallmentStatus.valueOf(status));
        installmentRepository.save(installment);
    }

    /**
     * Get overdue installments for a chit fund
     */
    public List<InstallmentDTO> getOverdueInstallments(Long chitFundId) {
        return installmentRepository.findByChitFundIdAndStatusAndDueDateBefore(
                chitFundId,
                Installment.InstallmentStatus.PENDING.toString(),
                LocalDate.now()
        ).stream()
                .map(InstallmentDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Check and update overdue installments
     */
    public void checkAndUpdateOverdueInstallments(Long chitFundId) {
        List<Installment> overdueInstallments = installmentRepository.findByChitFundIdAndStatusAndDueDateBefore(
                chitFundId,
                Installment.InstallmentStatus.PENDING.toString(),
                LocalDate.now()
        );

        for (Installment installment : overdueInstallments) {
            installment.setStatus(Installment.InstallmentStatus.OVERDUE);
            installmentRepository.save(installment);
        }
    }
}
