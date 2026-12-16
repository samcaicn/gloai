package android.os;

import android.os.BatteryStats;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IBatteryStatsWrapper {
    default boolean dumpDurationSteps(PrintWriter pw, String prefix, String header, BatteryStats.LevelStepTracker steps, boolean checkin) {
        return false;
    }

    default void dumpDailyLevelStepSummary(PrintWriter pw, String prefix, String label, BatteryStats.LevelStepTracker steps, StringBuilder tmpSb, int[] tmpOutInt) {
    }
}
