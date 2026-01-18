package com.chitfund.service;

import com.chitfund.dto.ChitFundDTO;
import com.chitfund.entity.ChitFund;
import com.chitfund.entity.User;
import com.chitfund.repository.ChitFundRepository;
import com.chitfund.repository.UserRepository;
import com.chitfund.repository.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ChitFundService {

    @Autowired
    private ChitFundRepository chitFundRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private InstallmentService installmentService;

    public ChitFundDTO createChitFund(ChitFundDTO chitFundDTO, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ChitFund chitFund = new ChitFund();
        chitFund.setName(chitFundDTO.getName());
        chitFund.setAmount(chitFundDTO.getAmount());
        chitFund.setDuration(chitFundDTO.getDuration());
        chitFund.setStartDate(chitFundDTO.getStartDate());
        chitFund.setEndDate(chitFundDTO.getStartDate().plusMonths(chitFundDTO.getDuration()));
        chitFund.setNumberOfParticipants(chitFundDTO.getNumberOfParticipants());
        chitFund.setInstallmentFrequency(chitFundDTO.getInstallmentFrequency());
        chitFund.setNumberOfInstallments(chitFundDTO.getNumberOfInstallments());
        chitFund.setCustomGapDays(chitFundDTO.getCustomGapDays());
        chitFund.setCreatedBy(user);
        chitFund.setStatus(ChitFund.ChitStatus.ACTIVE);

        chitFund = chitFundRepository.save(chitFund);

        // Generate installments for the chit fund
        installmentService.generateInstallments(chitFund);

        // If participants already exist, generate payments
        var participants = participantRepository.findByChitFundId(chitFund.getId());
        if (!participants.isEmpty()) {
            installmentService.generatePaymentsForInstallments(chitFund, participants);
        }

        return convertToDTO(chitFund);
    }

    public ChitFundDTO getChitFundById(Long id) {
        ChitFund chitFund = chitFundRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chit fund not found"));
        return convertToDTO(chitFund);
    }

    public List<ChitFundDTO> getAllChitFunds() {
        return chitFundRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ChitFundDTO> getChitFundsByUser(Long userId) {
        return chitFundRepository.findByCreatedById(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ChitFundDTO updateChitFund(Long id, ChitFundDTO chitFundDTO) {
        ChitFund chitFund = chitFundRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chit fund not found"));

        chitFund.setName(chitFundDTO.getName());
        chitFund.setAmount(chitFundDTO.getAmount());
        chitFund.setDuration(chitFundDTO.getDuration());
        chitFund.setStartDate(chitFundDTO.getStartDate());
        chitFund.setEndDate(chitFundDTO.getStartDate().plusMonths(chitFundDTO.getDuration()));
        chitFund.setNumberOfParticipants(chitFundDTO.getNumberOfParticipants());
        chitFund.setInstallmentFrequency(chitFundDTO.getInstallmentFrequency());
        chitFund.setNumberOfInstallments(chitFundDTO.getNumberOfInstallments());
        chitFund.setCustomGapDays(chitFundDTO.getCustomGapDays());

        chitFund = chitFundRepository.save(chitFund);
        return convertToDTO(chitFund);
    }

    public void deleteChitFund(Long id) {
        if (!chitFundRepository.existsById(id)) {
            throw new RuntimeException("Chit fund not found");
        }
        chitFundRepository.deleteById(id);
    }

    private ChitFundDTO convertToDTO(ChitFund chitFund) {
        return ChitFundDTO.builder()
                .id(chitFund.getId())
                .name(chitFund.getName())
                .amount(chitFund.getAmount())
                .duration(chitFund.getDuration())
                .startDate(chitFund.getStartDate())
                .endDate(chitFund.getEndDate())
                .numberOfParticipants(chitFund.getNumberOfParticipants())
                .installmentFrequency(chitFund.getInstallmentFrequency())
                .numberOfInstallments(chitFund.getNumberOfInstallments())
                .customGapDays(chitFund.getCustomGapDays())
                .status(chitFund.getStatus().toString())
                .createdBy(chitFund.getCreatedBy().getId())
                .createdByName(chitFund.getCreatedBy().getName())
                .build();
    }
}

