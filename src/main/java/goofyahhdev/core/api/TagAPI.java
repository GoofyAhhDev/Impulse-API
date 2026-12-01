package goofyahhdev.core.api;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface TagAPI {

    /** @return the id of the active tag, or null */
    CompletableFuture<String> getTag(UUID player);

    boolean hasTag(UUID player, String tag);
}
