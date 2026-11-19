package bank.unit;

import bank.DepositUseCase;
import bank.requests.Deposit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class DepositTests {
    public static final LocalDate A_PAST_DATE = LocalDate.of(1987, 10, 9);
    private DepositUseCase depositUseCase;
    private InMemoryAccountRepository accountRepository;

    @BeforeEach
    void setUp(){
        accountRepository = new InMemoryAccountRepository();
        depositUseCase = new DepositUseCase(accountRepository);
    }

    @Test
    void fail_for_a_past_date() {

        var result = depositUseCase.invoke(
                new Deposit(
                        UUID.randomUUID(),
                        A_PAST_DATE,
                        100
                ));

        assertThat(result.error())
                .isEqualTo("Deposit is not authorized in the past");
    }

    @Test
    void fail_for_a_inexistant_account() {
        var result = depositUseCase.invoke(
                new Deposit(
                        UUID.randomUUID(),
                        LocalDate.now(),
                        1000
                )
        );

        assertThat(result.error())
                .isEqualTo("Account not found");
    }

    @Test
    void fail_for_a_zero_euros_deposit() {
        var clientId = UUID.randomUUID();

        var result = depositUseCase.invoke(
                new Deposit(
                        clientId,
                        LocalDate.now(),
                        0
                )
        );

        assertThat(result.error())
                .isEqualTo("Deposit must be greater than zero");
    }

    @Test
    // compte existant, date actuelle, montant > 0
    void success_for_a_valid_deposit() {
        var clientId = UUID.randomUUID();
        this.accountRepository.exist(clientId);

        var result = depositUseCase.invoke(
                new Deposit(
                        clientId,
                        LocalDate.now(),
                        1000
                )
        );

        assertThat(result.isSuccess())
                .isTrue();
    }
}
