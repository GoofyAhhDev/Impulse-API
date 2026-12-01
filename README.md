# Impulse API

```xml
<repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
</repository>

<dependency>
    <groupId>com.github.GoofyAhhDev</groupId>
    <artifactId>Impulse-API</artifactId>
    <version>0.1.0</version>
    <scope>provided</scope>
</dependency>
```

Add `depend: [Impulse]` to your `plugin.yml`. Do not shade the API.

```java
ImpulseAPI impulse = ImpulseAPI.get();

impulse.getCoins().takeCoins(uuid, 500, "Server rental").whenComplete((paid, error) ->
        Bukkit.getScheduler().runTask(plugin, () -> {
            if (error != null) player.sendMessage("Something went wrong.");
            else if (!paid) player.sendMessage("Not enough coins.");
            else startServer(player);
        }));
```

Methods that return a `CompletableFuture` complete off the main thread. Call everything else on the main thread.

Events: `CoinsChangeEvent`, `RankChangeEvent`, `PunishEvent`. They fire on the server where the change was made.

## License

[MIT](LICENSE). You may use, copy, modify and distribute this API, as long as you keep the copyright and license notice.
