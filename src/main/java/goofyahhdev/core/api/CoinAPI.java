package goofyahhdev.core.api;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface CoinAPI {

    CompletableFuture<Long> getCoins(UUID player);

    /** @return false when the player is unknown */
    CompletableFuture<Boolean> giveCoins(UUID player, long amount, String reason);

    /** @return false when the player has too few coins, nothing is taken in that case */
    CompletableFuture<Boolean> takeCoins(UUID player, long amount, String reason);

    /** @return the last known balance, for display only */
    long getCachedCoins(UUID player);
}
