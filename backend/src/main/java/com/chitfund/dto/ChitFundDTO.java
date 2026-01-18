package com.chitfund.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.chitfund.entity.InstallmentFrequency;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChitFundDTO {
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "100.0", message = "Amount must be at least 100")
    private BigDecimal amount;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 month")
    @Max(value = 60, message = "Duration cannot exceed 60 months")
    private Integer duration;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    private LocalDate endDate;

    @NotNull(message = "Number of participants is required")
    @Min(value = 2, message = "At least 2 participants are required")
    @Max(value = 100, message = "Maximum 100 participants allowed")
    private Integer numberOfParticipants;

    @NotNull(message = "Installment frequency is required")
    private InstallmentFrequency installmentFrequency;

    @NotNull(message = "Number of installments is required")
    @Min(value = 1, message = "At least 1 installment is required")
    private Integer numberOfInstallments;

    @Min(value = 1, message = "Custom gap must be at least 1 day")
    private Integer customGapDays; // For CUSTOM frequency

    private String status;
    private Long createdBy;
    private String createdByName;
}

