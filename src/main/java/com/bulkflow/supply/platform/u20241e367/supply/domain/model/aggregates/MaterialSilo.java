package com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.u20241e367.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.exceptions.SupplyDomainException;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.exceptions.SupplyErrorType;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.valueobjects.SiloStatus;

import java.util.regex.Pattern;

public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo> {

    private static final Pattern SILO_CODE_PATTERN = Pattern.compile("^BF-\\d{6}$");

    private Long id;
    private final String siloCode;
    private final String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private Long version;

    public MaterialSilo(String siloCode, String locationCode, MaterialQuantity availableQuantity) {
        this(null, siloCode, locationCode, availableQuantity, null, null);
    }

    public MaterialSilo(Long id, String siloCode, String locationCode, MaterialQuantity availableQuantity,
                        Long activeOrderId, Long version) {
        validateSiloCode(siloCode);
        validateLocationCode(locationCode);
        validateAvailableQuantity(availableQuantity);
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public SiloStatus getSiloStatus() {
        var hasAvailableQuantity = availableQuantity.amount().signum() > 0;
        return hasAvailableQuantity && activeOrderId == null ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public void subtract(MaterialQuantity quantity) {
        this.availableQuantity = this.availableQuantity.subtract(quantity);
    }

    public void assignActiveOrder(Long orderId) {
        this.activeOrderId = orderId;
    }

    public void assignIdentity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getSiloCode() {
        return siloCode;
    }

    public String getLocationCode() {
        return locationCode;
    }

    public MaterialQuantity getAvailableQuantity() {
        return availableQuantity;
    }

    public Long getActiveOrderId() {
        return activeOrderId;
    }

    public Long getVersion() {
        return version;
    }

    private static void validateSiloCode(String siloCode) {
        if (siloCode == null || siloCode.isBlank()) {
            throw new SupplyDomainException(SupplyErrorType.VALIDATION, "validation.material-silo.silo-code.required");
        }
        if (!SILO_CODE_PATTERN.matcher(siloCode).matches()) {
            throw new SupplyDomainException(SupplyErrorType.VALIDATION, "validation.material-silo.silo-code.format");
        }
    }

    private static void validateLocationCode(String locationCode) {
        if (locationCode == null || locationCode.isBlank()) {
            throw new SupplyDomainException(SupplyErrorType.VALIDATION, "validation.material-silo.location-code.required");
        }
    }

    private static void validateAvailableQuantity(MaterialQuantity availableQuantity) {
        if (availableQuantity == null) {
            throw new SupplyDomainException(SupplyErrorType.VALIDATION, "validation.material-silo.available-quantity.required");
        }
    }
}
