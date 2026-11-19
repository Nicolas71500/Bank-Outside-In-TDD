package bank.unit;

import bank.WithdrawUseCase;
import bank.requests.Withdraw;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static bank.unit.DepositTests.A_PAST_DATE;
import static org.assertj.core.api.Assertions.assertThat;

class WithDrawTest {
    private WithdrawUseCase withdrawUseCase;
    private InMemoryAccountRepository accountRepository;

    @BeforeEach
    void setUp(){
        accountRepository = new InMemoryAccountRepository();
        withdrawUseCase = new WithdrawUseCase(accountRepository);
    }

    @Test
    void fail_for_a_past_date() {
        var result = withdrawUseCase.invoke(
                new Withdraw(
                        UUID.randomUUID(),
                        A_PAST_DATE,
                        100
                ));

        assertThat(result.error())
                .isEqualTo("Un retrait n'est pas autorisé dans le passé");
    }

    @Test
    void fail_for_a_zero_euros_withdrawal() {
        var clientId = UUID.randomUUID();

        var result = withdrawUseCase.invoke(
                new Withdraw(
                        clientId,
                        LocalDate.now(),
                        0
                ));

        assertThat(result.error())
                .isEqualTo("Un retrait de 0 € n'est pas autorisé");
    }

    @Test
    void fail_for_unknown_account() {
        var result = withdrawUseCase.invoke(
                new Withdraw(
                        UUID.randomUUID(),
                        LocalDate.now(),
                        100
                ));

        assertThat(result.error())
                .isEqualTo("Account not found");
    }

    @Test
    void success_for_a_valid_withdrawal() {
        var clientId = UUID.randomUUID();
        accountRepository.exist(clientId);

        var result = withdrawUseCase.invoke(
                new Withdraw(
                        clientId,
                        LocalDate.now(),
                        1000
                )
        );

        assertThat(result.isSuccess())
                .isTrue();
    }

    @Test
    void fail_with_insufficient_funds() {
        var clientId = UUID.randomUUID();
        accountRepository.exist(clientId);

        var result = withdrawUseCase.invoke(
                new Withdraw(
                        clientId,
                        LocalDate.now(),
                        101
                )
        );

        assertThat(result.error())
                .isEqualTo("Insufficient funds");
    }
}
