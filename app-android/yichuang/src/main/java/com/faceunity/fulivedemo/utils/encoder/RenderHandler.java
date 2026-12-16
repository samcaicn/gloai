package com.faceunity.fulivedemo.utils.encoder;

import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.text.TextUtils;
import android.view.Surface;
import com.faceunity.gles.ProgramTexture2d;
import com.faceunity.gles.core.EglCore;
import com.faceunity.gles.core.Program;
import com.faceunity.gles.core.WindowSurface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class RenderHandler implements Runnable {
    private static final boolean DEBUG = false;
    private static final String TAG = RenderHandler.class.getSimpleName();
    private EglCore mEglCore;
    private Program mFullScreen;
    private WindowSurface mInputWindowSurface;
    private volatile int mRequestDraw;
    private volatile boolean mRequestRelease;
    private volatile boolean mRequestSetEglContext;
    private EGLContext mShard_context;
    private Surface mSurface;
    private int mTexId;
    private final Object mLock = new Object();
    private float[] mtx = new float[16];
    private float[] mvp = new float[16];

    public static final RenderHandler createHandler(String str) {
        RenderHandler renderHandler = new RenderHandler();
        synchronized (renderHandler.mLock) {
            if (TextUtils.isEmpty(str)) {
                str = TAG;
            }
            new Thread(renderHandler, str).start();
            try {
                renderHandler.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
        return renderHandler;
    }

    private final void internalPrepare() {
        internalRelease();
        this.mEglCore = new EglCore(this.mShard_context, 1);
        WindowSurface windowSurface = new WindowSurface(this.mEglCore, this.mSurface, true);
        this.mInputWindowSurface = windowSurface;
        windowSurface.makeCurrent();
        this.mFullScreen = new ProgramTexture2d();
        this.mSurface = null;
        this.mLock.notifyAll();
    }

    private final void internalRelease() {
        WindowSurface windowSurface = this.mInputWindowSurface;
        if (windowSurface != null) {
            windowSurface.release();
            this.mInputWindowSurface = null;
        }
        Program program = this.mFullScreen;
        if (program != null) {
            program.release();
            this.mFullScreen = null;
        }
        EglCore eglCore = this.mEglCore;
        if (eglCore != null) {
            eglCore.release();
            this.mEglCore = null;
        }
    }

    public final void draw(int i) {
        draw(i, this.mtx, this.mvp);
    }

    public boolean isValid() {
        boolean z;
        synchronized (this.mLock) {
            Surface surface = this.mSurface;
            z = surface == null || surface.isValid();
        }
        return z;
    }

    public final void release() {
        synchronized (this.mLock) {
            if (this.mRequestRelease) {
                return;
            }
            this.mRequestRelease = true;
            this.mLock.notifyAll();
            try {
                this.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0032, code lost:
    
        if (r0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        r0 = r5.mLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r5.mLock.wait();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0066, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0036, code lost:
    
        if (r5.mEglCore == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x003a, code lost:
    
        if (r5.mTexId < 0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x003c, code lost:
    
        r5.mInputWindowSurface.makeCurrent();
        android.opengl.GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        android.opengl.GLES20.glClear(16384);
        r5.mFullScreen.drawFrame(r5.mTexId, r5.mtx, r5.mvp);
        r5.mInputWindowSurface.swapBuffers();
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.mLock
            monitor-enter(r0)
            r1 = 0
            r5.mRequestRelease = r1     // Catch: java.lang.Throwable -> L80
            r5.mRequestSetEglContext = r1     // Catch: java.lang.Throwable -> L80
            r5.mRequestDraw = r1     // Catch: java.lang.Throwable -> L80
            java.lang.Object r2 = r5.mLock     // Catch: java.lang.Throwable -> L80
            r2.notifyAll()     // Catch: java.lang.Throwable -> L80
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L80
        L10:
            java.lang.Object r2 = r5.mLock
            monitor-enter(r2)
            boolean r0 = r5.mRequestRelease     // Catch: java.lang.Throwable -> L7d
            r3 = 1
            if (r0 == 0) goto L1a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            goto L69
        L1a:
            boolean r0 = r5.mRequestSetEglContext     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L23
            r5.mRequestSetEglContext = r1     // Catch: java.lang.Throwable -> L7d
            r5.internalPrepare()     // Catch: java.lang.Throwable -> L7d
        L23:
            int r0 = r5.mRequestDraw     // Catch: java.lang.Throwable -> L7d
            if (r0 <= 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L31
            int r4 = r5.mRequestDraw     // Catch: java.lang.Throwable -> L7d
            int r4 = r4 - r3
            r5.mRequestDraw = r4     // Catch: java.lang.Throwable -> L7d
        L31:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L5c
            com.faceunity.gles.core.EglCore r0 = r5.mEglCore
            if (r0 == 0) goto L10
            int r0 = r5.mTexId
            if (r0 < 0) goto L10
            com.faceunity.gles.core.WindowSurface r0 = r5.mInputWindowSurface
            r0.makeCurrent()
            r0 = 1065353216(0x3f800000, float:1.0)
            android.opengl.GLES20.glClearColor(r0, r0, r0, r0)
            r0 = 16384(0x4000, float:2.2959E-41)
            android.opengl.GLES20.glClear(r0)
            com.faceunity.gles.core.Program r0 = r5.mFullScreen
            int r2 = r5.mTexId
            float[] r3 = r5.mtx
            float[] r4 = r5.mvp
            r0.drawFrame(r2, r3, r4)
            com.faceunity.gles.core.WindowSurface r0 = r5.mInputWindowSurface
            r0.swapBuffers()
            goto L10
        L5c:
            java.lang.Object r0 = r5.mLock
            monitor-enter(r0)
            java.lang.Object r2 = r5.mLock     // Catch: java.lang.Throwable -> L66 java.lang.InterruptedException -> L68
            r2.wait()     // Catch: java.lang.Throwable -> L66 java.lang.InterruptedException -> L68
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            goto L10
        L66:
            r1 = move-exception
            goto L7b
        L68:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
        L69:
            java.lang.Object r1 = r5.mLock
            monitor-enter(r1)
            r5.mRequestRelease = r3     // Catch: java.lang.Throwable -> L78
            r5.internalRelease()     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r5.mLock     // Catch: java.lang.Throwable -> L78
            r0.notifyAll()     // Catch: java.lang.Throwable -> L78
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L78
            return
        L78:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L78
            throw r0
        L7b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            throw r1
        L7d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7d
            throw r0
        L80:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L80
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.faceunity.fulivedemo.utils.encoder.RenderHandler.run():void");
    }

    public final void setEglContext(EGLContext eGLContext, Surface surface, int i) {
        synchronized (this.mLock) {
            if (this.mRequestRelease) {
                return;
            }
            this.mShard_context = eGLContext;
            this.mTexId = i;
            this.mSurface = surface;
            this.mRequestSetEglContext = true;
            Matrix.setIdentityM(this.mtx, 0);
            Matrix.setIdentityM(this.mvp, 0);
            this.mLock.notifyAll();
            try {
                this.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public final void draw(int i, float[] fArr) {
        draw(i, fArr, this.mvp);
    }

    public final void draw(int i, float[] fArr, float[] fArr2) {
        synchronized (this.mLock) {
            if (this.mRequestRelease) {
                return;
            }
            this.mTexId = i;
            if (fArr != null && fArr.length == 16) {
                System.arraycopy(fArr, 0, this.mtx, 0, 16);
            } else {
                Matrix.setIdentityM(this.mtx, 0);
            }
            if (fArr2 != null && fArr2.length == 16) {
                System.arraycopy(fArr2, 0, this.mvp, 0, 16);
            } else {
                Matrix.setIdentityM(this.mvp, 0);
            }
            this.mRequestDraw++;
            this.mLock.notifyAll();
        }
    }
}
