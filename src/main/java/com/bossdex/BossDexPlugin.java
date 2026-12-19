package com.bossdex;

import com.bossdex.config.BossDexConfig;
import com.bossdex.overlay.BossDexOverlay;
import com.google.inject.Provides;

import javax.inject.Inject;

import com.jagex.oldscape.pub.OAuthApi;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.NPC;
import net.runelite.api.events.ActorDeath;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.rs.auth.Account;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
		name = "BossDex"
)
public class BossDexPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private BossDexConfig bossDexConfig;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private BossDexOverlay bossDexOverlay;

	// TODO: use this for persisting data in the database.
	private long accountHash;

	@Override
	protected void startUp() throws Exception
	{
		// TODO: fetch collected monsters here. If it fails, run from a local file. <-- double check if needed.
		log.debug("Example started!");
	}

	@Override
	protected void shutDown() throws Exception
	{
		log.debug("Example stopped!");
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{
		if (gameStateChanged.getGameState() == GameState.LOGGED_IN)
		{
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "BossDex says " + bossDexConfig.greeting(), null);
			this.accountHash = client.getAccountHash();
			overlayManager.add(bossDexOverlay);
		}
	}

	// TODO: Event for when rolling dice for the monster to be caught!
	@Subscribe
	public void onActorDeath(ActorDeath actorDeath)
	{
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorDeath.getActor().getName() + " died peacefully", null);
		NPC actorNpc = (NPC) actorDeath.getActor();
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorNpc.getId() + " died peacefully", null);

	}

	@Provides
	BossDexConfig provideBossDexConfig(ConfigManager configManager)
	{
		return configManager.getConfig(BossDexConfig.class);
	}
}
