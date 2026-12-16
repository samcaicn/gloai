package org.webrtc;

import android.opengl.GLES20;

/* compiled from: GlTextureFrameBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    private int a;
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f1816d;

    public void a() {
        GLES20.glDeleteTextures(1, new int[]{this.b}, 0);
        this.b = 0;
        GLES20.glDeleteFramebuffers(1, new int[]{this.a}, 0);
        this.a = 0;
        this.c = 0;
        this.f1816d = 0;
    }
}
