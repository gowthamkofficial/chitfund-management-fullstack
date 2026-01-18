package com.chitfund.service;

import com.chitfund.dto.PaymentDTO;
import com.chitfund.entity.*;
import com.chitfund.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ChitFundRepository chitFundRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private InstallmentRepository installmentRepository;

    public PaymentDTO recordPayment(Long chitFundId, Long installmentId, PaymentDTO paymentDTO) {
        ChitFund chitFund = chitFundRepository.findById(chitFundId)
                .orElseThrow(() -> new RuntimeException("Chit fund not found"));

        Installment installment = installmentRepository.findById(installmentId)
                .orElseThrow(() -> new RuntimeException("Installment not found"));

        Participant participant = participantRepository.findById(paymentDTO.getParticipantId())
                .orElseThrow(() -> new RuntimeException("Participant not found"));

        Payment payment = new Payment();
        payment.setChitFund(chitFund);
        payment.setInstallment(installment);
        payment.setParticipant(participant);
        payment.setAmount(paymentDTO.getAmount());
        payment.setPaymentDate(LocalDate.now());
        payment.setDueDate(installment.getDueDate());
        payment.setStatus(Payment.PaymentStatus.PAID);
        payment.setRemarks(paymentDTO.getRemarks());

        payment = paymentRepository.save(payment);
        return convertToDTO(payment);
    }

    public PaymentDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return convertToDTO(payment);
    }

    public List<PaymentDTO> getPaymentsByChitFund(Long chitFundId) {
        return paymentRepository.findByChitFundId(chitFundId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentDTO> getPaymentsByParticipant(Long participantId) {
        return paymentRepository.findByParticipantId(participantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentDTO> getPaymentsByInstallment(Long installmentId) {
        return paymentRepository.findByInstallmentId(installmentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentDTO> getPaymentsByChitFundAndParticipant(Long chitFundId, Long participantId) {
        return paymentRepository.findByChitFundIdAndParticipantId(chitFundId, participantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<PaymentDTO> getOverduePayments(Long chitFundId) {
        return paymentRepository.findByChitFundIdAndDueDateBeforeAndStatus(
                chitFundId, 
                LocalDate.now(), 
                Payment.PaymentStatus.PENDING.toString()
        ).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PaymentDTO updatePaymentStatus(Long id, String status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(Payment.PaymentStatus.valueOf(status));
        payment = paymentRepository.save(payment);
        return convertToDTO(payment);
    }

    public List<PaymentDTO> getPaymentsByInstallmentAndParticipant(Long installmentId, Long participantId) {
        return paymentRepository.findByInstallmentIdAndParticipantId(installmentId, participantId)
                .map(p -> convertToDTO(p))
                .stream()
                .collect(Collectors.toList());
    }

    private PaymentDTO convertToDTO(Payment payment) {
        return PaymentDTO.builder()
                .id(payment.getId())
                .installmentId(payment.getInstallment().getId())
                .installmentNumber(payment.getInstallment().getInstallmentNumber())
                .participantId(payment.getParticipant().getId())
                .participantName(payment.getParticipant().getUser().getName())
                .chitFundId(payment.getChitFund().getId())
                .amount(payment.getAmount())
                .paymentDate(payment.getPaymentDate())
                .dueDate(payment.getDueDate())
                .status(payment.getStatus().toString())
                .remarks(payment.getRemarks())
                .build();
    }
}
