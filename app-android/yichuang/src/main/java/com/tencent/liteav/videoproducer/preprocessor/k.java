package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videoproducer.preprocessor.h;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class k implements Runnable {
    private final h a;
    private final List b;

    private k(h hVar, List list) {
        this.a = hVar;
        this.b = list;
    }

    public static Runnable a(h hVar, List list) {
        return new k(hVar, list);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        List<com.tencent.liteav.beauty.b.o> list = this.b;
        if (list != null && !list.isEmpty()) {
            com.tencent.liteav.beauty.b.n nVar = (com.tencent.liteav.beauty.b.n) hVar.a(h.b.e);
            nVar.a();
            nVar.a(list);
            com.tencent.liteav.beauty.a.h(hVar.a);
            return;
        }
        hVar.c(h.b.e);
    }
}
