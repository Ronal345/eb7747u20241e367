package com.bulkflow.supply.platform.u20241e367.eb7747u20241e367.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241e367.eb7747u20241e367.shared.domain.model.valueobjects.MaterialQuantity;

public class MaterialSilo {
    private Long id;
    private String siloCode;
    private String locationCode;
    private MaterialQuantity avaibleQuantity;
    private Long activatedOrderId;

    public MaterialSilo(Long id, String siloCode,
                        String locationCode,
                        MaterialQuantity avaibleQuantity,
                        Long activatedOrderId) {
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.avaibleQuantity = avaibleQuantity;
        this.activatedOrderId = activatedOrderId;
    }

    public String getSiloCode() {
        return siloCode;
    }

    public void setSiloCode(String siloCode) {
        this.siloCode = siloCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public void setLocationCode(String locationCode) {
        this.locationCode = locationCode;
    }

    public MaterialQuantity getAvaibleQuantity() {
        return avaibleQuantity;
    }

    public void setAvaibleQuantity(MaterialQuantity avaibleQuantity) {
        this.avaibleQuantity = avaibleQuantity;
    }

    public Long isActivatedOrderId() {
        return activatedOrderId;
    }

    public void setActivatedOrderId(Long activatedOrderId) {
        this.activatedOrderId = activatedOrderId;
    }
}

