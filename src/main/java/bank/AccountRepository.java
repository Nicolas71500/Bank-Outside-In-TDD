package bank;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Optional<Account> find(UUID uuid);
}
