package bank.requests;

import java.time.LocalDate;
import java.util.UUID;

public record Withdraw(UUID clientId, LocalDate date, double amount) {
}
