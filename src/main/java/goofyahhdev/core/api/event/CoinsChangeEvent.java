package goofyahhdev.core.api.event;

import java.util.UUID;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class CoinsChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID player;
    private final long change;
    private final String reason;

    public CoinsChangeEvent(UUID player, long change, String reason) {
        this.player = player;
        this.change = change;
        this.reason = reason;
    }

    public UUID getPlayer() { return player; }

    public long getChange() { return change; }

    public String getReason() { return reason; }

    @Override
    public HandlerList getHandlers() { return HANDLERS; }

    public static HandlerList getHandlerList() { return HANDLERS; }
}
