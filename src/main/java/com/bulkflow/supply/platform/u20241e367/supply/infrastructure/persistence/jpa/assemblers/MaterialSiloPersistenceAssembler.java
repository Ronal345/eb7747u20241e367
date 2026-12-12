package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;

public class MaterialSiloPersistenceAssembler {
    private MaterialSiloPersistenceAssembler() {
    }

    public static MaterialSilo toDomainFromPersistence(MaterialSiloPersistenceEntity entity) {
        return new MaterialSilo(
                entity.getId(),
                entity.getSiloCode(),
                entity.getLocationCode(),
                new MaterialQuantity(entity.getAvailableAmount(), entity.getAvailableUnit()),
                entity.getActiveOrderId(),
                entity.getVersion());
    }

    public static MaterialSiloPersistenceEntity toPersistenceFromDomain(MaterialSilo silo) {
        var entity = new MaterialSiloPersistenceEntity();
        entity.setId(silo.getId());
        entity.setSiloCode(silo.getSiloCode());
        entity.setLocationCode(silo.getLocationCode());
        entity.setAvailableAmount(silo.getAvailableQuantity().amount());
        entity.setAvailableUnit(silo.getAvailableQuantity().unit());
        entity.setActiveOrderId(silo.getActiveOrderId());
        entity.setVersion(silo.getVersion());
        return entity;
    }

}
