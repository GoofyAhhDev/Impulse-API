package goofyahhdev.core.api;

import java.util.Set;
import java.util.UUID;

public interface RankAPI {

    /** @return the highest visible rank, or null */
    String getRank(UUID player);

    String getDisplayName(UUID player);

    String getPrefix(UUID player);

    String getColor(UUID player);

    int getPriority(UUID player);

    boolean isStaff(UUID player);

    boolean hasPermission(UUID player, String permission);

    boolean exists(String rank);

    Set<String> getAvailableRanks();
}
