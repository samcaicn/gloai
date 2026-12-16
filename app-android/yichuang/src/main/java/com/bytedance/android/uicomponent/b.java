package com.bytedance.android.uicomponent;

import android.content.Context;
import android.util.DisplayMetrics;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UIUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static final int a(Context context) {
        DisplayMetrics displayMetrics;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || (displayMetrics = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static float a(Context context, float f) {
        return (f * ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f;
    }

    public static int b(Context context, float f) {
        return (int) ((f / ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density) + 0.5f);
    }
}
