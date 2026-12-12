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
                         Long siloId,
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


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSiloId() {
        return siloId;
    }

    public void setSiloId(Long siloId) {
        this.siloId = siloId;
    }

    public String getProductioinLineCode() {
        return productioinLineCode;
    }

    public void setProductioinLineCode(String productioinLineCode) {
        this.productioinLineCode = productioinLineCode;
    }

    public MaterialQuantity getRequestedQuantity() {
        return requestedQuantity;
    }

    public void setRequestedQuantity(MaterialQuantity requestedQuantity) {
        this.requestedQuantity = requestedQuantity;
    }

    public DispatchStatus getDispatchStatus() {
        return dispatchStatus;
    }

    public void setDispatchStatus(DispatchStatus dispatchStatus) {
        this.dispatchStatus = dispatchStatus;
    }

    public Date getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Date requestedAt) {
        this.requestedAt = requestedAt;
    }
}
