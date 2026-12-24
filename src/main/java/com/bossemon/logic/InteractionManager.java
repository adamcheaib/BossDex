package com.bossemon.logic;

import com.bossemon.config.BosseMonAttackStyles;
import com.bossemon.model.BosseMon;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.*;
import net.runelite.client.game.ItemEquipmentStats;
import net.runelite.client.game.ItemManager;
import net.runelite.client.game.ItemStats;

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


	public boolean canBeCaught(Player player, BosseMon BosseMon)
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
		BosseMonAttackStyles attackType = getMainWeaponAttackStyle();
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
	private BosseMonAttackStyles getMainWeaponAttackStyle()
	{
		Item equippedMainHand = getEquippedWeapon();

		if (equippedMainHand == null) return null;

		try
		{
			ItemStats itemStats = itemManager.getItemStats(equippedMainHand.getId());
			ItemEquipmentStats equipmentStats = itemStats.getEquipment();
			HashMap<BosseMonAttackStyles, Integer> weaponAttackStats = new HashMap<>();

			int crushPwr = equipmentStats.getAcrush();
			int magicPwr = equipmentStats.getAmagic();
			int rangePwr = equipmentStats.getArange();
			int slashPwr = equipmentStats.getAslash();
			int stabPwr = equipmentStats.getAstab();

			weaponAttackStats.put(BosseMonAttackStyles.CRUSH, crushPwr);
			weaponAttackStats.put(BosseMonAttackStyles.MAGIC, magicPwr);
			weaponAttackStats.put(BosseMonAttackStyles.RANGED, rangePwr);
			weaponAttackStats.put(BosseMonAttackStyles.SLASH, slashPwr);
			weaponAttackStats.put(BosseMonAttackStyles.STAB, stabPwr);

			BosseMonAttackStyles highestStat = BosseMonAttackStyles.CRUSH;

			for (BosseMonAttackStyles attackStyle : weaponAttackStats.keySet())
			{
				if (weaponAttackStats.get(attackStyle) > weaponAttackStats.get(highestStat)) highestStat = attackStyle;
			}

			return highestStat;
		} catch (Exception e)
		{
			return null;
		}
	}

	private double calculateChanceToCatch(BosseMon bosseMonster, BosseMonAttackStyles attackStyle)
	{
		return 0;
	}
}
