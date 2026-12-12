package com.bulkflow.supply.platform.u20241e367.supply.domain.model.exceptions;

public class SupplyDomainException extends RuntimeException {

    private final SupplyErrorType type;

    public SupplyDomainException(SupplyErrorType type, String messageKey) {
        super(messageKey);
        this.type = type;
    }

    public SupplyErrorType getType() {
        return type;
    }
}
