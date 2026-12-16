package com.bytedance.android.live.core.setting.v2.helper;

import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ConvertHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static boolean a(Object obj, boolean z) {
        if (obj != null) {
            Boolean a2 = a(obj);
            if (a2 != null) {
                return a2.booleanValue();
            }
            Integer b2 = b(obj);
            if (b2 != null) {
                return b2.intValue() != 0;
            }
        }
        return z;
    }

    public static double a(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (Exception e) {
            LiveSettingOldContext.a("ConvertHelper", e);
            return d;
        }
    }

    public static int a(long j, int i) {
        if (j <= 2147483647L && j >= -2147483648L) {
            try {
                return Integer.parseInt(String.valueOf(j));
            } catch (Exception e) {
                LiveSettingOldContext.a("ConvertHelper", e);
            }
        }
        return i;
    }

    public static float a(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (Exception e) {
            LiveSettingOldContext.a("ConvertHelper", e);
            return f;
        }
    }

    private static Boolean a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        }
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            return null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        if ("true".equalsIgnoreCase(str)) {
            return true;
        }
        return "false".equalsIgnoreCase(str) ? false : null;
    }

    private static Integer b(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return (Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
        }
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            return null;
        }
        try {
            return Integer.valueOf((int) Double.parseDouble((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
