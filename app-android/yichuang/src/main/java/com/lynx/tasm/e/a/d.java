package com.lynx.tasm.e.a;

import android.graphics.Canvas;

/* compiled from: RenderNodeV18Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class d extends c {
    @Override // com.lynx.tasm.e.a.c, com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public Canvas a(int i, int i2) {
        return this.f5g.start(i, i2);
    }

    @Override // com.lynx.tasm.e.a.c, com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        this.f5g.end();
        this.f5g.setCaching(true);
        this.f5g.setLeftTopRightBottom(this.a, this.b, this.c, this.f2d);
    }
}
