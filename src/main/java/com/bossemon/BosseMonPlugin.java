package com.bossemon;

import com.bossemon.config.BosseMonConfig;
import com.bossemon.logic.InteractionManager;
import com.bossemon.overlay.BosseMonOverlay;
import com.google.inject.Provides;

import javax.inject.Inject;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.events.ActorDeath;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
		name = "BosseMon"
)
public class BosseMonPlugin extends Plugin
{
	// Test
	@Inject
	private Client client;

	@Inject
	private BosseMonConfig bosseMonConfig;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private BosseMonOverlay bosseMonOverlay;

	// TODO: use this for persisting data in the database.
	private long accountHash;

	private InteractionManager interactionManager;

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
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "BossDex says " + bosseMonConfig.greeting(), null);
			this.accountHash = client.getAccountHash();
			this.interactionManager = new InteractionManager(client);
			ItemContainer k = client.getItemContainer(InventoryID.EQUIPMENT.getId());
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "You are wielding: " + k.getItem(0), null);
//			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "You are wielding: dickos", null);
		}
	}

	// TODO: Event for when rolling dice for the monster to be caught!
	@Subscribe
	public void onActorDeath(ActorDeath actorDeath)
	{
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorDeath.getActor().getName() + " died peacefully", null);
		NPC actorNpc = (NPC) actorDeath.getActor();
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorNpc.getId() + " died peacefully", null);

		// TODO: This needs to be either from the player or the player's party!
		String killer = actorNpc.getInteracting().getName();
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorNpc.getId() + " died peacefully by " + killer, null);
	}


	@Provides
	BosseMonConfig provideBossDexConfig(ConfigManager configManager)
	{
		return configManager.getConfig(BosseMonConfig.class);
	}
}
