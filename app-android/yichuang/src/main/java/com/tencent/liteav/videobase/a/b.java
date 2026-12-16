package com.tencent.liteav.videobase.a;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.n;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class b {
    public static final String NO_FILTER_FRAGMENT_SHADER = "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}";
    public static final String NO_FILTER_VERTEX_SHADER = "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying highp vec2 textureCoordinate;\nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}";
    private static final String TAG = "TXCGPUImageFilter";
    public int mGLAttribPosition;
    public int mGLAttribTextureCoord;
    private final com.tencent.liteav.videobase.frame.c mGLFrameBuffer;
    public int mGLUniformTexture;
    private boolean mIsInitialized;
    public final n mOutputSize;
    private final com.tencent.liteav.videobase.utils.j mProgram;
    private int mProgramId;
    private final com.tencent.liteav.videobase.utils.e mRunOnDrawQueue;
    private float[] mTextureMatrix;
    public com.tencent.liteav.videobase.frame.e mTexturePool;
    private int mUniformTextureTransform;
    private static final float[] IDENTITY_MATRIX = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    private static final AtomicInteger sFilterCount = new AtomicInteger();

    public b() {
        this(NO_FILTER_VERTEX_SHADER, NO_FILTER_FRAGMENT_SHADER);
    }

    public static /* synthetic */ void lambda$runOnDrawAndWaitDone$4(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    public static /* synthetic */ void lambda$setFloatOnDraw$0(b bVar, int i, float f) {
        GLES20.glUseProgram(bVar.getProgramId());
        GLES20.glUniform1f(i, f);
    }

    public static /* synthetic */ void lambda$setFloatVec2OnDraw$2(b bVar, int i, float[] fArr) {
        GLES20.glUseProgram(bVar.getProgramId());
        GLES20.glUniform2fv(i, 1, FloatBuffer.wrap(fArr));
    }

    public static /* synthetic */ void lambda$setFloatVec3OnDraw$1(b bVar, int i, float[] fArr) {
        GLES20.glUseProgram(bVar.getProgramId());
        GLES20.glUniform3fv(i, 1, FloatBuffer.wrap(fArr));
    }

    public static /* synthetic */ void lambda$setFloatVec4OnDraw$3(b bVar, int i, float[] fArr) {
        GLES20.glUseProgram(bVar.getProgramId());
        GLES20.glUniform4fv(i, 1, FloatBuffer.wrap(fArr));
    }

    public void afterDrawArrays() {
    }

    public void beforeDrawArrays(int i) {
    }

    public int buildProgram() {
        com.tencent.liteav.videobase.utils.j jVar = this.mProgram;
        int a = com.tencent.liteav.videobase.utils.j.a(jVar.a, 35633);
        if (a == 0) {
            LiteavLog.e("Program", "load vertex shader failed.");
            return -1;
        }
        int a2 = com.tencent.liteav.videobase.utils.j.a(jVar.b, 35632);
        if (a2 == 0) {
            LiteavLog.e("Program", "load fragment shader failed.");
            GLES20.glDeleteShader(a);
            return -1;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, a);
        GLES20.glAttachShader(glCreateProgram, a2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 0) {
            LiteavLog.e("Program", "link program failed. status: " + iArr[0]);
            GLES20.glDeleteShader(a);
            GLES20.glDeleteShader(a2);
            GLES20.glDeleteProgram(glCreateProgram);
            return -1;
        }
        GLES20.glDeleteShader(a);
        GLES20.glDeleteShader(a2);
        return glCreateProgram;
    }

    public boolean canBeSkipped() {
        return false;
    }

    public n getOutputSize() {
        return this.mOutputSize;
    }

    public final int getProgramId() {
        return this.mProgramId;
    }

    public int getTarget() {
        return 3553;
    }

    public final void initialize(com.tencent.liteav.videobase.frame.e eVar) {
        if (this.mIsInitialized) {
            return;
        }
        this.mGLFrameBuffer.a();
        this.mProgramId = buildProgram();
        this.mGLAttribPosition = GLES20.glGetAttribLocation(getProgramId(), "position");
        this.mGLUniformTexture = GLES20.glGetUniformLocation(getProgramId(), "inputImageTexture");
        this.mGLAttribTextureCoord = GLES20.glGetAttribLocation(getProgramId(), "inputTextureCoordinate");
        this.mUniformTextureTransform = GLES20.glGetUniformLocation(getProgramId(), "textureTransform");
        onInit(eVar);
        this.mIsInitialized = true;
        LiteavLog.d(TAG, "%s initialized, count: %d", this, Integer.valueOf(sFilterCount.incrementAndGet()));
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public boolean isLessOrEqualZero(float f) {
        return ((double) f) < 1.0E-5d;
    }

    public void onDraw(int i, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        if (this.mIsInitialized) {
            GLES20.glUseProgram(getProgramId());
            runPendingOnDrawTasks();
            floatBuffer.position(0);
            GLES20.glVertexAttribPointer(this.mGLAttribPosition, 2, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(this.mGLAttribPosition);
            floatBuffer2.position(0);
            GLES20.glVertexAttribPointer(this.mGLAttribTextureCoord, 2, 5126, false, 0, (Buffer) floatBuffer2);
            GLES20.glEnableVertexAttribArray(this.mGLAttribTextureCoord);
            if (i != -1) {
                GLES20.glActiveTexture(33984);
                OpenGlUtils.bindTexture(getTarget(), i);
                GLES20.glUniform1i(this.mGLUniformTexture, 0);
            }
            if (dVar != null) {
                this.mGLFrameBuffer.a(dVar.a());
                this.mGLFrameBuffer.b();
            } else {
                OpenGlUtils.bindFramebuffer(36160, 0);
            }
            float[] fArr = this.mTextureMatrix;
            if (fArr == null) {
                fArr = IDENTITY_MATRIX;
            }
            GLES20.glUniformMatrix4fv(this.mUniformTextureTransform, 1, false, fArr, 0);
            beforeDrawArrays(i);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.mGLAttribPosition);
            GLES20.glDisableVertexAttribArray(this.mGLAttribTextureCoord);
            afterDrawArrays();
            GLES20.glActiveTexture(33984);
            OpenGlUtils.bindTexture(getTarget(), 0);
            if (dVar != null) {
                OpenGlUtils.bindFramebuffer(36160, 0);
                this.mGLFrameBuffer.c();
            }
        }
    }

    public void onFilterBeenSkipped() {
        if (this.mIsInitialized) {
            GLES20.glUseProgram(getProgramId());
            runPendingOnDrawTasks();
        }
    }

    public void onInit(com.tencent.liteav.videobase.frame.e eVar) {
        this.mTexturePool = eVar;
    }

    public void onOutputSizeChanged(int i, int i2) {
        n nVar = this.mOutputSize;
        nVar.a = i;
        nVar.b = i2;
    }

    public void onUninit() {
    }

    public final void runOnDraw(Runnable runnable) {
        this.mRunOnDrawQueue.a(runnable);
    }

    public void runOnDrawAndWaitDone(Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mRunOnDrawQueue.a(g.a(runnable, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public void runPendingOnDrawTasks() {
        this.mRunOnDrawQueue.a();
    }

    public void setFloatOnDraw(int i, float f) {
        runOnDraw(c.a(this, i, f));
    }

    public void setFloatVec2OnDraw(int i, float[] fArr) {
        runOnDraw(e.a(this, i, fArr));
    }

    public void setFloatVec3OnDraw(int i, float[] fArr) {
        runOnDraw(d.a(this, i, fArr));
    }

    public void setFloatVec4OnDraw(int i, float[] fArr) {
        runOnDraw(f.a(this, i, fArr));
    }

    public void setTexutreTransform(float[] fArr) {
        this.mTextureMatrix = fArr;
    }

    public final void uninitialize() {
        if (this.mIsInitialized) {
            runPendingOnDrawTasks();
            onUninit();
            this.mIsInitialized = false;
            this.mGLFrameBuffer.d();
            int i = this.mProgramId;
            if (i != -1) {
                GLES20.glDeleteProgram(i);
                this.mProgramId = -1;
            }
            LiteavLog.d(TAG, "%s uninitialized, count: %d", this, Integer.valueOf(sFilterCount.decrementAndGet()));
        }
    }

    public b(String str, String str2) {
        this.mOutputSize = new n(-1, -1);
        this.mProgramId = -1;
        this.mGLFrameBuffer = new com.tencent.liteav.videobase.frame.c();
        this.mRunOnDrawQueue = new com.tencent.liteav.videobase.utils.e();
        this.mProgram = new com.tencent.liteav.videobase.utils.j(str, str2);
    }
}
