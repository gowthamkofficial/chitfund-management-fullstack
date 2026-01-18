package com.chitfund.repository;

import com.chitfund.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByChitFundId(Long chitFundId);
    
    List<Payment> findByParticipantId(Long participantId);
    
    List<Payment> findByChitFundIdAndParticipantId(Long chitFundId, Long participantId);
    
    List<Payment> findByStatus(String status);
    
    List<Payment> findByInstallmentId(Long installmentId);
    
    Optional<Payment> findByInstallmentIdAndParticipantId(Long installmentId, Long participantId);
    
    List<Payment> findByInstallmentIdAndStatus(Long installmentId, String status);
    
    List<Payment> findByChitFundIdAndDueDateBeforeAndStatus(Long chitFundId, LocalDate date, String status);
}

