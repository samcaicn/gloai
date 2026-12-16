package com.lynx.tasm.e.a;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RenderNodeV29Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class g extends a {
    private RenderNode a;

    @Override // com.lynx.tasm.e.a.a
    void c() {
        this.a = new RenderNode("");
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(Canvas canvas) {
        ((RecordingCanvas) ZeusTransformUtils.preCheckCast(canvas, RecordingCanvas.class, "com.byted.broadcast.lite")).drawRenderNode(this.a);
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(int i, int i2, int i3, int i4) {
        this.a.setPosition(i, i2, i3, i4);
    }

    @Override // com.lynx.tasm.e.a.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecordingCanvas a(int i, int i2) {
        return this.a.beginRecording();
    }

    @Override // com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        this.a.endRecording();
    }

    @Override // com.lynx.tasm.e.a.a
    public boolean d() {
        return this.a.hasDisplayList();
    }
}
