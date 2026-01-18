package com.chitfund.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "chit_funds")
@Data
@NoArgsConstructor
@AllArgsConstructor
@lombok.Builder
public class ChitFund {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private Integer duration; // in months

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ChitStatus status;

    @Column(nullable = false)
    private Integer numberOfParticipants;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InstallmentFrequency installmentFrequency;

    @Column(nullable = false)
    private Integer numberOfInstallments;

    @Column(name = "custom_gap_days")
    private Integer customGapDays; // For CUSTOM frequency type

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "chitFund", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participant> participants;

    @OneToMany(mappedBy = "chitFund", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Installment> installments;

    @OneToMany(mappedBy = "chitFund", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> payments;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = ChitStatus.ACTIVE;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum ChitStatus {
        ACTIVE,
        COMPLETED,
        CANCELLED
    }
}
