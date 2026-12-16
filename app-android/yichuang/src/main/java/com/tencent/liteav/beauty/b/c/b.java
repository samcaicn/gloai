package com.tencent.liteav.beauty.b.c;

import android.opengl.GLES20;
import com.tencent.liteav.beauty.NativeLoad;
import com.tencent.liteav.videobase.frame.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class b extends com.tencent.liteav.videobase.a.b {
    private int a;
    private int b;
    private final float[] c;

    public b() {
        super(null, null);
        this.a = -1;
        this.b = -1;
        this.c = new float[4];
    }

    public final void a(float f) {
        float[] fArr = this.c;
        fArr[0] = f;
        a(fArr);
    }

    public final void b(float f) {
        float[] fArr = this.c;
        fArr[1] = f;
        a(fArr);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final int buildProgram() {
        return NativeLoad.nativeLoadGLProgram(14);
    }

    public final void c(float f) {
        float[] fArr = this.c;
        fArr[2] = f;
        a(fArr);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final boolean canBeSkipped() {
        return isLessOrEqualZero(this.c[0]) && isLessOrEqualZero(this.c[1]) && isLessOrEqualZero(this.c[2]);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onInit(e eVar) {
        super.onInit(eVar);
        this.a = GLES20.glGetUniformLocation(getProgramId(), "singleStepOffset");
        this.b = GLES20.glGetUniformLocation(getProgramId(), "beautyParams");
        a(5.0f);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        setFloatVec2OnDraw(this.a, new float[]{2.0f / i, 2.0f / i2});
    }

    private void a(float[] fArr) {
        setFloatVec4OnDraw(this.b, fArr);
    }
}
