package com.tencent.liteav.beauty.b.b;

import android.opengl.GLES20;
import com.tencent.liteav.beauty.NativeLoad;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class b extends com.tencent.liteav.videobase.c.d {
    public int a;
    public int b;
    public float c;
    public float d;
    private int e;
    private float f;

    public b() {
        super(null);
        this.e = -1;
        this.a = -1;
        this.b = -1;
        this.c = 0.0f;
        this.d = 0.0f;
        this.f = 0.0f;
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final int buildProgram() {
        return NativeLoad.nativeLoadGLProgram(12);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final boolean canBeSkipped() {
        return isLessOrEqualZero(this.c) && isLessOrEqualZero(this.d) && isLessOrEqualZero(this.f);
    }

    @Override // com.tencent.liteav.videobase.c.d, com.tencent.liteav.videobase.a.b
    public final void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        this.a = GLES20.glGetUniformLocation(getProgramId(), "whiteDegree");
        this.e = GLES20.glGetUniformLocation(getProgramId(), "contrast");
        this.b = GLES20.glGetUniformLocation(getProgramId(), "ruddyDegree");
    }
}
