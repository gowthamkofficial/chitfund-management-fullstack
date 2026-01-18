package com.chitfund.dto;

import com.chitfund.entity.Installment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InstallmentDTO {
    private Long id;
    private Long chitFundId;
    private Integer installmentNumber;
    private LocalDate dueDate;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static InstallmentDTO fromEntity(Installment installment) {
        return InstallmentDTO.builder()
                .id(installment.getId())
                .chitFundId(installment.getChitFund().getId())
                .installmentNumber(installment.getInstallmentNumber())
                .dueDate(installment.getDueDate())
                .status(installment.getStatus().toString())
                .createdAt(installment.getCreatedAt())
                .updatedAt(installment.getUpdatedAt())
                .build();
    }
}
