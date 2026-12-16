package com.tencent.liteav.videobase.c;

import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class b extends com.tencent.liteav.videobase.a.b {
    private int a = -1;
    private int b = -1;
    private int c = -1;

    public final void a(Buffer buffer, int i, int i2) {
        if (this.a != i || this.b != i2) {
            this.a = i;
            this.b = i2;
            OpenGlUtils.deleteTexture(this.c);
            this.c = -1;
        }
        this.c = OpenGlUtils.loadTexture(6408, buffer, i, i2, this.c);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onDraw(int i, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        super.onDraw(this.c, dVar, floatBuffer, floatBuffer2);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onUninit() {
        super.onUninit();
        OpenGlUtils.deleteTexture(this.c);
        this.c = -1;
    }
}
