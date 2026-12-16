package com.tencent.liteav.beauty.b;

import android.opengl.GLES20;
import com.tencent.liteav.beauty.NativeLoad;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class e extends com.tencent.liteav.videobase.a.b {
    private int i;
    private int j;
    private boolean k;
    private float h = 4.0f;
    private final FloatBuffer a = OpenGlUtils.createNormalCubeVerticesBuffer();
    private final FloatBuffer b = OpenGlUtils.createTextureCoordsBuffer(Rotation.NORMAL, false, false);
    private final com.tencent.liteav.beauty.b.c c = new com.tencent.liteav.beauty.b.c();
    private final c e = new c();
    private final a f = new a("precision highp float;\nuniform sampler2D inputImageTexture;\nuniform sampler2D inputImageTexture2;\nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvoid main()\n{\n    gl_FragColor = texture2D(inputImageTexture2, textureCoordinate2) - texture2D(inputImageTexture, textureCoordinate) * texture2D(inputImageTexture2, textureCoordinate2);\n}\n");
    private final b g = new b("precision highp float;\nuniform sampler2D inputImageTexture;\nuniform sampler2D inputImageTexture2;\nuniform sampler2D inputImageTexture3;\nvarying vec2 textureCoordinate;\nvarying vec2 textureCoordinate2;\nvarying vec2 textureCoordinate3;\nvoid main()\n{\n    gl_FragColor = texture2D(inputImageTexture, textureCoordinate) * texture2D(inputImageTexture3, textureCoordinate3) + texture2D(inputImageTexture2, textureCoordinate2);\n}\n");
    private final com.tencent.liteav.videobase.a.b d = new com.tencent.liteav.videobase.a.b();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a extends com.tencent.liteav.videobase.c.d {
        public a(String str) {
            super(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b extends com.tencent.liteav.videobase.c.c {
        public b(String str) {
            super(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class c extends com.tencent.liteav.videobase.c.d {
        private int a;
        private int b;

        public c() {
            super(null, null);
        }

        @Override // com.tencent.liteav.videobase.a.b
        public final int buildProgram() {
            return NativeLoad.nativeLoadGLProgram(2);
        }

        @Override // com.tencent.liteav.videobase.c.d, com.tencent.liteav.videobase.a.b
        public final void onInit(com.tencent.liteav.videobase.frame.e eVar) {
            super.onInit(eVar);
            this.a = GLES20.glGetUniformLocation(getProgramId(), "texelWidthOffset");
            this.b = GLES20.glGetUniformLocation(getProgramId(), "texelHeightOffset");
        }

        @Override // com.tencent.liteav.videobase.a.b
        public final void onOutputSizeChanged(int i, int i2) {
            super.onOutputSizeChanged(i, i2);
            setFloatOnDraw(this.a, 1.5f / this.mOutputSize.a);
            setFloatOnDraw(this.b, 1.5f / this.mOutputSize.b);
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onDraw(int i, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        int a2;
        if (isInitialized()) {
            runPendingOnDrawTasks();
            com.tencent.liteav.videobase.frame.d dVar2 = null;
            int i2 = this.i;
            com.tencent.liteav.base.util.n nVar = this.mOutputSize;
            if (i2 == nVar.a && this.j == nVar.b) {
                a2 = i;
            } else {
                dVar2 = this.mTexturePool.a(i2, this.j);
                GLES20.glViewport(0, 0, this.i, this.j);
                this.d.onDraw(i, dVar2, floatBuffer, floatBuffer2);
                a2 = dVar2.a();
            }
            com.tencent.liteav.videobase.frame.d a3 = this.mTexturePool.a(this.i, this.j);
            com.tencent.liteav.videobase.frame.d a4 = this.mTexturePool.a(this.i, this.j);
            this.c.onDraw(a2, a3, this.a, this.b);
            this.e.a("inputImageTexture2", a3.a());
            this.e.onDraw(a2, a4, this.a, this.b);
            if (dVar2 != null) {
                dVar2.release();
            }
            com.tencent.liteav.videobase.frame.d a5 = this.mTexturePool.a(this.i, this.j);
            this.f.a("inputImageTexture2", a3.a());
            this.f.onDraw(a4.a(), a5, this.a, this.b);
            a3.release();
            com.tencent.liteav.videobase.frame.d a6 = this.mTexturePool.a(this.i, this.j);
            this.c.onDraw(a4.a(), a6, this.a, this.b);
            a4.release();
            com.tencent.liteav.videobase.frame.d a7 = this.mTexturePool.a(this.i, this.j);
            this.c.onDraw(a5.a(), a7, this.a, this.b);
            a5.release();
            if (this.h != 1.0f) {
                com.tencent.liteav.videobase.frame.e eVar = this.mTexturePool;
                com.tencent.liteav.base.util.n nVar2 = this.mOutputSize;
                com.tencent.liteav.videobase.frame.d a8 = eVar.a(nVar2.a, nVar2.b);
                com.tencent.liteav.videobase.frame.e eVar2 = this.mTexturePool;
                com.tencent.liteav.base.util.n nVar3 = this.mOutputSize;
                com.tencent.liteav.videobase.frame.d a9 = eVar2.a(nVar3.a, nVar3.b);
                com.tencent.liteav.base.util.n nVar4 = this.mOutputSize;
                GLES20.glViewport(0, 0, nVar4.a, nVar4.b);
                this.d.onDraw(a6.a(), a8, this.a, this.b);
                this.d.onDraw(a7.a(), a9, this.a, this.b);
                this.g.a("inputImageTexture2", a9.a());
                this.g.a("inputImageTexture3", i);
                this.g.onDraw(a8.a(), dVar, this.a, this.b);
                a8.release();
                a9.release();
            } else {
                this.g.a("inputImageTexture2", a7.a());
                this.g.a("inputImageTexture3", i);
                this.g.onDraw(a6.a(), dVar, this.a, this.b);
            }
            a7.release();
            a6.release();
        }
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        super.onInit(eVar);
        this.c.initialize(eVar);
        this.e.initialize(eVar);
        this.f.initialize(eVar);
        this.g.initialize(eVar);
        this.d.initialize(eVar);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onOutputSizeChanged(int i, int i2) {
        super.onOutputSizeChanged(i, i2);
        if (!this.k) {
            if (i < i2) {
                if (i < 540) {
                    this.h = 1.0f;
                } else {
                    this.h = 4.0f;
                }
            } else if (i2 < 540) {
                this.h = 1.0f;
            } else {
                this.h = 4.0f;
            }
        }
        if (Float.compare(this.h, 1.0f) == 0) {
            this.i = i;
            this.j = i2;
        } else {
            float f = this.h;
            this.i = (int) (i / f);
            this.j = (int) (i2 / f);
        }
        this.d.onOutputSizeChanged(this.i, this.j);
        this.e.onOutputSizeChanged(this.i, this.j);
        this.f.onOutputSizeChanged(this.i, this.j);
        this.g.onOutputSizeChanged(i, i2);
        this.c.onOutputSizeChanged(this.i, this.j);
    }

    @Override // com.tencent.liteav.videobase.a.b
    public final void onUninit() {
        super.onUninit();
        this.c.uninitialize();
        this.e.uninitialize();
        this.f.uninitialize();
        this.g.uninitialize();
        this.d.uninitialize();
    }
}
