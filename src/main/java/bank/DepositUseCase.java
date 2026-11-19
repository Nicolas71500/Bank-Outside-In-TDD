package bank;

import bank.requests.Deposit;
import bank.responses.Result;

import java.time.LocalDate;

public class DepositUseCase {
    private final AccountRepository accountRepository;

    public DepositUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Result<Unit> invoke(Deposit deposit) {

        if (deposit.date().isBefore(LocalDate.now())) {
            return Result.failure("Deposit is not authorized in the past");
        }

        if (deposit.amount() <= 0) {
            return Result.failure("Deposit must be greater than zero");
        }

        var account = accountRepository.find(deposit.clientId());

        if(account.isEmpty()) return Result.failure("Account not found");
        return Result.success(Unit.DEFAULT);
    }
}
