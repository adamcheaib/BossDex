package com.bossemon.player;

public enum AttackStyles
{
	STAB("Melee"),
	SLASH("Melee"),
	CRUSH("Melee"),
	DARTS("Ranged"),
	ARROWS("Ranged"),
	BOLTS("Ranged"),
	AIR("Magic"),
	FIRE("Magic"),
	WATER("Magic"),
	EARTH("Magic");

	private String category;

	AttackStyles(String category)
	{
		this.category = category;
	}

	public String getCategory()
	{
		return this.category;
	}
}
