package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u20241e367.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "material_silo",
        uniqueConstraints = @UniqueConstraint(name = "uk_material_silo_silo_code", columnNames = "silo_code"))
@Getter
@Setter
public class MaterialSiloPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "silo_code", nullable = false, length = 9)
    private String siloCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Column(name = "available_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_unit", nullable = false, length = 3)
    private MaterialUnit availableUnit;

    @Column(name = "active_order_id")
    private Long activeOrderId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
