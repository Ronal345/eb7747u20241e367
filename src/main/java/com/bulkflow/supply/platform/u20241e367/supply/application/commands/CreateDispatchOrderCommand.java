package com.bulkflow.supply.platform.u20241e367.supply.application.commands;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialQuantity;

import java.time.LocalDateTime;

public record CreateDispatchOrderCommand(
        Long siloId,
        String productionLineCode,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAt) {
}
