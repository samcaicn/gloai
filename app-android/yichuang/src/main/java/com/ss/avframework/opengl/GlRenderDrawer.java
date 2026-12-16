package com.ss.avframework.opengl;

import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class GlRenderDrawer {
    private long a = nativeCreateRender();

    private native long nativeCreateRender();

    private native boolean nativeDrawOes(long j, int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5);

    private native boolean nativeDrawRectangle(long j, int i, int i2, int i3, int i4);

    private native boolean nativeDrawRgb(long j, int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5);

    private native boolean nativeDrawYuv(long j, int[] iArr, float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, int i5);

    private native void nativeRelease(long j);

    public boolean a(int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5) {
        return nativeDrawRgb(this.a, i, fArr, fArr2, i2, i3, i4, i5);
    }

    public boolean b(int i, float[] fArr, float[] fArr2, int i2, int i3, int i4, int i5) {
        return nativeDrawOes(this.a, i, fArr, fArr2, i2, i3, i4, i5);
    }

    public void a() {
        long j = this.a;
        if (j != 0) {
            nativeRelease(j);
        }
        this.a = 0L;
    }

    public void finalize() throws Throwable {
        a();
    }
}
