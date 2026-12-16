package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.beauty.b.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final f.a a;

    private g(f.a aVar) {
        this.a = aVar;
    }

    public static Runnable a(f.a aVar) {
        return new g(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.a aVar = this.a;
        GLES20.glUseProgram(aVar.getProgramId());
        GLES20.glUniform1f(aVar.a, aVar.c / aVar.mOutputSize.a);
        GLES20.glUniform1f(aVar.b, aVar.d / aVar.mOutputSize.b);
    }
}
