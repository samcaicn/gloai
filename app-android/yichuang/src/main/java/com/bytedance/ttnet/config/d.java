package com.bytedance.ttnet.config;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.reflect.Reflect;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static volatile boolean a = true;

    public static void a() {
        if (a) {
            try {
                Reflect.on(ZeusTransformUtils.forName("com.bytedance.crash.Npth", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance()).call("registerSdk", new Class[]{Integer.TYPE, String.class}, 2616, "4.0.68.2-tob");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
