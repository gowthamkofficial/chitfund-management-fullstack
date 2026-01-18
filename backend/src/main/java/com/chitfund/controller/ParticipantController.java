package com.chitfund.controller;

import com.chitfund.dto.ParticipantDTO;
import com.chitfund.service.ParticipantService;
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
@RequestMapping("/chit-funds/{chitFundId}/participants")
@Tag(name = "Participants", description = "Participant management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class ParticipantController {

    @Autowired
    private ParticipantService participantService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Add participant to chit fund")
    public ResponseEntity<ParticipantDTO> addParticipant(@PathVariable Long chitFundId, @Valid @RequestBody ParticipantDTO participantDTO) {
        ParticipantDTO created = participantService.addParticipant(chitFundId, participantDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Get all participants of a chit fund")
    public ResponseEntity<List<ParticipantDTO>> getParticipants(@PathVariable Long chitFundId) {
        List<ParticipantDTO> participants = participantService.getParticipantsByChitFund(chitFundId);
        return ResponseEntity.ok(participants);
    }

    @GetMapping("/{participantId}")
    @Operation(summary = "Get participant by ID")
    public ResponseEntity<ParticipantDTO> getParticipant(@PathVariable Long chitFundId, @PathVariable Long participantId) {
        ParticipantDTO participant = participantService.getParticipantById(participantId);
        return ResponseEntity.ok(participant);
    }

    @DeleteMapping("/{participantId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Remove participant from chit fund")
    public ResponseEntity<Void> removeParticipant(@PathVariable Long chitFundId, @PathVariable Long participantId) {
        participantService.removeParticipant(chitFundId, participantId);
        return ResponseEntity.noContent().build();
    }
}
