package bank.requests;

import java.time.LocalDate;
import java.util.UUID;

public record Deposit(UUID clientId, LocalDate date, double amount) {
}
