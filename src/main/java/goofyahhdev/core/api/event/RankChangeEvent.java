package goofyahhdev.core.api.event;

import java.util.UUID;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class RankChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID player;
    private final String rank;
    private final boolean added;

    public RankChangeEvent(UUID player, String rank, boolean added) {
        this.player = player;
        this.rank = rank;
        this.added = added;
    }

    public UUID getPlayer() { return player; }

    public String getRank() { return rank; }

    public boolean isAdded() { return added; }

    @Override
    public HandlerList getHandlers() { return HANDLERS; }

    public static HandlerList getHandlerList() { return HANDLERS; }
}
