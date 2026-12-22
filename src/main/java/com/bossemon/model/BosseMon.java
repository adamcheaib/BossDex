package com.bossemon.model;

import net.runelite.api.NPC;

/**
 * Used to represent the different BossMons.
 *
 **/
public class BosseMon
{
	private String name;
	private int id;
	private int level;


	/**
	 * Constructor for when catching a BossMon for the first time.
	 * @param npc argument is passed via the onActorDeath() from the main file.
	 * It conducts an additonal internal control on whether it is an allowed NPC.
	 */
	public BosseMon(NPC npc)
	{
		this.name = npc.getName();
		this.id = npc.getId();
		this.level = npc.getCombatLevel();
	}

	/**
	 * Constructor used when fetching (already caught) BossMons from the database for a specific user.
	 * **/
	// TODO: replace later on with entities!
	public BosseMon(String name, int id, int level)
	{

	}
}
