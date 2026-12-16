package com.bytedance.sdk.component.log.impl.a.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TTPathConst.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public static String a = "com.bytedance.openadsdk";
    public static String b = "content://" + a + ".TTMultiProvider";

    static {
        a();
    }

    public static void a() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            a = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName();
            b = "content://" + a + ".TTMultiProvider";
        }
    }
}
