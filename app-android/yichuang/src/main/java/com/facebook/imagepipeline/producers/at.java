package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SettableProducerContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class at extends d {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public at(com.facebook.imagepipeline.k.b r10, com.facebook.imagepipeline.producers.ak r11) {
        /*
            r9 = this;
            java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            com.facebook.imagepipeline.producers.ak r11 = (com.facebook.imagepipeline.producers.ak) r11
            java.lang.String r2 = r11.b()
            com.facebook.imagepipeline.producers.am r3 = r11.c()
            java.lang.Object r4 = r11.d()
            com.facebook.imagepipeline.k.b$b r5 = r11.e()
            boolean r6 = r11.f()
            boolean r7 = r11.h()
            com.facebook.imagepipeline.common.Priority r8 = r11.g()
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.at.<init>(com.facebook.imagepipeline.k.b, com.facebook.imagepipeline.producers.ak):void");
    }

    public at(com.facebook.imagepipeline.k.b bVar, String str, am amVar, Object obj, b.EnumC0128b enumC0128b, boolean z, boolean z2, Priority priority) {
        super(bVar, str, (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj, enumC0128b, z, z2, priority);
    }
}
