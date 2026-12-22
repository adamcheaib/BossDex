package com.bossemon.logic;

import com.bossemon.model.BosseMon;
import net.runelite.api.*;

/**
 * Handles the dice roll for when catching a BossMon. Based on different character skills and fixed values from the bosses.
 */
public class InteractionManager
{
	/**
	 * Client must be passed externally from the main file.
	 **/
	private final Client client;

	public InteractionManager(Client client)
	{
		this.client = client;
	}


	public boolean canBeCaught(Player player, BosseMon bosseMon)
	{
		// TODO: What skills should be taken into consideration?
		// Attack, Strength, Ranged? Slayer and Prayer should be used as bonuses
		// TODO: also needs a fixed value that rolls.
		int wcLevel = client.getRealSkillLevel(Skill.WOODCUTTING);
		client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "Adam: " + wcLevel, null);

		return false;
	}

//	public void calculateChance()
}
