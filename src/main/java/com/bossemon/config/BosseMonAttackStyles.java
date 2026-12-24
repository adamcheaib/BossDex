package com.bossemon.config;

public enum BosseMonAttackStyles
{
	STAB("Melee"),
	SLASH("Melee"),
	CRUSH("Melee"),
	RANGED("Ranged"),
	MAGIC("Magic");

	private String category;

	BosseMonAttackStyles(String category)
	{
		this.category = category;
	}

	public String getCategory()
	{
		return this.category;
	}
}
