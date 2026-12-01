package goofyahhdev.core.api;

import java.util.UUID;

public interface StaffAPI {

    boolean isVanished(UUID player);

    boolean isFrozen(UUID player);
}
