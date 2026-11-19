package bank;

import bank.requests.Deposit;
import bank.responses.Result;
import java.time.LocalDate;

public class DepositUseCase {
    public Result<Unit> invoke(Deposit deposit) {
        if (deposit.date().isBefore(LocalDate.now())) {
            return Result.failure("Deposit is not authorized in the past");
        }

        return Result.failure("Account not found");
    }
}
