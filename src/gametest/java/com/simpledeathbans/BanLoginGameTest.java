package com.simpledeathbans;

import java.net.InetSocketAddress;
import java.util.UUID;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.players.NameAndId;

public final class BanLoginGameTest {
    @GameTest
    public void bannedPlayerCannotRejoin(GameTestHelper helper) {
        var server = helper.getLevel().getServer();
        var bans = SimpleDeathBans.getInstance().getBanDataManager();
        var account = new NameAndId(UUID.randomUUID(), "BanTest");
        var address = new InetSocketAddress("127.0.0.1", 25565);
        var players = server.getPlayerList();
        if (players.canPlayerLogin(address, account) != null) {
            throw new AssertionError("Fresh player must be allowed to join");
        }
        bans.createBan(account.id(), account.name(), 1);
        var reason = players.canPlayerLogin(address, account);
        if (reason == null || !reason.getString().contains("BANNED")) {
            throw new AssertionError("Login must be denied with the death ban message");
        }
        bans.unbanPlayer(account.id());
        if (players.canPlayerLogin(address, account) != null) {
            throw new AssertionError("Player must be allowed back after an unban");
        }
        helper.succeed();
    }
}
