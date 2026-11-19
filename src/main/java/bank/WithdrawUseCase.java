package bank;

import bank.requests.Withdraw;
import bank.responses.Result;

public class WithdrawUseCase {
    public Result<Unit> invoke(Withdraw withdraw) {

        if (withdraw.date().isBefore(java.time.LocalDate.now())) {
            return Result.failure("Un retrait n'est pas autorisé dans le passé");
        }

        if (withdraw.amount() <= 0) {
            return Result.failure("Un retrait de 0 € n'est pas autorisé");
        }
        return Result.failure("Account not found");
    }
}
