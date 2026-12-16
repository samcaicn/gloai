package com.ss.avframework.livestreamv2;

import android.opengl.GLES20;
import android.opengl.Matrix;

/* compiled from: VideoFrameRender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class o {
    private int[] a;
    private final float[] b;

    public o() {
        float[] fArr = new float[16];
        this.b = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        int[] iArr = this.a;
        if (iArr != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            this.a = null;
        }
    }
}
