package com.example.dregoralite;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = DregoraLite.ID)
public class EntityMerger {
    @SubscribeEvent
    public static void onTick(TickEvent.WorldTickEvent event) {
        World world = event.world;
        if (world.isRemote || event.phase != TickEvent.Phase.END
                || world.getTotalWorldTime() % LiteConfig.mergeInterval != 0) return;

        for (Entity e : new ArrayList<>(world.loadedEntityList)) {
            if (e.isDead) continue;
            if (e instanceof EntityItem && LiteConfig.itemMergeRadius > 0) {
                mergeItem(world, (EntityItem) e);
            } else if (e instanceof EntityXPOrb && LiteConfig.xpMergeRadius > 0) {
                mergeXp(world, (EntityXPOrb) e);
            }
        }
    }

    private static void mergeItem(World world, EntityItem base) {
        if (base.cannotPickup()) return;
        for (EntityItem other : world.getEntitiesWithinAABB(EntityItem.class,
                base.getEntityBoundingBox().grow(LiteConfig.itemMergeRadius))) {
            if (other == base || other.isDead || other.cannotPickup()
                    || !Objects.equals(base.getOwner(), other.getOwner())) continue;
            ItemStack a = base.getItem();
            ItemStack b = other.getItem();
            if (!ItemStack.areItemsEqual(a, b) || !ItemStack.areItemStackTagsEqual(a, b)
                    || !a.areCapsCompatible(b)
                    || a.getCount() + b.getCount() > a.getMaxStackSize()) continue;
            ItemStack merged = a.copy();
            merged.grow(b.getCount());
            base.setItem(merged);
            other.setDead();
        }
    }

    private static void mergeXp(World world, EntityXPOrb base) {
        for (EntityXPOrb other : world.getEntitiesWithinAABB(EntityXPOrb.class,
                base.getEntityBoundingBox().grow(LiteConfig.xpMergeRadius))) {
            if (other == base || other.isDead || base.xpValue + other.xpValue > 30000) continue;
            base.xpValue += other.xpValue;
            other.setDead();
        }
    }
}
