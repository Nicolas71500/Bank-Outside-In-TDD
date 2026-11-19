package bank.unit;


import bank.WithdrawUseCase;
import bank.requests.Withdraw;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static bank.unit.DepositTests.A_PAST_DATE;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class WithDrawTest {
    @Test
    void fail_for_a_past_date() {
        var result = new WithdrawUseCase().invoke(
                new Withdraw(
                        UUID.randomUUID(),
                        A_PAST_DATE,
                        100
                ));

                assertThat(result.error())
                .isEqualTo("Un retrait n'est pas autorisé dans le passé");
    }

    @Test
    void fail_for_withdraw_amount_0() {
        var result = new WithdrawUseCase().invoke(
                new Withdraw(
                        UUID.randomUUID(),
                        LocalDate.now(),
                        0
                ));

        assertThat(result.error())
                .isEqualTo("Un retrait de 0 € n'est pas autorisé");
    }

    @Test
    void fail_for_unknown_account() {
        var result = new WithdrawUseCase().invoke(
                new Withdraw(
                        UUID.randomUUID(),
                        LocalDate.now(),
                        100
                ));

        assertThat(result.error())
                .isEqualTo("Account not found");
    }
}
