package goofyahhdev.core.api.event;

import goofyahhdev.core.api.Punishment;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class PunishEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Punishment punishment;

    public PunishEvent(Punishment punishment) {
        this.punishment = punishment;
    }

    public Punishment getPunishment() { return punishment; }

    @Override
    public HandlerList getHandlers() { return HANDLERS; }

    public static HandlerList getHandlerList() { return HANDLERS; }
}
