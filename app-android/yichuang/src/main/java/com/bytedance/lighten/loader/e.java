package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomBitmapFramePreparationStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class e implements com.facebook.fresco.animation.bitmap.b.a {
    private static final Class<?> a = com.facebook.fresco.animation.bitmap.b.d.class;
    private final int b;
    private int[] c;
    private f d;

    public e(int[] iArr, f fVar) {
        this(3, iArr, fVar);
    }

    public e(int i, int[] iArr, f fVar) {
        this.b = i;
        this.c = iArr;
        this.d = fVar;
    }

    @Override // com.facebook.fresco.animation.bitmap.b.a
    public void a(com.facebook.fresco.animation.bitmap.b.b bVar, com.facebook.fresco.animation.bitmap.a aVar, com.facebook.fresco.animation.a.a aVar2, int i) {
        com.facebook.fresco.animation.bitmap.b.b bVar2 = (com.facebook.fresco.animation.bitmap.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.fresco.animation.bitmap.b.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.bitmap.a aVar3 = (com.facebook.fresco.animation.bitmap.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.fresco.animation.bitmap.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.fresco.animation.a.a aVar4 = (com.facebook.fresco.animation.a.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.fresco.animation.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i2 = 1; i2 <= this.b; i2++) {
            int c = this.d.c() + i2;
            int[] iArr = this.c;
            int i3 = iArr[c % iArr.length];
            if (i3 >= this.d.d()) {
                com.facebook.common.d.a.c(a, "Preparing frame %d, last drawn: %d, but preparing frame is out of bounds", Integer.valueOf(i3), Integer.valueOf(i));
                return;
            }
            if (com.facebook.common.d.a.a(2)) {
                com.facebook.common.d.a.a(a, "Preparing frame %d, last drawn: %d", Integer.valueOf(i3), Integer.valueOf(i));
            }
            if (!bVar2.a(aVar3, aVar4, i3)) {
                return;
            }
        }
    }
}
