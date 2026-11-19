package bank;

import bank.requests.Deposit;
import bank.requests.PrintStatement;
import bank.requests.Withdraw;
import bank.unit.InMemoryAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;


class AcceptanceTests {
    private DepositUseCase depositUseCase;
    private WithdrawUseCase withdrawUseCase;
    private PrintStatementUseCase printStatementUseCase;
    private InMemoryAccountRepository accountRepository;

    @BeforeEach
    void setup() {
        accountRepository = new InMemoryAccountRepository();
        depositUseCase = new DepositUseCase(accountRepository);
        withdrawUseCase = new WithdrawUseCase(accountRepository);
        printStatementUseCase = new PrintStatementUseCase();
    }

    @Test
    void print_statement_must_contain_all_transactions() {
        var accountId = UUID.randomUUID();
        accountRepository.exist(accountId);

        depositUseCase.invoke(new Deposit(accountId, LocalDate.of(2026, 1, 12), 1000d));
        depositUseCase.invoke(new Deposit(accountId, LocalDate.of(2026, 1, 18), 2000d));
        withdrawUseCase.invoke(new Withdraw(accountId, LocalDate.of(2026, 1, 19), 500d));

        var result = printStatementUseCase.invoke(new PrintStatement(accountId));

        assertThat(result)
                .contains("date       |   credit |    debit |  balance")
                .contains("19-01-2026 |          |   500.00 |  2500.00")
                .contains("18-01-2026 |  2000.00 |          |  3000.00")
                .contains("12-01-2026 |  1000.00 |          |  1000.00");
    }
}
