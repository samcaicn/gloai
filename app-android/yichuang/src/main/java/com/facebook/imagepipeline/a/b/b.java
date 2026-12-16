package com.facebook.imagepipeline.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnimatedFactoryProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static boolean a;
    private static a b;
    private static f c;
    private static int d;

    public static a a(com.facebook.imagepipeline.b.f fVar, com.facebook.imagepipeline.core.e eVar, h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> hVar) {
        com.facebook.imagepipeline.core.e eVar2 = (com.facebook.imagepipeline.core.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.core.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!a) {
            try {
                b = (a) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(com.facebook.imagepipeline.b.f.class, com.facebook.imagepipeline.core.e.class, h.class).newInstance(fVar, eVar2, hVar), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable unused) {
            }
            if (b != null) {
                a = true;
            }
        }
        return b;
    }

    public static f a() {
        return c;
    }

    public static void a(int i) {
        d = i;
    }

    public static int b() {
        return d;
    }
}
