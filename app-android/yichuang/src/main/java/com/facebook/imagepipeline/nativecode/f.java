package com.facebook.imagepipeline.nativecode;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WebpTranscoderFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    public static boolean a = false;
    private static e b;

    static {
        try {
            b = (e) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.facebook.imagepipeline.nativecode.WebpTranscoderImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a = true;
        } catch (Throwable unused) {
            a = false;
        }
    }

    public static e a() {
        return b;
    }
}
