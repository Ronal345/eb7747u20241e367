package com.bulkflow.supply.platform.u20241e367.supply.infrastructure.seeding;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.u20241e367.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SupplyDataSeeder {

    private final MaterialSiloRepository materialSiloRepository;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seed() {
        if (materialSiloRepository.count() > 0) {
            return;
        }

        var silos = List.of(
                new MaterialSilo("BF-530001", "PLT01", new MaterialQuantity(new BigDecimal("18000"), MaterialUnit.KG)),
                new MaterialSilo("BF-530002", "PLT02", new MaterialQuantity(new BigDecimal("62.5"), MaterialUnit.TON)),
                new MaterialSilo("BF-530003", "PLT03", new MaterialQuantity(new BigDecimal("0"), MaterialUnit.KG)),
                new MaterialSilo("BF-530004", "PLT04", new MaterialQuantity(new BigDecimal("8750.25"), MaterialUnit.KG))
        );

        silos.forEach(materialSiloRepository::save);
    }
}
