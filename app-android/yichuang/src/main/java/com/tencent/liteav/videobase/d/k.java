package com.tencent.liteav.videobase.d;

import android.opengl.GLES20;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class k implements Runnable {
    private final j a;

    private k(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new k(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        GLES20.glUseProgram(jVar.getProgramId());
        GLES20.glUniform1f(jVar.a, jVar.mOutputSize.a);
        GLES20.glUniform1f(jVar.b, jVar.mOutputSize.b);
    }
}
