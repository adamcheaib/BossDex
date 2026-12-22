package com.bossemon.logic;

import com.bossemon.model.BosseMon;
import com.bossemon.player.BosseMonAttackStyle;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.client.game.ItemEquipmentStats;
import net.runelite.client.game.ItemManager;
import net.runelite.client.game.ItemStats;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/**
 * Handles the dice roll for when catching a BosseMon. Based on different character skills and fixed values from the bosses.
 * This class is what handles the main logic of catching a boss etc.
 */
@Slf4j
public class InteractionManager
{
	private ItemManager itemManager;

	/**
	 * Client must be passed externally from the main file.
	 **/
	private final Client client;

	public InteractionManager(Client client, ItemManager itemManager)
	{
		this.client = client;
		this.itemManager = itemManager;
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

	public void catchBosseMon()
	{
		Item equippedMainHand = getEquippedWeapon();
		BosseMonAttackStyle attackType = identifyWeaponType();
	}

	private Item getEquippedWeapon()
	{
		ItemContainer equippedGear = client.getItemContainer(InventoryID.EQUIPMENT);
		Item equippedMainHand = equippedGear.getItem(EquipmentInventorySlot.WEAPON.getSlotIdx());

		if (equippedMainHand == null) log.debug("Nothing equipped in main hand!");

		return equippedMainHand;
	}

	private String getEquippedItemName(Item item)
	{
		ItemComposition itemComposition = client.getItemDefinition(item.getId());
		return itemComposition.getName();
	}

	// Depending on the weapon equipped and used, the chance to catch increases or decreases.
	private BosseMonAttackStyle identifyWeaponType()
	{
		Item equippedMainHand = getEquippedWeapon();

		if (equippedMainHand == null) return null;

		try
		{
			ItemStats itemStats = itemManager.getItemStats(equippedMainHand.getId());
			ItemEquipmentStats equipmentStats = itemStats.getEquipment();
			HashMap<BosseMonAttackStyle, Integer> weaponAttackStats = new HashMap<>();

			int crushPwr = equipmentStats.getAcrush();
			int magicPwr = equipmentStats.getAmagic();
			int rangePwr = equipmentStats.getArange();
			int slashPwr = equipmentStats.getAslash();
			int stabPwr = equipmentStats.getAstab();

			weaponAttackStats.put(BosseMonAttackStyle.CRUSH, crushPwr);
			weaponAttackStats.put(BosseMonAttackStyle.MAGIC, magicPwr);
			weaponAttackStats.put(BosseMonAttackStyle.RANGED, rangePwr);
			weaponAttackStats.put(BosseMonAttackStyle.SLASH, slashPwr);
			weaponAttackStats.put(BosseMonAttackStyle.STAB, stabPwr);

			BosseMonAttackStyle highestStat = BosseMonAttackStyle.CRUSH;

			for (BosseMonAttackStyle attackStyle : weaponAttackStats.keySet())
			{
				if (weaponAttackStats.get(attackStyle) > weaponAttackStats.get(highestStat)) highestStat = attackStyle;
			}

			return highestStat;
		} catch (Exception e)
		{
			return null;
		}
	}

	private double calculateChanceToCatch(BosseMon bosseMon, BosseMonAttackStyle attackStyle)
	{
		return 0;
	}
}
