package com.bossemon.player;

import net.runelite.api.Client;

import javax.inject.Inject;

// TODO: add a connection to the database.

/**
* Used for managing the player collection with a connection to an external database.
*  */
public class PlayerBosseMonCollection
{
	@Inject
	Client client;

	/**
	* If the player has no record in the database, creates one.
	* If the player HAS a record, fetch it and initialize.*/
	public void init()
	{

	}
}
