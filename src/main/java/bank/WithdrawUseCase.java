package bank;

import bank.requests.Withdraw;
import bank.responses.Result;

import java.time.LocalDate;

public class WithdrawUseCase {
    private final AccountRepository accountRepository;

    public WithdrawUseCase(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
    public Result<Unit> invoke(Withdraw withdraw) {
        if (withdraw.date().isBefore(LocalDate.now())) {
            return Result.failure("Withdraw is not authorized in the past");
        }

        if (withdraw.amount() <= 0) {
            return Result.failure("Withdraw must be greater than zero");
        }
        var account = accountRepository.find(withdraw.clientId());

        if (account.isEmpty()) {
            return Result.failure("Account not found");
        }

        if (account.get().balance() < withdraw.amount()) {
            return Result.failure("Insufficient balance");
        }

        return Result.success(Unit.DEFAULT);
    }
}