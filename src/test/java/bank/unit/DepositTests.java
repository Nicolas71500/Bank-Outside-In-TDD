package bank.unit;

import bank.DepositUseCase;
import bank.requests.Deposit;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class DepositTests {
    public static final LocalDate A_PAST_DATE = LocalDate.of(1987, 10, 9);

    @Test
    void fail_for_a_past_date() {
        var depositUseCase = new DepositUseCase();

        var result = depositUseCase.invoke(
                new Deposit(
                        UUID.randomUUID(),
                        A_PAST_DATE,
                        100
                ));

        assertThat(result.error())
                .isEqualTo("Deposit is not authorized in the past");
    }
}
