package com.bytedance.lighten.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PicassoDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static n a() {
        try {
            return (n) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.lighten.loader.PicassoImageLoaderDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).asSubclass(n.class).getConstructor(new Class[0]).newInstance(new Object[0]), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
