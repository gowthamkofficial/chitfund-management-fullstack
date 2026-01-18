package com.chitfund.service;

import com.chitfund.dto.ParticipantDTO;
import com.chitfund.entity.ChitFund;
import com.chitfund.entity.Participant;
import com.chitfund.entity.User;
import com.chitfund.repository.ChitFundRepository;
import com.chitfund.repository.ParticipantRepository;
import com.chitfund.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ParticipantService {

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private ChitFundRepository chitFundRepository;

    @Autowired
    private UserRepository userRepository;

    public ParticipantDTO addParticipant(Long chitFundId, ParticipantDTO participantDTO) {
        ChitFund chitFund = chitFundRepository.findById(chitFundId)
                .orElseThrow(() -> new RuntimeException("Chit fund not found"));

        User user = userRepository.findById(participantDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if user is already a participant
        if (participantRepository.findByChitFundIdAndUserId(chitFundId, participantDTO.getUserId()).isPresent()) {
            throw new RuntimeException("User is already a participant in this chit fund");
        }

        Participant participant = new Participant();
        participant.setUser(user);
        participant.setChitFund(chitFund);
        participant.setStatus(Participant.ParticipantStatus.ACTIVE);

        participant = participantRepository.save(participant);
        return convertToDTO(participant);
    }

    public ParticipantDTO getParticipantById(Long id) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant not found"));
        return convertToDTO(participant);
    }

    public List<ParticipantDTO> getParticipantsByChitFund(Long chitFundId) {
        return participantRepository.findByChitFundId(chitFundId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ParticipantDTO> getParticipantsByUser(Long userId) {
        return participantRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public void removeParticipant(Long chitFundId, Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant not found"));

        if (!participant.getChitFund().getId().equals(chitFundId)) {
            throw new RuntimeException("Participant does not belong to this chit fund");
        }

        participantRepository.deleteById(participantId);
    }

    private ParticipantDTO convertToDTO(Participant participant) {
        return ParticipantDTO.builder()
                .id(participant.getId())
                .userId(participant.getUser().getId())
                .userName(participant.getUser().getName())
                .userEmail(participant.getUser().getEmail())
                .chitFundId(participant.getChitFund().getId())
                .status(participant.getStatus().toString())
                .build();
    }
}
