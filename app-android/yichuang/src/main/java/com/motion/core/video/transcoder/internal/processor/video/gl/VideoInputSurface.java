package com.motion.core.video.transcoder.internal.processor.video.gl;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VideoInputSurface implements SurfaceTexture.OnFrameAvailableListener {
    private static final int FRAME_WAIT_TIMEOUT_MS = 10000;
    private static final String TAG = "VideoInputSurface";
    private static final int UNDEFINED_DIMENSION = -1;
    private HandlerThread mHandlerThread;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private int mTextureId;
    private Object mFrameSyncObject = new Object();
    private boolean mFrameAvailable = false;

    public VideoInputSurface(int width, int height) {
        this.mHandlerThread = null;
        this.mSurfaceTexture = null;
        this.mSurface = null;
        this.mTextureId = 0;
        this.mTextureId = GlUtils.createOESTexture();
        this.mSurfaceTexture = new SurfaceTexture(this.mTextureId);
        if (width != -1 && height != -1) {
            this.mSurfaceTexture.setDefaultBufferSize(width, height);
        }
        this.mSurface = new Surface(this.mSurfaceTexture);
        this.mHandlerThread = new HandlerThread("VideoInputSurface Thread");
        this.mHandlerThread.start();
        this.mSurfaceTexture.setOnFrameAvailableListener(this, new Handler(this.mHandlerThread.getLooper()));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.mFrameSyncObject) {
            if (this.mFrameAvailable) {
                throw new RuntimeException("frameAvailable already set, frame could be dropped");
            }
            this.mFrameAvailable = true;
            this.mFrameSyncObject.notifyAll();
        }
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    public int getTextureId() {
        return this.mTextureId;
    }

    public float[] getTransformMatrix() {
        float[] transformMatrix = new float[16];
        this.mSurfaceTexture.getTransformMatrix(transformMatrix);
        return transformMatrix;
    }

    public void getTransformMatrix(float[] result) {
        this.mSurfaceTexture.getTransformMatrix(result);
    }

    public void awaitNewImage() {
        synchronized (this.mFrameSyncObject) {
            do {
                if (!this.mFrameAvailable) {
                    try {
                        this.mFrameSyncObject.wait(10000L);
                    } catch (InterruptedException ie) {
                        throw new RuntimeException(ie);
                    }
                } else {
                    this.mFrameAvailable = false;
                }
            } while (this.mFrameAvailable);
            throw new RuntimeException("Surface frame wait timed out");
        }
        GlUtils.checkGlError("before updateTexImage");
        this.mSurfaceTexture.updateTexImage();
    }

    public void release() {
        this.mHandlerThread.quitSafely();
        if (this.mTextureId != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.mTextureId}, 0);
            this.mTextureId = 0;
        }
        if (this.mSurface != null) {
            this.mSurface.release();
            this.mSurface = null;
        }
        if (this.mSurfaceTexture != null) {
            this.mSurfaceTexture.release();
            this.mSurfaceTexture = null;
        }
    }
}
