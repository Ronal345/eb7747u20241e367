package com.bulkflow.supply.platform.u20241e367.supply.application.commandservice;

import com.bulkflow.supply.platform.u20241e367.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u20241e367.shared.application.result.Result;
import com.bulkflow.supply.platform.u20241e367.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u20241e367.supply.domain.model.aggregates.DispatchOrder;

public interface DispatchOrderCommandService {

    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
