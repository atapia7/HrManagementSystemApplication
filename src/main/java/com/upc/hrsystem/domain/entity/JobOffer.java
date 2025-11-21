package com.upc.hrsystem.domain.entity;

import com.upc.hrsystem.domain.enums.OfferStatus;
import com.upc.hrsystem.domain.enums.SalaryPeriod;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Representa una oferta de empleo formal enviada a un candidato.
 * Una aplicación puede resultar en una oferta de trabajo.
 */
@Entity
@Table(name = "job_offers", indexes = {
    @Index(name = "idx_job_offer_application", columnList = "application_id"),
    @Index(name = "idx_job_offer_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobOffer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * Aplicación que generó esta oferta
     * NOTA: Cuando renombremos Application a Application, actualizar esta referencia
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false, unique = true)
    private Application application;
    
    /**
     * Salario ofrecido
     */
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal offeredSalary;
    
    @Column(nullable = false, length = 3)
    private String salaryCurrency;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SalaryPeriod salaryPeriod;
    
    /**
     * Bonos o compensación variable
     */
    @Column(precision = 15, scale = 2)
    private BigDecimal variableCompensation;
    
    /**
     * Beneficios incluidos en la oferta
     */
    @Column(columnDefinition = "TEXT")
    private String benefits;
    
    /**
     * Fecha de inicio propuesta
     */
    @Column(nullable = false)
    private LocalDate proposedStartDate;
    
    /**
     * Ubicación del trabajo (si es diferente a la oferta original)
     */
    @Column(length = 200)
    private String workLocation;
    
    /**
     * Indica si permite trabajo remoto
     */
    @Column(nullable = false)
    private boolean allowsRemoteWork;
    
    /**
     * Porcentaje de trabajo remoto permitido (0-100)
     */
    private Integer remoteWorkPercentage;
    
    /**
     * Términos y condiciones contractuales
     */
    @Column(columnDefinition = "TEXT")
    private String termsAndConditions;
    
    /**
     * Duración del contrato (si es a plazo fijo)
     */
    private Integer contractDurationMonths;
    
    /**
     * Período de prueba en días
     */
    private Integer probationPeriodDays;
    
    /**
     * Días de vacaciones anuales
     */
    private Integer annualLeaveDays;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private OfferStatus status;
    
    /**
     * Fecha en que se envió la oferta
     */
    private LocalDateTime sentAt;
    
    /**
     * Fecha de expiración de la oferta
     */
    private LocalDateTime expiresAt;
    
    /**
     * Fecha en que el candidato respondió
     */
    private LocalDateTime respondedAt;
    
    /**
     * Respuesta/comentarios del candidato
     */
    @Column(columnDefinition = "TEXT")
    private String candidateResponse;
    
    /**
     * Notas internas sobre la oferta
     */
    @Column(columnDefinition = "TEXT")
    private String internalNotes;
    
    /**
     * Usuario que creó la oferta
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id")
    private AppUser createdBy;
    
    /**
     * Usuario que aprobó la oferta (si aplica)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by_user_id")
    private AppUser approvedBy;
    
    private LocalDateTime approvedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private JobOffer(Application application, BigDecimal offeredSalary, String salaryCurrency,
                     SalaryPeriod salaryPeriod, BigDecimal variableCompensation, String benefits,
                     LocalDate proposedStartDate, String workLocation, boolean allowsRemoteWork,
                     Integer remoteWorkPercentage, String termsAndConditions, Integer contractDurationMonths,
                     Integer probationPeriodDays, Integer annualLeaveDays, LocalDateTime expiresAt,
                     String internalNotes, AppUser createdBy) {
        this.application = application;
        this.offeredSalary = offeredSalary;
        this.salaryCurrency = salaryCurrency;
        this.salaryPeriod = salaryPeriod;
        this.variableCompensation = variableCompensation;
        this.benefits = benefits;
        this.proposedStartDate = proposedStartDate;
        this.workLocation = workLocation;
        this.allowsRemoteWork = allowsRemoteWork;
        this.remoteWorkPercentage = remoteWorkPercentage;
        this.termsAndConditions = termsAndConditions;
        this.contractDurationMonths = contractDurationMonths;
        this.probationPeriodDays = probationPeriodDays;
        this.annualLeaveDays = annualLeaveDays;
        this.status = OfferStatus.DRAFT;
        this.expiresAt = expiresAt;
        this.internalNotes = internalNotes;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = null;
    }
    
    public static JobOffer create(Application application, BigDecimal offeredSalary,
                                 String salaryCurrency, SalaryPeriod salaryPeriod,
                                 BigDecimal variableCompensation, String benefits,
                                 LocalDate proposedStartDate, String workLocation,
                                 boolean allowsRemoteWork, Integer remoteWorkPercentage,
                                 String termsAndConditions, Integer contractDurationMonths,
                                 Integer probationPeriodDays, Integer annualLeaveDays,
                                 LocalDateTime expiresAt, String internalNotes, AppUser createdBy) {
        if (application == null) {
            throw new IllegalArgumentException("Application is required");
        }
        if (offeredSalary == null || offeredSalary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Offered salary must be greater than 0");
        }
        if (salaryCurrency == null || salaryCurrency.trim().isEmpty()) {
            throw new IllegalArgumentException("Salary currency is required");
        }
        if (salaryPeriod == null) {
            throw new IllegalArgumentException("Salary period is required");
        }
        if (proposedStartDate == null) {
            throw new IllegalArgumentException("Proposed start date is required");
        }
        if (allowsRemoteWork && (remoteWorkPercentage == null || remoteWorkPercentage < 0 || remoteWorkPercentage > 100)) {
            throw new IllegalArgumentException("Remote work percentage must be between 0 and 100");
        }
        
        return new JobOffer(application, offeredSalary, salaryCurrency, salaryPeriod,
                          variableCompensation, benefits, proposedStartDate, workLocation,
                          allowsRemoteWork, remoteWorkPercentage, termsAndConditions,
                          contractDurationMonths, probationPeriodDays, annualLeaveDays,
                          expiresAt, internalNotes, createdBy);
    }
    
    public void send() {
        if (this.status != OfferStatus.DRAFT) {
            throw new IllegalStateException("Only draft offers can be sent");
        }
        this.status = OfferStatus.PENDING;
        this.sentAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void accept(String candidateResponse) {
        if (this.status != OfferStatus.PENDING && this.status != OfferStatus.NEGOTIATING) {
            throw new IllegalStateException("Only pending or negotiating offers can be accepted");
        }
        this.status = OfferStatus.ACCEPTED;
        this.candidateResponse = candidateResponse;
        this.respondedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void reject(String candidateResponse) {
        if (this.status != OfferStatus.PENDING && this.status != OfferStatus.NEGOTIATING) {
            throw new IllegalStateException("Only pending or negotiating offers can be rejected");
        }
        this.status = OfferStatus.REJECTED;
        this.candidateResponse = candidateResponse;
        this.respondedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void startNegotiation() {
        if (this.status != OfferStatus.PENDING) {
            throw new IllegalStateException("Only pending offers can enter negotiation");
        }
        this.status = OfferStatus.NEGOTIATING;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void withdraw() {
        if (this.status == OfferStatus.ACCEPTED || this.status == OfferStatus.REJECTED) {
            throw new IllegalStateException("Cannot withdraw an already finalized offer");
        }
        this.status = OfferStatus.WITHDRAWN;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void approve(AppUser approvedBy) {
        if (approvedBy == null) {
            throw new IllegalArgumentException("Approver is required");
        }
        this.approvedBy = approvedBy;
        this.approvedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateSalary(BigDecimal newSalary, BigDecimal newVariableCompensation) {
        if (newSalary != null && newSalary.compareTo(BigDecimal.ZERO) > 0) {
            this.offeredSalary = newSalary;
        }
        if (newVariableCompensation != null) {
            this.variableCompensation = newVariableCompensation;
        }
        this.updatedAt = LocalDateTime.now();
    }
    
    public BigDecimal getTotalCompensation() {
        BigDecimal total = this.offeredSalary;
        if (this.variableCompensation != null) {
            total = total.add(this.variableCompensation);
        }
        return total;
    }
    
    public boolean isExpired() {
        if (this.expiresAt == null) {
            return false;
        }
        return LocalDateTime.now().isAfter(this.expiresAt) && this.status == OfferStatus.PENDING;
    }
}
