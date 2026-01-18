package com.chitfund.repository;

import com.chitfund.entity.Installment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InstallmentRepository extends JpaRepository<Installment, Long> {
    List<Installment> findByChitFundId(Long chitFundId);
    
    List<Installment> findByChitFundIdOrderByInstallmentNumber(Long chitFundId);
    
    Installment findByChitFundIdAndInstallmentNumber(Long chitFundId, Integer installmentNumber);
    
    List<Installment> findByChitFundIdAndStatusAndDueDateBefore(Long chitFundId, String status, LocalDate date);
}
