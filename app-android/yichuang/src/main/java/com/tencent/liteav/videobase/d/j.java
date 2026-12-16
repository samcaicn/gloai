package com.tencent.liteav.videobase.d;

import android.opengl.GLES20;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class j extends com.tencent.liteav.videobase.a.b {
    public int a;
    public int b;

    public j(String str, String str2) {
        super(str, str2);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        this.a = GLES20.glGetUniformLocation(getProgramId(), "width");
        this.b = GLES20.glGetUniformLocation(getProgramId(), "height");
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        runOnDraw(k.a(this));
    }
}
