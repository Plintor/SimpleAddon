package com.simple.addon.utils.notware.misc;

import com.simple.addon.modules.notware.chat.BurrowAlertNW;
import com.simple.addon.utils.notware.chat.EzUtil;

public class Stats {
    public static int kills = 0;
    public static int deaths = 0;
    public static int killStreak = 0;
    public static int highscore = 0;
    public static long rpcStart = System.currentTimeMillis() / 1000L;

    public static void reset() {
        kills = 0;
        deaths = 0;
        killStreak = 0;
        highscore = 0;
        BurrowAlertNW.burrowedPlayers.clear();
        EzUtil.currentTargets.clear();
    }
}
