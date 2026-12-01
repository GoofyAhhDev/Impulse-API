package goofyahhdev.core.api;

import org.bukkit.entity.Player;

public interface NetworkAPI {

    boolean isOnline(String server);

    /** @return the player count, or -1 when the server is offline */
    int getPlayerCount(String server);

    /** @return the TPS, or -1 when the server is offline */
    double getTps(String server);

    void send(Player player, String server);
}
