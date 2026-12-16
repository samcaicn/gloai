package com.lynx.tasm.e.a;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.DisplayList;
import android.view.HardwareCanvas;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RenderNodeV16Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class c extends b {
    @Override // com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    void c() {
        try {
            if (this.h == null) {
                this.h = ZeusTransformUtils.forName("android.view.GLES20DisplayList", "com.byted.broadcast.lite").getDeclaredConstructor(String.class);
                this.h.setAccessible(true);
            }
            this.f5g = (DisplayList) ZeusTransformUtils.preCheckCast(this.h.newInstance(""), DisplayList.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public boolean d() {
        return this.f5g.isValid();
    }

    @Override // com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public Canvas a(int i, int i2) {
        HardwareCanvas start = this.f5g.start();
        a(i, i2, start);
        start.onPreDraw((Rect) null);
        return start;
    }

    @Override // com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public void a(Canvas canvas) {
        a(canvas, this.f5g);
    }

    @Override // com.lynx.tasm.e.a.b
    public void a(Canvas canvas, Object obj) {
        ((HardwareCanvas) ZeusTransformUtils.preCheckCast(canvas, HardwareCanvas.class, "com.byted.broadcast.lite")).drawDisplayList((DisplayList) ZeusTransformUtils.preCheckCast(obj, DisplayList.class, "com.byted.broadcast.lite"), (Rect) null, 1);
    }

    @Override // com.lynx.tasm.e.a.b, com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        ((HardwareCanvas) ZeusTransformUtils.preCheckCast(canvas, HardwareCanvas.class, "com.byted.broadcast.lite")).onPostDraw();
        this.f5g.end();
        this.f5g.setCaching(true);
        this.f5g.setLeftTopRightBottom(this.a, this.b, this.c, this.f2d);
    }
}
