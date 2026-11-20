package bank.unit;

import bank.Account;
import bank.AccountRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryAccountRepository implements AccountRepository {
    private Map<UUID, Account> accounts;

    public InMemoryAccountRepository() {
        accounts = new HashMap<>();
    }

    @Override
    public Optional<Account> find(UUID id) {
        return Optional.ofNullable(accounts.get(id));
    }

    public void exist(UUID clientId) {
        exist(clientId, 0);
    }

    public void exist(UUID clientId, double balance) {
        accounts.put(clientId, new Account(balance));
    }
}