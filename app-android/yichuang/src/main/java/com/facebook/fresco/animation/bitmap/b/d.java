package com.facebook.fresco.animation.bitmap.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FixedNumberBitmapFramePreparationStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements a {
    private static final Class<?> a = d.class;
    private final int b;

    public d() {
        this(3);
    }

    public d(int i) {
        this.b = i;
    }

    @Override // com.facebook.fresco.animation.bitmap.b.a
    public void a(b bVar, com.facebook.fresco.animation.bitmap.a aVar, com.facebook.fresco.animation.a.a aVar2, int i) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.bitmap.a aVar3 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.a.a aVar4 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i2 = 1; i2 <= this.b; i2++) {
            int e = (i + i2) % aVar4.e();
            if (com.facebook.common.d.a.a(2)) {
                com.facebook.common.d.a.a(a, "Preparing frame %d, last drawn: %d", Integer.valueOf(e), Integer.valueOf(i));
            }
            if (!bVar2.a(aVar3, aVar4, e)) {
                return;
            }
        }
    }
}
