package com.bossemon;

import com.bossemon.config.BosseMonConfig;
import com.bossemon.logic.InteractionManager;
import com.bossemon.overlay.BosseMonOverlay;
import com.bossemon.service.BossemonService;
import com.bossemon.service.PlayerCollectionService;
import com.google.inject.Provides;

import javax.inject.Inject;

import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.api.events.ActorDeath;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
		name = "BosseMon"
)
public class BosseMonPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private BosseMonConfig bosseMonConfig;

	@Inject
	private ItemManager itemManager;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private BosseMonOverlay bosseMonOverlay;

	@Inject
	private BossemonService bossemonService;

	@Inject
	PlayerCollectionService playerCollectionService;

	// TODO: use this for persisting data in the database/JSON file.
	private long accountHash;

	private InteractionManager interactionManager;

	@Override
	protected void startUp() throws Exception
	{
		// TODO: fetch collected monsters here. If it fails, run from a local file. <-- double check if needed.
		log.debug("Example started!");
		bossemonService.populate();
		String username = client.getLocalPlayer().getName();
		playerCollectionService.populate(String.valueOf(accountHash), username);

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
			this.interactionManager = new InteractionManager(client, itemManager);
			log.debug("Account hash: " + accountHash);
		}
	}

	// TODO: Event for when rolling dice for the monster to be caught!
	@Subscribe
	public void onActorDeath(ActorDeath actorDeath)
	{

		NPC actorNpc = (NPC) actorDeath.getActor();
		boolean theKilla = actorNpc.getInteracting() == client.getLocalPlayer();

		// TODO: Ensures that this only triggers if it is the player themselves that kill the mob.
		// TODO: Needs to be implemented so that it is the player themselves or a party member!
		if (theKilla)
		{
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "You are da killa!", null);
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorDeath.getActor().getName() + " died peacefully", null);
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorNpc.getId() + " died peacefully", null);

			String killer = actorNpc.getInteracting().getName();
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", actorNpc.getId() + " died peacefully by " + killer, null);


		}

		interactionManager.catchBosseMon();
	}


	@Provides
	BosseMonConfig provideBossDexConfig(ConfigManager configManager)
	{
		return configManager.getConfig(BosseMonConfig.class);
	}
}
