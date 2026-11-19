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
            return Result.failure("Un retrait n'est pas autorisé dans le passé");
        }

        if (withdraw.amount() <= 0) {
            return Result.failure("Un retrait de 0 € n'est pas autorisé");
        }

        var account = accountRepository.find(withdraw.clientId());

        if (account.isEmpty()) return Result.failure("Account not found");
        if (withdraw.amount() > account.get().balance()) return Result.failure("Insufficient funds");
        return Result.success(Unit.DEFAULT);
    }
}
