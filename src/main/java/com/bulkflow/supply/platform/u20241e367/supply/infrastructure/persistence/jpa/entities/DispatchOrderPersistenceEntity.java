package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u20241e367.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.valueobjects.DispatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispatch_order")
@Getter
@Setter
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "silo_id", nullable = false)
    private Long siloId;

    @Column(name = "production_line_code", nullable = false, length = 6)
    private String productionLineCode;

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_unit", nullable = false, length = 3)
    private MaterialUnit requestedUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "dispatch_status", nullable = false, length = 20)
    private DispatchStatus dispatchStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
