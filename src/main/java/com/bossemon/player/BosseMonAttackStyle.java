package com.bossemon.player;

public enum BosseMonAttackStyle
{
	STAB("Melee"),
	SLASH("Melee"),
	CRUSH("Melee"),
	DARTS("Ranged"),
	ARROWS("Ranged"),
	RANGED("Ranged"),
	MAGIC("Magic");

	private String category;

	BosseMonAttackStyle(String category)
	{
		this.category = category;
	}

	public String getCategory()
	{
		return this.category;
	}
}
