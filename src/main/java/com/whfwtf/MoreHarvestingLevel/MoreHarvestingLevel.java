package com.whfwtf.MoreHarvestingLevel;

import net.minecraftforge.common.TierSortingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

@Mod("moreharvestinglevel")
public class MoreHarvestingLevel {

    public MoreHarvestingLevel() {
        FMLJavaModLoadingContext.get().getModEventBus()
                .addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            registerTier(LEVEL_5, new ResourceLocation("tieraddon", "level_5"),
                    List.of(net.minecraft.world.item.Tiers.NETHERITE), List.of());
            registerTier(LEVEL_6, new ResourceLocation("tieraddon", "level_6"),
                    List.of(LEVEL_5), List.of());
            registerTier(LEVEL_7, new ResourceLocation("tieraddon", "level_7"),
                    List.of(LEVEL_6), List.of());
        });
    }

    private void registerTier(Tier tier, ResourceLocation id,
                              List<Tier> after, List<Tier> before) {
        TierSortingRegistry.registerTier(
                tier,
                id,
                (List) after,   // 强制向上转型，绕过泛型不匹配
                (List) before
        );;
    }

    /* 三个等级常量 */
    public static final Tier LEVEL_5 = new SimpleTier(5, 2000, 9f, 4f, 15);
    public static final Tier LEVEL_6 = new SimpleTier(6, 3000, 11f, 5f, 20);
    public static final Tier LEVEL_7 = new SimpleTier(7, 4000, 13f, 6f, 25);

    /* 1.20.1 可用的 Tier 实现 */
    private record SimpleTier(int level, int uses, float speed, float damage, int enchant) implements Tier {
        public int getUses() { return uses; }
        public float getSpeed() { return speed; }
        public float getAttackDamageBonus() { return damage; }
        public int getLevel() { return level; }
        public int getEnchantmentValue() { return enchant; }
        public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
    }
}