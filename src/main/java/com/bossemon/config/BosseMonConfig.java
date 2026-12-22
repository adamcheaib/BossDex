package com.bossemon.config;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("BosseMon")
public interface BosseMonConfig extends Config
{
	@ConfigItem(
			keyName = "greeting",
			name = "Welcome Greeting",
			description = "The message to show to the user when they login"
	)
	default String greeting()
	{
		return "Motherfucker!";
	}

	@ConfigItem(
			keyName="akosdskad",
			name="QWUQEUQWE",
			description = "aoskdaoskd"
	)
	default String hoho()
	{
		return "HOHO NIQ";
	}
}
