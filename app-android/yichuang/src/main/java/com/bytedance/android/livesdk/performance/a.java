package com.bytedance.android.livesdk.performance;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BatteryUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static BatteryManager a;

    private static BatteryManager d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    if (Build.VERSION.SDK_INT < 21) {
                        return null;
                    }
                    a = (BatteryManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("batterymanager"), BatteryManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            }
        }
        return a;
    }

    public static float a(Context context) {
        BatteryManager d;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!e(context2) || Build.VERSION.SDK_INT < 21 || context2 == null || (d = d(context2)) == null) {
            return -1.0f;
        }
        float longProperty = (float) d.getLongProperty(2);
        if (longProperty >= -1.0E7f && longProperty <= 1.0E7f) {
            if (!l.b()) {
                return (!l.a() || longProperty > 10000.0f) ? longProperty / 1000.0f : longProperty;
            }
            if (longProperty < -10000.0f) {
                longProperty /= 1000.0f;
            }
            return -longProperty;
        }
        return -1.0f;
    }

    public static float b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (e(context2)) {
            return ((float) d(context2).getLongProperty(3)) / 1000.0f;
        }
        return -1.0f;
    }

    public static double c(Context context) {
        if (e((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return (d(r4).getLongProperty(5) / 1.0E9d) / 1000.0d;
        }
        return -1.0d;
    }

    private static boolean e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (Build.VERSION.SDK_INT < 21 || context2 == null || d(context2) == null) ? false : true;
    }
}
