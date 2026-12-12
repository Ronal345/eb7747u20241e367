package com.bulkflow.supply.platform.u20241e367.supply.domain.repository;

import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.DispatchOrder;

import java.util.Optional;

public interface DispatchOrderRepository {

    Optional<DispatchOrder> findById(Long id);

    DispatchOrder save(DispatchOrder dispatchOrder);
}
