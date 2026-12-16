package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.DisplayTarget;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.renderer.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class h extends VideoRenderInterface implements a.InterfaceC0022a {

    @NonNull
    private final CustomHandler b;

    @NonNull
    private final IVideoReporter c;

    @Nullable
    private DisplayTarget f;
    private Object k;
    private com.tencent.liteav.videobase.frame.j n;
    private com.tencent.liteav.videobase.frame.e p;
    private TakeSnapshotListener w;
    private VideoRenderListener x;
    private Bitmap z;

    @NonNull
    private final Handler a = new Handler(Looper.getMainLooper());

    @NonNull
    private final com.tencent.liteav.base.util.j e = new com.tencent.liteav.base.util.j(5);
    private Surface g = null;

    @NonNull
    private final com.tencent.liteav.base.util.n h = new com.tencent.liteav.base.util.n();
    private boolean i = false;
    private boolean j = false;
    private com.tencent.liteav.videobase.b.e l = null;
    private final com.tencent.liteav.videobase.frame.c m = new com.tencent.liteav.videobase.frame.c();
    private final com.tencent.liteav.videobase.utils.k o = new com.tencent.liteav.videobase.utils.k(1);
    private GLConstants.GLScaleType q = GLConstants.GLScaleType.FIT_CENTER;
    private Rotation r = Rotation.NORMAL;
    private boolean s = false;
    private boolean t = false;
    private volatile boolean u = false;
    private boolean v = false;
    private boolean y = false;

    @NonNull
    private final a d = new a(this);

    public h(@NonNull Looper looper, @NonNull IVideoReporter iVideoReporter) {
        this.b = new CustomHandler(looper);
        this.c = iVideoReporter;
    }

    public static /* synthetic */ void a(h hVar, VideoRenderListener videoRenderListener) {
        LiteavLog.i("VideoRenderer", "Start");
        if (hVar.u) {
            LiteavLog.w("VideoRenderer", "renderer is started!");
            return;
        }
        hVar.u = true;
        hVar.x = videoRenderListener;
        DisplayTarget displayTarget = hVar.f;
        if (displayTarget != null) {
            hVar.setDisplayView(displayTarget, true);
        }
    }

    public static /* synthetic */ void b(h hVar, boolean z) {
        if (hVar.s != z) {
            LiteavLog.i("VideoRenderer", "setHorizontalMirror ".concat(String.valueOf(z)));
        }
        hVar.s = z;
    }

    public static /* synthetic */ void c(h hVar, boolean z) {
        Surface surface;
        LiteavLog.i("VideoRenderer", "Stop");
        if (!hVar.u) {
            LiteavLog.w("VideoRenderer", "renderer is not started!");
            return;
        }
        hVar.u = false;
        hVar.w = null;
        hVar.d.a((DisplayTarget) null);
        DisplayTarget displayTarget = hVar.f;
        if (displayTarget != null && z) {
            displayTarget.hideAll();
        }
        hVar.o.b();
        hVar.b();
        if (hVar.i && (surface = hVar.g) != null) {
            surface.release();
            hVar.i = false;
        }
        hVar.g = null;
        com.tencent.liteav.base.util.n nVar = hVar.h;
        nVar.b = 0;
        nVar.a = 0;
        hVar.v = false;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void enableTapToFocusGesture(boolean z) {
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void enableZoomGesture(boolean z) {
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void renderFrame(PixelFrame pixelFrame) {
        if (this.u) {
            if (pixelFrame == null) {
                LiteavLog.w("VideoRenderer", "renderFrame pixelFrame is null!");
                return;
            }
            if (!this.v) {
                this.v = true;
                LiteavLog.d("VideoRenderer", "VideoRender receive first frame!");
            }
            pixelFrame.getGLContext();
            this.o.a(pixelFrame);
            a(v.a(this));
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void setDisplayView(DisplayTarget displayTarget, boolean z) {
        a(p.a(this, displayTarget, z));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void setHorizontalMirror(boolean z) {
        a(t.a(this, z));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void setRenderRotation(Rotation rotation) {
        a(s.a(this, rotation));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void setScaleType(GLConstants.GLScaleType gLScaleType) {
        a(r.a(this, gLScaleType));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void setVerticalMirror(boolean z) {
        a(u.a(this, z));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void start(VideoRenderListener videoRenderListener) {
        a(i.a(this, videoRenderListener));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void stop(boolean z) {
        a(o.a(this, z));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface
    public final void takeSnapshot(TakeSnapshotListener takeSnapshotListener) {
        a(q.a(this, takeSnapshotListener));
    }

    private void b() {
        if (this.l == null) {
            return;
        }
        Object[] objArr = new Object[3];
        Surface surface = this.g;
        objArr[0] = Integer.valueOf(surface != null ? surface.hashCode() : 0);
        objArr[1] = Integer.valueOf(this.h.a);
        objArr[2] = Integer.valueOf(this.h.b);
        LiteavLog.i("VideoRenderer", "uninitializeEGL %d %d*%d", objArr);
        try {
            this.l.a();
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e("VideoRenderer", "uninitializeEGL EGLCore makeCurrent failed.".concat(String.valueOf(e)));
        }
        com.tencent.liteav.videobase.frame.j jVar = this.n;
        if (jVar != null) {
            jVar.a();
            this.n = null;
        }
        this.m.d();
        com.tencent.liteav.videobase.frame.e eVar = this.p;
        if (eVar != null) {
            eVar.a();
            this.p.b();
            this.p = null;
        }
        com.tencent.liteav.videobase.b.e.a(this.l);
        this.l = null;
    }

    public static /* synthetic */ void a(h hVar, DisplayTarget displayTarget, boolean z) {
        DisplayTarget displayTarget2;
        LiteavLog.i("VideoRenderer", "setDisplayView=" + displayTarget + ",clearLastImage=" + z);
        boolean equals = CommonUtil.equals(hVar.f, displayTarget);
        if (!equals) {
            hVar.y = true;
        }
        if (z && !equals && (displayTarget2 = hVar.f) != null) {
            displayTarget2.hideAll();
        }
        hVar.f = displayTarget;
        if (displayTarget != null) {
            displayTarget.showAll();
        }
        hVar.d.a(displayTarget);
    }

    public static /* synthetic */ void a(h hVar, TakeSnapshotListener takeSnapshotListener) {
        LiteavLog.i("VideoRenderer", "takeSnapshot ");
        hVar.w = takeSnapshotListener;
    }

    private void c() {
        try {
            this.l.b();
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e("VideoRenderer", "EGLCore swapBuffers failed.".concat(String.valueOf(e)));
            this.c.notifyWarning(i.c.WARNING_VIDEO_RENDER_SWAP_BUFFER, "VideoRender: swapBuffer error:".concat(String.valueOf(e)), new Object[0]);
        }
    }

    public static /* synthetic */ void a(h hVar, GLConstants.GLScaleType gLScaleType) {
        LiteavLog.i("VideoRenderer", "setScaleType ".concat(String.valueOf(gLScaleType)));
        hVar.q = gLScaleType;
    }

    public static /* synthetic */ void a(h hVar, Rotation rotation) {
        LiteavLog.i("VideoRenderer", "setRenderRotation ".concat(String.valueOf(rotation)));
        hVar.r = rotation;
    }

    private boolean b(@NonNull PixelFrame pixelFrame) {
        Object gLContext = pixelFrame.getGLContext();
        if (this.l == null || !(gLContext == null || CommonUtil.equals(this.k, gLContext))) {
            b();
            Object gLContext2 = pixelFrame.getGLContext();
            if (this.g != null) {
                try {
                    LiteavLog.i("VideoRenderer", "initializeEGL surface = " + this.g + " ,mSurfaceSize = " + this.h);
                    com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
                    this.l = eVar;
                    Surface surface = this.g;
                    com.tencent.liteav.base.util.n nVar = this.h;
                    eVar.a(gLContext2, surface, nVar.a, nVar.b);
                    this.k = gLContext2;
                    this.l.a();
                    if (this.n == null) {
                        com.tencent.liteav.base.util.n nVar2 = this.h;
                        this.n = new com.tencent.liteav.videobase.frame.j(nVar2.a, nVar2.b);
                    }
                    if (this.p == null) {
                        this.p = new com.tencent.liteav.videobase.frame.e();
                    }
                    this.m.a();
                } catch (com.tencent.liteav.videobase.b.g e) {
                    LiteavLog.e("VideoRenderer", "initializeEGL failed.", e);
                    this.l = null;
                    this.c.notifyWarning(i.c.WARNING_VIDEO_RENDER_EGL_CORE_CREATE_FAILED, "VideoRender: create EGLCore fail:".concat(String.valueOf(e)), new Object[0]);
                }
            }
        }
        com.tencent.liteav.videobase.b.e eVar2 = this.l;
        if (eVar2 == null) {
            return false;
        }
        try {
            eVar2.a();
            return true;
        } catch (com.tencent.liteav.videobase.b.g e2) {
            LiteavLog.e("VideoRenderer", "EGLCore makeCurrent failed.".concat(String.valueOf(e2)));
            return false;
        }
    }

    public static /* synthetic */ void c(h hVar) {
        PixelFrame a = hVar.o.a();
        if (a == null) {
            LiteavLog.d("VideoRenderer", "renderFrameInternal pixelFrame is null!");
            return;
        }
        if (!hVar.b(a)) {
            hVar.a(a);
            a.release();
            return;
        }
        com.tencent.liteav.base.util.n nVar = hVar.h;
        OpenGlUtils.glViewport(0, 0, nVar.a, nVar.b);
        hVar.a(a, hVar.s, hVar.t, hVar.r, hVar.q, true);
        if (hVar.w != null) {
            OpenGlUtils.bindFramebuffer(36160, 0);
            com.tencent.liteav.base.util.n nVar2 = hVar.h;
            int i = nVar2.a;
            int i2 = nVar2.b;
            TakeSnapshotListener takeSnapshotListener = hVar.w;
            if (takeSnapshotListener != null) {
                hVar.w = null;
                int i3 = i * i2 * 4;
                try {
                    ByteBuffer order = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    order.position(0);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, order);
                    hVar.a.post(j.a(hVar, hVar.d, order, i, i2, takeSnapshotListener));
                } catch (Throwable unused) {
                    LiteavLog.e("VideoRenderer", "can't alloc buffer, size: " + i3);
                    takeSnapshotListener.onComplete(null);
                }
            }
        }
        hVar.c();
        hVar.a(a);
        if (hVar.y) {
            hVar.c.notifyEvent(i.b.EVT_VIDEO_RENDER_FIRST_FRAME_ON_VIEW, null, new Object[0]);
            hVar.y = false;
        }
        a.release();
    }

    public static /* synthetic */ void a(h hVar, boolean z) {
        if (hVar.t != z) {
            LiteavLog.i("VideoRenderer", "setVerticalMirror ".concat(String.valueOf(z)));
        }
        hVar.t = z;
    }

    private void a(Runnable runnable) {
        if (Looper.myLooper() == this.b.getLooper()) {
            runnable.run();
        } else {
            this.b.post(runnable);
        }
    }

    private void a(PixelFrame pixelFrame) {
        VideoRenderListener videoRenderListener = this.x;
        if (videoRenderListener != null) {
            videoRenderListener.onRenderFrame(pixelFrame);
        }
    }

    private void a(PixelFrame pixelFrame, boolean z, boolean z2, Rotation rotation, GLConstants.GLScaleType gLScaleType, boolean z3) {
        PixelFrame pixelFrame2 = new PixelFrame(pixelFrame);
        pixelFrame2.setRotation(Rotation.a((pixelFrame.getRotation().mValue + rotation.mValue) % 360));
        if (z) {
            pixelFrame2.setMirrorHorizontal(!pixelFrame2.isMirrorHorizontal());
        }
        if (z2) {
            pixelFrame2.setMirrorVertical(!pixelFrame2.isMirrorVertical());
        }
        if (rotation == Rotation.ROTATION_90 || rotation == Rotation.ROTATION_270) {
            int width = pixelFrame2.getWidth();
            pixelFrame2.setWidth(pixelFrame2.getHeight());
            pixelFrame2.setHeight(width);
        }
        pixelFrame2.setMirrorVertical(!pixelFrame2.isMirrorVertical());
        if (pixelFrame2.getRotation() != Rotation.NORMAL) {
            Rotation rotation2 = pixelFrame2.getRotation();
            Rotation rotation3 = Rotation.ROTATION_180;
            if (rotation2 != rotation3) {
                pixelFrame2.setRotation(Rotation.a((pixelFrame2.getRotation().mValue + rotation3.mValue) % 360));
            }
        }
        if (this.j) {
            this.n.a(pixelFrame2, GLConstants.GLScaleType.FILL, (com.tencent.liteav.videobase.frame.d) null);
        } else {
            this.n.a(pixelFrame2, gLScaleType, (com.tencent.liteav.videobase.frame.d) null);
        }
        if (z3) {
            this.d.a(this.q, pixelFrame2.getWidth(), pixelFrame2.getHeight());
        }
    }

    public static /* synthetic */ void b(h hVar) {
        Bitmap b = hVar.b((Bitmap) null);
        if (b == null) {
            return;
        }
        PixelFrame createFromBitmap = PixelFrame.createFromBitmap(b);
        if (!hVar.b(createFromBitmap)) {
            createFromBitmap.release();
            return;
        }
        com.tencent.liteav.base.util.n nVar = hVar.h;
        OpenGlUtils.glViewport(0, 0, nVar.a, nVar.b);
        hVar.a(createFromBitmap, false, false, Rotation.NORMAL, hVar.q, false);
        hVar.c();
    }

    private Bitmap b(Bitmap bitmap) {
        Bitmap bitmap2;
        synchronized (this) {
            bitmap2 = this.z;
            this.z = bitmap;
        }
        return bitmap2;
    }

    public static /* synthetic */ void a(@NonNull h hVar, a aVar, ByteBuffer byteBuffer, int i, int i2, TakeSnapshotListener takeSnapshotListener) {
        TextureView d = aVar.d();
        hVar.e.a(n.a(hVar, byteBuffer, i, i2, d == null ? null : d.getTransform(new Matrix()), takeSnapshotListener));
    }

    private void a(Surface surface, int i, int i2, boolean z) {
        Surface surface2;
        b();
        if (z && (surface2 = this.g) != null) {
            surface2.release();
        }
        this.g = surface;
        com.tencent.liteav.base.util.n nVar = this.h;
        nVar.b = i2;
        nVar.a = i;
        if (surface != null) {
            this.c.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_RESOLUTION, Integer.valueOf((i << 16) | i2));
        }
        VideoRenderListener videoRenderListener = this.x;
        if (videoRenderListener != null) {
            videoRenderListener.onRenderTargetSizeChanged(i, i2);
        }
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.a.InterfaceC0022a
    public final void a(Surface surface, int i, int i2, boolean z, boolean z2) {
        a(k.a(this, surface, i, i2, z2, z));
    }

    public static /* synthetic */ void a(h hVar, Surface surface, int i, int i2, boolean z, boolean z2) {
        LiteavLog.i("VideoRenderer", "onSurfaceChanged %s size: %dx%d, old_surface: %s, isSurfaceFromTextureView: %b", surface, Integer.valueOf(i), Integer.valueOf(i2), hVar.g, Boolean.valueOf(z));
        if (hVar.g == surface) {
            com.tencent.liteav.base.util.n nVar = hVar.h;
            if (i == nVar.a && i2 == nVar.b) {
                LiteavLog.d("VideoRenderer", "setDisplaySurface same surface!");
                return;
            }
        }
        hVar.a(surface, i, i2, hVar.i);
        hVar.i = z2;
        hVar.j = z;
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.a.InterfaceC0022a
    public final void a(@NonNull Bitmap bitmap) {
        b(bitmap);
        a(l.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.renderer.a.InterfaceC0022a
    public final void a() {
        this.b.a(m.a(this));
    }

    public static /* synthetic */ void a(h hVar) {
        LiteavLog.i("VideoRenderer", "onSurfaceDestroy " + hVar.g);
        hVar.a(null, 0, 0, hVar.i);
    }

    public static /* synthetic */ void a(ByteBuffer byteBuffer, int i, int i2, Matrix matrix, TakeSnapshotListener takeSnapshotListener) {
        try {
            byteBuffer.position(0);
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            createBitmap.copyPixelsFromBuffer(byteBuffer);
            if (matrix == null) {
                matrix = new Matrix();
            }
            matrix.postScale(1.0f, -1.0f, i / 2.0f, i2 / 2.0f);
            takeSnapshotListener.onComplete(com.tencent.liteav.videobase.utils.b.a(createBitmap, matrix));
        } catch (Throwable th) {
            LiteavLog.e("VideoRenderer", "build snapshot bitmap failed.", th);
            takeSnapshotListener.onComplete(null);
        }
    }
}
