package com.chitfund.repository;

import com.chitfund.entity.ChitFund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChitFundRepository extends JpaRepository<ChitFund, Long> {
    List<ChitFund> findByCreatedById(Long userId);
    List<ChitFund> findByStatus(String status);
}
