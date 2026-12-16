package com.lynx.tasm.e.a;

import android.graphics.Canvas;
import android.view.HardwareCanvas;
import android.view.RenderNode;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: RenderNodeV21Impl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class e extends a {
    private static Method b;
    private RenderNode a;

    @Override // com.lynx.tasm.e.a.a
    void c() {
        this.a = RenderNode.create("", (View) null);
    }

    @Override // com.lynx.tasm.e.a.a
    public void a(Canvas canvas) {
        ((HardwareCanvas) ZeusTransformUtils.preCheckCast(canvas, HardwareCanvas.class, "com.byted.broadcast.lite")).drawRenderNode(this.a);
    }

    @Override // com.lynx.tasm.e.a.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public HardwareCanvas a(int i, int i2) {
        try {
            if (b == null) {
                Method declaredMethod = RenderNode.class.getDeclaredMethod("start", Integer.TYPE, Integer.TYPE);
                b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return (HardwareCanvas) ZeusTransformUtils.preCheckCast(b.invoke(this.a, Integer.valueOf(i), Integer.valueOf(i2)), HardwareCanvas.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.lynx.tasm.e.a.a
    public void b(Canvas canvas) {
        this.a.end((HardwareCanvas) ZeusTransformUtils.preCheckCast(canvas, HardwareCanvas.class, "com.byted.broadcast.lite"));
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
