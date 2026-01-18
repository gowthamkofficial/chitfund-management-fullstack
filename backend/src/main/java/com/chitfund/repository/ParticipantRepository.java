package com.chitfund.repository;

import com.chitfund.entity.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    List<Participant> findByChitFundId(Long chitFundId);
    Optional<Participant> findByChitFundIdAndUserId(Long chitFundId, Long userId);
    List<Participant> findByUserId(Long userId);
    List<Participant> findByChitFundIdAndStatus(Long chitFundId, String status);
}
