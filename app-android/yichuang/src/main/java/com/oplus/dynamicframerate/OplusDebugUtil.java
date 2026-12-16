package com.oplus.dynamicframerate;

import android.app.ActivityManager;
import android.os.Build;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import com.oplus.debug.InputLog;
import java.io.PrintWriter;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusDebugUtil {
    public static final boolean DEBUG;
    public static final int DEBUG_FRAME_STABLE_PARAM;
    public static final String DEBUG_HIGH_CAPABILITY_PROPERTY = "debug.os.perf.vrr.adfr.tfc.high.capability.enable";
    public static final int DEBUG_IDLE_STABLE_FRAMES;
    public static final boolean DEBUG_PANIC;
    public static final boolean DEBUG_STABLEFRAMERATE;
    public static final boolean DEBUG_USERACTIONSTATS;
    public static final boolean DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT60;
    public static final boolean DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT90;
    public static final boolean DEFAULT_ENABLE_END_LOW_RATE;
    public static final boolean DEFAULT_IS_IN_GAME_ANIM;
    public static final boolean DEFAULT_IS_WIDESPREAD_ANIM;
    public static final int DEFAULT_TARGET_FRAME_RATE;
    public static final boolean DEFAULT_TYPE_ENABLE;
    public static final boolean DEFAULT_VELOCITY_FRAME_RATE;
    public static final String STRING_DEBUG_IDLE_STABLE_FRAMES = "debug.dynamicframerate.idlestableframes";
    public static final String STRING_DEBUG_STABLEFRAMERATE = "debug.os.perf.adfr.stable.frame.enable";
    public static final String STRING_FRAME_STABLE_PARAM = "debug.dynamicframerate.framestableparam";
    private static final String TAG = "DynamicFramerate";

    static {
        DEBUG_PANIC = SystemProperties.getBoolean("debug.os.perf.vrr.adfr.tfc.debuginfo.enable", false) || SystemProperties.getBoolean("persist.debug.os.perf.vrr.adfr.tfc.debuginfo.enable", false);
        DEBUG = DEBUG_PANIC || Build.IS_USERDEBUG;
        DEBUG_USERACTIONSTATS = SystemProperties.get(InputLog.OPLUS_IMAGE_ENGINEERING_TYPE, "").contains("preversion") || SystemProperties.getBoolean("debug.os.perf.adfr.mydebugforUserActionStats", false);
        DEBUG_STABLEFRAMERATE = SystemProperties.getBoolean(STRING_DEBUG_STABLEFRAMERATE, false);
        DEBUG_FRAME_STABLE_PARAM = SystemProperties.getInt(STRING_FRAME_STABLE_PARAM, -1);
        DEBUG_IDLE_STABLE_FRAMES = SystemProperties.getInt(STRING_DEBUG_IDLE_STABLE_FRAMES, -1);
        DEFAULT_IS_IN_GAME_ANIM = SystemProperties.getBoolean("debug.dynamicframerate.default.isInGameAnim", true);
        DEFAULT_ENABLE_END_LOW_RATE = SystemProperties.getBoolean("debug.dynamicframerate.default.enableEndLowRate", true);
        DEFAULT_IS_WIDESPREAD_ANIM = SystemProperties.getBoolean("debug.dynamicframerate.default.isWidespreadAnim", true);
        DEFAULT_TARGET_FRAME_RATE = SystemProperties.getInt("debug.dynamicframerate.default.targetFramerate", 120);
        DEFAULT_VELOCITY_FRAME_RATE = SystemProperties.getBoolean("debug.dynamicframerate.default.velocityFramerate", true);
        DEFAULT_TYPE_ENABLE = SystemProperties.getBoolean("debug.dynamicframerate.default.type_enable", false);
        DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT60 = SystemProperties.getBoolean("debug.dynamicframerate.default.enableBreakAppRate60", true);
        DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT90 = SystemProperties.getBoolean("debug.dynamicframerate.default.enableBreakAppRate90", true);
    }

    public static void i(String tag, String msg) {
        Log.i("DynamicFramerate [" + tag + "]", msg);
    }

    public static void d(String tag, String msg) {
        Log.d("DynamicFramerate [" + tag + "]", msg);
    }

    public static void v(String tag, String msg) {
        Log.v("DynamicFramerate [" + tag + "]", msg);
    }

    public static void w(String tag, String msg) {
        Log.w("DynamicFramerate [" + tag + "]", msg);
    }

    public static void e(String tag, String msg) {
        Log.e("DynamicFramerate [" + tag + "]", msg);
    }

    public static void e(String tag, String msg, Throwable tr) {
        Log.e("DynamicFramerate [" + tag + "]", msg, tr);
    }

    public static void debugI(String tag, String msg) {
        if (DEBUG) {
            Log.i("DynamicFramerate [" + tag + "]", msg);
        }
    }

    public static void trace(String msg) {
        Trace.traceBegin(8L, msg);
        Trace.traceEnd(8L);
    }

    public static void traceCounter(String counterName, int msg) {
        Trace.traceCounter(8L, counterName, msg);
    }

    public static String timmingToString(int timing) {
        switch (timing) {
            case 0:
                return "TIMING_DO_FRAME_FINISH";
            case 1:
                return "TIMING_DO_DRAW_FRAME";
            case 2:
                return "TIMING_DO_IDLE";
            case 3:
                return "TIMING_DO_WINDOW_ANIMATION";
            default:
                return "Unknown";
        }
    }

    public static String typeToString(int timing) {
        switch (timing) {
            case 1:
                return "TYPE_VIEW";
            case 2:
                return "TYPE_WINDOW";
            case 3:
                return "TYPE_FLING";
            default:
                return "TYPE_DEFAULT";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    static final class ADFRHistory {
        private static final int ENTRY_SIZE_FOR_HIGH_RAM_DEVICE = 64;
        private static final int ENTRY_SIZE_FOR_LOW_RAM_DEVICE = 12;
        private final Entry[] mEntries = new Entry[getEntrySize()];
        private int mNextIndex = 0;

        private static int getEntrySize() {
            if (ActivityManager.isLowRamDeviceStatic()) {
                return 12;
            }
            return 64;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static final class Entry {
            private String mEntryString = " ";
            private long mSetTime;

            Entry(String original) {
                set(original);
            }

            void set(String original) {
                this.mEntryString = original;
                this.mSetTime = System.currentTimeMillis();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void addEntry(String info) {
            int index = this.mNextIndex;
            if (this.mEntries[index] == null) {
                this.mEntries[index] = new Entry(info);
            } else {
                this.mEntries[index].set(info);
            }
            this.mNextIndex = (this.mNextIndex + 1) % this.mEntries.length;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void dump(PrintWriter pw, String prefix) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINESE).withZone(ZoneId.systemDefault());
            for (int i = 0; i < this.mEntries.length; i++) {
                Entry entry = this.mEntries[(this.mNextIndex + i) % this.mEntries.length];
                if (entry != null) {
                    pw.print(prefix);
                    pw.println("Entry #" + i + " " + entry.mEntryString + " " + formatter.format(Instant.ofEpochMilli(entry.mSetTime)));
                }
            }
        }
    }
}
