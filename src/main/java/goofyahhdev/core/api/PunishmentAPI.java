package goofyahhdev.core.api;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface PunishmentAPI {

    CompletableFuture<Boolean> isBanned(UUID player);

    CompletableFuture<Boolean> isMuted(UUID player);

    CompletableFuture<List<Punishment>> getHistory(UUID player);
}
