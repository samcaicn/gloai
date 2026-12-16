package com.lynx.tasm.utils;

import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.lynx.tasm.base.LLog;

/* compiled from: UnitUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l {
    @Deprecated
    public static float a(String str) {
        return a(str, 0.0f);
    }

    @Deprecated
    public static float a(String str, float f2) {
        return a(str, 0.0f, 0.0f, 0.0f, 0.0f, f2);
    }

    public static float a(String str, float f2, float f3, float f4, float f5) {
        return a(str, f2, f3, f4, f5, 0.0f, DisplayMetricsHolder.b());
    }

    public static float a(String str, float f2, float f3, float f4, float f5, DisplayMetrics displayMetrics) {
        return a(str, f2, f3, f4, f5, 0.0f, displayMetrics);
    }

    public static float a(String str, float f2, float f3, float f4, float f5, float f6) {
        return a(str, f2, f3, f4, f5, f6, DisplayMetricsHolder.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [float] */
    /* JADX WARN: Type inference failed for: r6v11, types: [float] */
    /* JADX WARN: Type inference failed for: r6v12, types: [float] */
    /* JADX WARN: Type inference failed for: r6v3, types: [float] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [float] */
    /* JADX WARN: Type inference failed for: r6v9, types: [float] */
    public static float a(String str, float f2, float f3, float f4, float f5, float f6, DisplayMetrics displayMetrics) {
        int length = TextUtils.isEmpty(str) ? 0 : str.length();
        if (length > 3) {
            try {
            } catch (Throwable unused) {
                LLog.d("lynx", "Number parse error from value = " + str + " to px!");
            }
            if (str.endsWith("rpx")) {
                str = displayMetrics.widthPixels * Float.parseFloat(str.substring(0, length - 3));
                f6 = str / 750.0f;
                return f6;
            }
        }
        if (length > 3 && str.endsWith("ppx")) {
            f6 = Float.parseFloat(str.substring(0, length - 3));
        } else if (length > 2 && str.endsWith("px")) {
            f6 = h.a(Float.parseFloat(str.substring(0, length - 2)));
        } else if (length > 1 && str.endsWith("%")) {
            str = Float.parseFloat(str.substring(0, length - 1));
            f6 = str / 100.0f;
        } else if (length > 3 && str.endsWith("rem")) {
            str = Float.parseFloat(str.substring(0, length - 3));
            f6 = f2 * str;
        } else if (length > 2 && str.endsWith("em")) {
            str = Float.parseFloat(str.substring(0, length - 2));
            f6 = f3 * str;
        } else if (length > 2 && str.endsWith("vw")) {
            str = Float.parseFloat(str.substring(0, length - 2));
            f6 = (f4 * str) / 100.0f;
        } else if (length > 2 && str.endsWith("vh")) {
            str = Float.parseFloat(str.substring(0, length - 2));
            f6 = (f5 * str) / 100.0f;
        } else if (length > 0) {
            f6 = Float.parseFloat(str);
        }
        return f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static float a(String str, float f2, float f3, float f4, float f5, float f6, float f7, DisplayMetrics displayMetrics) {
        int length = TextUtils.isEmpty(str) ? 0 : str.length();
        if (length > 1) {
            try {
                if (str.endsWith("%")) {
                    str = (Float.parseFloat(str.substring(0, length - 1)) * f6) / 100.0f;
                    f7 = str;
                    return f7;
                }
            } catch (Throwable unused) {
                LLog.d("lynx", "Number parse error from value = " + str + " to px!");
                return f7;
            }
        }
        str = a(str, f2, f3, f4, f5, f7, displayMetrics);
        f7 = str;
        return f7;
    }
}
