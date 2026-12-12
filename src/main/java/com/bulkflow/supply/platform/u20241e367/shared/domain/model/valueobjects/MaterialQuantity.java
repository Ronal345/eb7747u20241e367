package com.bulkflow.supply.platform.u20241e367.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record MaterialQuantity(BigDecimal amount, MaterialUnit unit) {

    private static final int MAX_INTEGER_DIGITS = 13;

    public MaterialQuantity {
        if (amount == null) {
            throw new IllegalArgumentException("validation.material-quantity.amount.required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("validation.material-quantity.unit.required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("validation.material-quantity.amount.negative");
        }
        var normalized = amount.stripTrailingZeros();
        if (normalized.scale() > 2) {
            throw new IllegalArgumentException("validation.material-quantity.amount.scale");
        }
        var integerDigits = normalized.precision() - normalized.scale();
        if (integerDigits > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("validation.material-quantity.amount.overflow");
        }
    }

    public MaterialQuantity subtract(MaterialQuantity other) {
        if (other == null) {
            throw new IllegalArgumentException("validation.material-quantity.amount.required");
        }
        if (unit != other.unit) {
            throw new IllegalArgumentException("validation.material-quantity.unit.mismatch");
        }
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("validation.material-quantity.insufficient");
        }
        return new MaterialQuantity(result, unit);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaterialQuantity quantity)) {
            return false;
        }
        return unit == quantity.unit && amount.compareTo(quantity.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
