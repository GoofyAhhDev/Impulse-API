package goofyahhdev.core.api;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface PlayerAPI {

    /** @return the UUID, or null when the player never joined */
    CompletableFuture<UUID> getUuid(String name);

    /** @return the last known name, or null */
    CompletableFuture<String> getName(UUID player);

    /** @return playtime in seconds */
    CompletableFuture<Long> getPlaytime(UUID player);
}
