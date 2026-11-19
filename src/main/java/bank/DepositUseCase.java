package bank;

import bank.requests.Deposit;
import bank.responses.Result;

public class DepositUseCase {
    public Result<Unit> invoke(Deposit deposit) {
        return Result.failure("Deposit is not authorized in the past");
    }
}
