package goofyahhdev.core.api;

import org.bukkit.Bukkit;

public interface ImpulseAPI {

    CoinAPI getCoins();

    RankAPI getRanks();

    TagAPI getTags();

    PunishmentAPI getPunishments();

    PlayerAPI getPlayers();

    StaffAPI getStaff();

    NetworkAPI getNetwork();

    /** @return the API, or null when Impulse is not enabled */
    static ImpulseAPI get() {
        return Bukkit.getServicesManager().load(ImpulseAPI.class);
    }
}
