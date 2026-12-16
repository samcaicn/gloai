package com.ss.avframework.buffer;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SurfaceTextureHelper {
    private static final String TAG = "SurfaceTextureHelper";
    private final Handler handler;
    private boolean hasPendingTexture;
    private boolean isQuitting;
    private volatile boolean isTextureInUse;
    private a listener;
    private final int oesTextureId;
    private SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener;
    private a pendingListener;
    final Runnable setListenerRunnable;
    private final SurfaceTexture surfaceTexture;
    private YuvConverter yuvConverter;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, float[] fArr, long j);
    }

    static /* synthetic */ a access$002(SurfaceTextureHelper surfaceTextureHelper, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        surfaceTextureHelper.listener = aVar2;
        return aVar2;
    }

    static /* synthetic */ a access$102(SurfaceTextureHelper surfaceTextureHelper, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        surfaceTextureHelper.pendingListener = aVar2;
        return aVar2;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class b extends SurfaceTexture {
        private Boolean b;

        public b(int i) {
            super(i);
            this.b = false;
        }

        @Override // android.graphics.SurfaceTexture
        public void finalize() throws Throwable {
            if (this.b.booleanValue()) {
                return;
            }
            synchronized (this.b) {
                if (this.b.booleanValue()) {
                    return;
                }
                this.b = true;
                super.finalize();
            }
        }

        @Override // android.graphics.SurfaceTexture
        public void release() {
            if (this.b.booleanValue()) {
                AVLog.h(SurfaceTextureHelper.TAG, "BUG, texture already finalized." + this);
                return;
            }
            synchronized (this.b) {
                if (this.b.booleanValue()) {
                    AVLog.h(SurfaceTextureHelper.TAG, "BUG, texture already finalized." + this);
                    return;
                }
                super.release();
            }
        }
    }

    public int getTextureId() {
        return this.oesTextureId;
    }

    public static SurfaceTextureHelper create(String str) {
        com.ss.avframework.opengl.b bVar = new com.ss.avframework.opengl.b(str);
        bVar.start();
        final Handler handler = new Handler(bVar.getLooper());
        return (SurfaceTextureHelper) ZeusTransformUtils.preCheckCast(h.a(handler, new Callable<SurfaceTextureHelper>() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SurfaceTextureHelper call() {
                try {
                    return new SurfaceTextureHelper(handler);
                } catch (RuntimeException e2) {
                    Log.e(SurfaceTextureHelper.TAG, "call:  create failure", e2);
                    return null;
                }
            }
        }), SurfaceTextureHelper.class, "com.byted.broadcast.lite");
    }

    public SurfaceTextureHelper(Handler handler) {
        this(handler, false);
    }

    public SurfaceTextureHelper(Handler handler, boolean z) {
        this.hasPendingTexture = false;
        this.isTextureInUse = false;
        this.isQuitting = false;
        this.setListenerRunnable = new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.2
            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper surfaceTextureHelper = SurfaceTextureHelper.this;
                SurfaceTextureHelper.access$002(surfaceTextureHelper, surfaceTextureHelper.pendingListener);
                SurfaceTextureHelper.access$102(SurfaceTextureHelper.this, null);
                if (SurfaceTextureHelper.this.hasPendingTexture) {
                    SurfaceTextureHelper.this.updateTexImage();
                    SurfaceTextureHelper.this.hasPendingTexture = false;
                }
            }
        };
        this.onFrameAvailableListener = new SurfaceTexture.OnFrameAvailableListener() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.3
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                SurfaceTextureHelper.this.hasPendingTexture = true;
                SurfaceTextureHelper.this.tryDeliverTextureFrame(false);
            }
        };
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
        }
        this.handler = handler;
        AVLog.g(TAG, "Using finalizeCheck " + z);
        int a2 = GlUtil.a(36197);
        this.oesTextureId = a2;
        if (z) {
            this.surfaceTexture = new b(a2);
        } else {
            this.surfaceTexture = new SurfaceTexture(a2);
        }
        setOnFrameAvailableListener(this.surfaceTexture, this.onFrameAvailableListener, handler);
    }

    private static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener2 = (SurfaceTexture.OnFrameAvailableListener) ZeusTransformUtils.wrapperContextForParams(onFrameAvailableListener, SurfaceTexture.OnFrameAvailableListener.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 21) {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener2, handler);
        } else {
            surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener2);
        }
    }

    public void startListening(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (this.listener != null || this.pendingListener != null) {
            throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
        }
        this.pendingListener = aVar2;
        this.handler.post(this.setListenerRunnable);
    }

    public void stopListening() {
        this.handler.removeCallbacks(this.setListenerRunnable);
        h.a(this.handler, new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.4
            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper.access$002(SurfaceTextureHelper.this, null);
                SurfaceTextureHelper.access$102(SurfaceTextureHelper.this, null);
            }
        });
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public void returnTextureFrame() {
        returnTextureFrame(false);
    }

    public void returnTextureFrame(final boolean z) {
        this.handler.post(new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.5
            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper.this.isTextureInUse = false;
                if (SurfaceTextureHelper.this.isQuitting) {
                    SurfaceTextureHelper.this.release();
                } else {
                    SurfaceTextureHelper.this.tryDeliverTextureFrame(z);
                }
            }
        });
    }

    public boolean isTextureInUse() {
        return this.isTextureInUse;
    }

    public void dispose() {
        h.a(this.handler, new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.6
            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper.this.isQuitting = true;
                if (SurfaceTextureHelper.this.isTextureInUse) {
                    return;
                }
                SurfaceTextureHelper.this.release();
            }
        });
    }

    @Deprecated
    void textureToYUV(final ByteBuffer byteBuffer, final int i, final int i2, final int i3, final int i4, final float[] fArr) {
        if (i4 != this.oesTextureId) {
            throw new IllegalStateException("textureToByteBuffer called with unexpected textureId");
        }
        h.a(this.handler, new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.7
            @Override // java.lang.Runnable
            public void run() {
                if (SurfaceTextureHelper.this.yuvConverter == null) {
                    SurfaceTextureHelper.this.yuvConverter = new YuvConverter();
                }
                SurfaceTextureHelper.this.yuvConverter.a(byteBuffer, i, i2, i3, i4, fArr);
            }
        });
    }

    public VideoFrame.I420Buffer textureToYuv(VideoFrame.b bVar) {
        VideoFrame.I420Buffer[] i420BufferArr = new VideoFrame.I420Buffer[1];
        h.a(this.handler, new Runnable(this, i420BufferArr, (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(bVar, VideoFrame.b.class, "com.byted.broadcast.lite")) { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.8
            final /* synthetic */ VideoFrame.I420Buffer[] a;
            final /* synthetic */ VideoFrame.b b;
            final /* synthetic */ SurfaceTextureHelper c;

            {
                VideoFrame.b bVar2 = (VideoFrame.b) ZeusTransformUtils.wrapperContextForParams(r5, VideoFrame.b.class, "com.byted.broadcast.lite");
                this.c = this;
                this.b = bVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.yuvConverter == null) {
                    this.c.yuvConverter = new YuvConverter();
                }
                this.a[0] = this.c.yuvConverter.a(this.b);
            }
        });
        return i420BufferArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTexImage() {
        this.surfaceTexture.updateTexImage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryDeliverTextureFrame(boolean z) {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isQuitting || !this.hasPendingTexture || this.isTextureInUse || this.listener == null) {
            return;
        }
        this.isTextureInUse = !z;
        this.hasPendingTexture = false;
        updateTexImage();
        if (z) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() * 1000 * 1000;
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        this.listener.a(this.oesTextureId, fArr, currentTimeMillis);
    }

    public void insertTextureFrameIfNeed() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isQuitting || this.isTextureInUse || this.listener == null) {
            return;
        }
        this.isTextureInUse = true;
        this.hasPendingTexture = false;
        long currentTimeMillis = System.currentTimeMillis() * 1000 * 1000;
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        this.listener.a(this.oesTextureId, fArr, currentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isTextureInUse || !this.isQuitting) {
            throw new IllegalStateException("Unexpected release.");
        }
        YuvConverter yuvConverter = this.yuvConverter;
        if (yuvConverter != null) {
            yuvConverter.a();
        }
        GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
        this.surfaceTexture.release();
        handlerExit();
    }

    public void handlerExit() {
        this.handler.getLooper().quit();
    }

    public VideoFrame.b createTextureBuffer(int i, int i2, Matrix matrix) {
        return new c(i, i2, VideoFrame.b.a.OES, this.oesTextureId, matrix, this, new Runnable() { // from class: com.ss.avframework.buffer.SurfaceTextureHelper.9
            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper.this.returnTextureFrame();
            }
        });
    }
}
