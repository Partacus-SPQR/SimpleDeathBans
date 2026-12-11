package com.simpledeathbans;

import com.simpledeathbans.client.SinglePlayerBanHandler;
import com.simpledeathbans.compat.ScreenCompat;
import com.simpledeathbans.config.ModMenuIntegration;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;

public final class DeathBanGameTest implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext context) {
        try (var world = context.worldBuilder().create()) {
            var server = world.getServer();
            context.runOnClient(client -> ScreenCompat.open(client, ModMenuIntegration.getConfigScreen(null)));
            context.waitTicks(3);
            context.runOnClient(client -> ScreenCompat.open(client, null));
            var playerId = server.computeOnServer(instance -> {
                var player = instance.getPlayerList().getPlayers().getFirst();
                player.kill(player.level());
                return player.getUUID();
            });
            var bans = SimpleDeathBans.getInstance().getBanDataManager();
            if (!server.computeOnServer(instance -> bans.isBanned(playerId))) {
                throw new AssertionError("Death did not create a server ban");
            }
            context.waitFor(client -> SinglePlayerBanHandler.isBannedRaw()
                    && SinglePlayerBanHandler.getRemainingTimeMs() > 0);
            server.runCommand("sdb unban @a[limit=1]");
            context.waitFor(client -> !SinglePlayerBanHandler.isBannedRaw());
            if (server.computeOnServer(instance -> bans.isBanned(playerId) || bans.getTier(playerId) != 1)) {
                throw new AssertionError("Unban must clear the ban and preserve the first death tier");
            }
        }
    }
}
