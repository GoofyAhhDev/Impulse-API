package goofyahhdev.core.api;

import java.util.UUID;

public final class Punishment {

    private final String id;
    private final String type;
    private final UUID player;
    private final String actor;
    private final String reason;
    private final long issuedAt;
    private final long seconds;
    private final boolean active;

    public Punishment(String id, String type, UUID player, String actor, String reason, long issuedAt, long seconds, boolean active) {
        this.id = id;
        this.type = type;
        this.player = player;
        this.actor = actor;
        this.reason = reason;
        this.issuedAt = issuedAt;
        this.seconds = seconds;
        this.active = active;
    }

    public String getId() { return id; }

    public String getType() { return type; }

    public UUID getPlayer() { return player; }

    public String getActor() { return actor; }

    public String getReason() { return reason; }

    public long getIssuedAt() { return issuedAt; }

    public long getSeconds() { return seconds; }

    public boolean isActive() { return active; }
}
