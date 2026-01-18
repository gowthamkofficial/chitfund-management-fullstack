package com.chitfund.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParticipantDTO {
    private Long id;

    @NotNull(message = "User ID is required")
    private Long userId;

    private String userName;
    private String userEmail;

    @NotNull(message = "Chit fund ID is required")
    private Long chitFundId;

    private String status;
}
