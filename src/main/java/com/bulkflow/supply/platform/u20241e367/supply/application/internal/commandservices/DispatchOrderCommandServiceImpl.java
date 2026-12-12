package com.bulkflow.supply.platform.u20241e367.supply.application.internal.commandservices;

import com.bulkflow.supply.platform.u20241e367.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241e367.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241e367.supply.application.commandservice.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u20241e367.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.exceptions.SupplyDomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {

    private final DispatchOrderRegistrar dispatchOrderRegistrar;

    @Override
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command) {

    }

    private ApplicationError toApplicationError(SupplyDomainException exception) {
        var messageKey = exception.getMessage();
        return switch (exception.getType()) {
            case NOT_FOUND -> new ApplicationError("MATERIAL_SILO_NOT_FOUND", "Material silo not found", messageKey);
            case UNAVAILABLE -> new ApplicationError("MATERIAL_SILO_CONFLICT", "Material silo is unavailable", messageKey);
            case UNIT_MISMATCH, INSUFFICIENT ->
                    new ApplicationError("BUSINESS_RULE_VIOLATION", "Business rule violation", messageKey);
            case VALIDATION -> ApplicationError.validationError("request-body", messageKey);
        };
    }
}
