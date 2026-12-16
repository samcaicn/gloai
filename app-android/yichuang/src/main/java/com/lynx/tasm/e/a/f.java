package com.lynx.tasm.e.a;

import android.graphics.Canvas;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RenderNodeV23Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class f extends a {
    private RenderNode a;

    @Override // com.lynx.tasm.e.a.a
    void c() {
        this.a = RenderNode.create("", (View) null);
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(Canvas canvas) {
        ((DisplayListCanvas) ZeusTransformUtils.preCheckCast(canvas, DisplayListCanvas.class, "com.byted.broadcast.lite")).drawRenderNode(this.a);
    }

    @Override // com.lynx.tasm.e.a.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DisplayListCanvas a(int i, int i2) {
        return this.a.start(i, i2);
    }

    @Override // com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        this.a.end((DisplayListCanvas) ZeusTransformUtils.preCheckCast(canvas, DisplayListCanvas.class, "com.byted.broadcast.lite"));
    }

    @Override // com.lynx.tasm.e.a.a
    public boolean d() {
        return this.a.isValid();
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(int i, int i2, int i3, int i4) {
        this.a.setLeftTopRightBottom(i, i2, i3, i4);
    }
}
