package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241e367.supply.domain.repositories.DispatchOrderRepository;
import com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.assemblers.DispatchOrderPersistenceAssembler;
import com.bulkflow.supply.platform.u20241e367.supply.infrastructure.persistence.jpa.repositories.DispatchOrderPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DispatchOrderRepositoryImpl implements DispatchOrderRepository {

    private final DispatchOrderPersistenceRepository dispatchOrderPersistenceRepository;

    @Override
    public Optional<DispatchOrder> findById(Long id) {
        return dispatchOrderPersistenceRepository.findById(id)
                .map(DispatchOrderPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public DispatchOrder save(DispatchOrder dispatchOrder) {
        var saved = dispatchOrderPersistenceRepository.save(
                DispatchOrderPersistenceAssembler.toPersistenceFromDomain(dispatchOrder));
        if (dispatchOrder.getId() == null) {
            dispatchOrder.assignIdentity(saved.getId());
        }
        return dispatchOrder;
    }
}
