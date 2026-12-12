package com.bulkflow.supply.platform.u20241e367.eb7747u20241e367.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241e367.eb7747u20241e367.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241e367.eb7747u20241e367.supply.domain.model.valueobjects.DispatchStatus;

import java.util.Date;

public class DispachtOrder {

    private Long id;
    private Long siloId;
    private String productioinLineCode;
    private MaterialQuantity requestedQuantity;
    private DispatchStatus dispatchStatus;
    private Date requestedAt;

    public DispachtOrder(Long id,
                         MaterialSilo siloId,
                         String productioinLineCode,
                         MaterialQuantity requestedQuantity,
                         DispatchStatus dispatchStatus,
                         Date requestedAt) {
        this.id = id;
        this.siloId = siloId;
        this.productioinLineCode = productioinLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
    }
}
