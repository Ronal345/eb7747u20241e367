package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.entities.DispatchOrderPersistenceEntity;

public final class DispatchOrderPersistenceAssembler {

    private DispatchOrderPersistenceAssembler() {
    }

    public static DispatchOrder toDomainFromPersistence(DispatchOrderPersistenceEntity entity) {
        return new DispatchOrder(
                entity.getId(),
                entity.getSiloId(),
                entity.getProductionLineCode(),
                new MaterialQuantity(entity.getRequestedAmount(), entity.getRequestedUnit()),
                entity.getDispatchStatus(),
                entity.getRequestedAt());
    }

    public static DispatchOrderPersistenceEntity toPersistenceFromDomain(DispatchOrder order) {
        var entity = new DispatchOrderPersistenceEntity();
        entity.setId(order.getId());
        entity.setSiloId(order.getSiloId());
        entity.setRequestedAmount(order.getRequestedQuantity().amount());
        entity.setRequestedUnit(order.getRequestedQuantity().unit());
        entity.setDispatchStatus(order.getDispatchStatus());
        entity.setRequestedAt(order.getRequestedAt());
        return entity;
    }
}
