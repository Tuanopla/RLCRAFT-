package com.example.dregoralite;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = DregoraLite.ID, value = Side.CLIENT)
public class ClientCulling {
    @SubscribeEvent
    public static void onRender(RenderLivingEvent.Pre<EntityLivingBase> event) {
        EntityLivingBase e = event.getEntity();
        // Giu nguyen nguoi choi, boss va mob lon (rong, golem...)
        if (e instanceof EntityPlayer || !e.isNonBoss() || e.width > 2F || e.height > 3F) return;
        if (tooFar(e, LiteConfig.mobRenderDistance)) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onNameTag(RenderLivingEvent.Specials.Pre<EntityLivingBase> event) {
        if (tooFar(event.getEntity(), LiteConfig.nameTagDistance)) event.setCanceled(true);
    }

    private static boolean tooFar(Entity e, int max) {
        Entity view = Minecraft.getMinecraft().getRenderViewEntity();
        return max > 0 && view != null && view.getDistanceSq(e) > (double) max * max;
    }
}
