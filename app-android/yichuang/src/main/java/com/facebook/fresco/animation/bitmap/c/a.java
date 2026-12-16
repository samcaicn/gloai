package com.facebook.fresco.animation.bitmap.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.fresco.animation.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnimatedDrawableBackendAnimationInformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements d {
    private final com.facebook.imagepipeline.a.a.a a;

    public a(com.facebook.imagepipeline.a.a.a aVar) {
        this.a = (com.facebook.imagepipeline.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.imagepipeline.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.fresco.animation.a.d
    public int e() {
        return this.a.a();
    }

    @Override // com.facebook.fresco.animation.a.d
    public int c(int i) {
        return this.a.b(i);
    }

    @Override // com.facebook.fresco.animation.a.d
    public int a() {
        return this.a.b();
    }
}
