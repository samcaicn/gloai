package android.media.internal.exo.util;

import androidx.annotation.Size;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class Log {
    private static int logLevel;

    public static void d(@Size(max = 23) String str, String str2) {
        if (logLevel == 0) {
            android.util.Log.d(str, str2);
        }
    }

    public static void w(@Size(max = 23) String str, String str2) {
        if (logLevel <= 2) {
            android.util.Log.w(str, str2);
        }
    }

    public static void e(@Size(max = 23) String str, String str2) {
        if (logLevel <= 3) {
            android.util.Log.e(str, str2);
        }
    }
}
