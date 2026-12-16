package com.tencent.liteav.videoproducer.capture;

import java.util.Comparator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ai implements Comparator {
    private static final ai a = new ai();

    private ai() {
    }

    public static Comparator a() {
        return a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((com.tencent.liteav.base.util.n) obj2).b() - ((com.tencent.liteav.base.util.n) obj).b();
    }
}
