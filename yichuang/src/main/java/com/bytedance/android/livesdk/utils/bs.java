package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UIUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bs {
    public static float a(Context context, float f) {
        return TypedValue.applyDimension(2, f, ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics());
    }

    public static float b(Context context, float f) {
        return (f * ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f;
    }

    public static int c(Context context, float f) {
        return (int) ((f / ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f);
    }

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return 0;
        }
        int screenWidth = UIUtils.getScreenWidth(context2);
        int screenHeight = UIUtils.getScreenHeight(context2);
        return screenHeight > screenWidth ? screenWidth : screenHeight;
    }

    public static int b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return 0;
        }
        int screenWidth = UIUtils.getScreenWidth(context2);
        int screenHeight = UIUtils.getScreenHeight(context2);
        return screenHeight < screenWidth ? screenWidth : screenHeight;
    }

    public static int a(String str) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return -16777216;
        }
    }
}
