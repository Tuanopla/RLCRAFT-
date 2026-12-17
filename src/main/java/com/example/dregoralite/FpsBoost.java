package com.example.dregoralite;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.input.Keyboard;

@Mod.EventBusSubscriber(modid = DregoraLite.ID, value = Side.CLIENT)
public class FpsBoost {
    private static final KeyBinding KEY =
            new KeyBinding("FPS Boost (bat/tat)", Keyboard.KEY_F10, "Dregora Lite");
    private static boolean on;
    private static int distance, particles, clouds, mobDistance;
    private static boolean shadows, fancy;

    static {
        ClientRegistry.registerKeyBinding(KEY);
    }

    @SubscribeEvent
    public static void onKey(InputEvent.KeyInputEvent event) {
        if (!KEY.isPressed()) return;
        Minecraft mc = Minecraft.getMinecraft();
        GameSettings s = mc.gameSettings;
        on = !on;
        if (on) {
            distance = s.renderDistanceChunks;
            particles = s.particleSetting;
            clouds = s.clouds;
            shadows = s.entityShadows;
            fancy = s.fancyGraphics;
            mobDistance = LiteConfig.mobRenderDistance;

            s.renderDistanceChunks = Math.min(distance, 6);
            s.particleSetting = 2;
            s.clouds = 0;
            s.entityShadows = false;
            s.fancyGraphics = false;
            LiteConfig.mobRenderDistance = 32;
        } else {
            s.renderDistanceChunks = distance;
            s.particleSetting = particles;
            s.clouds = clouds;
            s.entityShadows = shadows;
            s.fancyGraphics = fancy;
            LiteConfig.mobRenderDistance = mobDistance;
        }
        mc.renderGlobal.loadRenderers();
        if (mc.player != null) {
            mc.player.sendStatusMessage(new TextComponentString("FPS Boost: " + (on ? "BAT" : "TAT")), true);
        }
    }
}
