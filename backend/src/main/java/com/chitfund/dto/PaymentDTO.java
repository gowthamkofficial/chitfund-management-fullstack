package com.chitfund.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {
    private Long id;

    @NotNull(message = "Installment ID is required")
    private Long installmentId;

    @NotNull(message = "Participant ID is required")
    private Long participantId;

    private String participantName;

    @NotNull(message = "Chit fund ID is required")
    private Long chitFundId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    private LocalDate paymentDate;

    private LocalDate dueDate;

    private String status;
    private String remarks;
    private Integer installmentNumber;
}

