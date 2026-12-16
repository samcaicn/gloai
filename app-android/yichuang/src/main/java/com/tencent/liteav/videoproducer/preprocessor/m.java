package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videoproducer.preprocessor.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class m implements Runnable {
    private final h a;
    private final float b;

    private m(h hVar, float f) {
        this.a = hVar;
        this.b = f;
    }

    public static Runnable a(h hVar, float f) {
        return new m(hVar, f);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        final float f = this.b;
        final com.tencent.liteav.beauty.b.i iVar = (com.tencent.liteav.beauty.b.i) hVar.b(h.b.c);
        if (iVar != null) {
            iVar.runOnDraw(new Runnable(iVar, f) { // from class: com.tencent.liteav.beauty.b.k
                private final i a;
                private final float b;

                {
                    this.a = iVar;
                    this.b = f;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    i iVar2 = this.a;
                    iVar2.e.put(1, this.b);
                    iVar2.e.put(2, 0.0f);
                }
            });
        }
    }
}
