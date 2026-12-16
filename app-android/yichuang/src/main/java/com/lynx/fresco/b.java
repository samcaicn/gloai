package com.lynx.fresco;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LoopCountModifyingBackend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends com.facebook.fresco.animation.a.b {
    private int a;

    public b(com.facebook.fresco.animation.a.a aVar, int i) {
        super((com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = i;
    }

    @Override // com.facebook.fresco.animation.a.b, com.facebook.fresco.animation.a.d
    public int a() {
        return this.a;
    }
}
