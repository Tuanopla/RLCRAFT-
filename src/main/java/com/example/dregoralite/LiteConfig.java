package com.example.dregoralite;

import net.minecraftforge.common.config.Config;

@Config(modid = DregoraLite.ID)
public class LiteConfig {
    @Config.Comment("Khong ve mob o xa hon khoang cach nay (block). 0 = tat")
    public static int mobRenderDistance = 48;

    @Config.Comment("An ten tren dau mob/nguoi choi o xa hon (block). 0 = tat")
    public static int nameTagDistance = 24;

    @Config.Comment("Gop vat pham roi trong ban kinh nay (block). 0 = tat")
    public static double itemMergeRadius = 2.5;

    @Config.Comment("Gop orb kinh nghiem trong ban kinh nay (block). 0 = tat")
    public static double xpMergeRadius = 3.0;

    @Config.Comment("So tick giua moi lan gop (20 tick = 1 giay)")
    @Config.RangeInt(min = 10, max = 1200)
    public static int mergeInterval = 40;
}
