package bank.unit;

import bank.Account;
import bank.AccountRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryAccountRepository implements AccountRepository {
    private final List<UUID> clients;

    public InMemoryAccountRepository() {
        clients = new ArrayList<>();
    }

    @Override
    public Optional<Account> find(UUID uuid) {
        if(clients.contains(uuid))
            return Optional.of(new Account(100.0));
        return Optional.empty();
    }

    public void exist(UUID clientId) {
        this.clients.add(clientId);
    }
}
