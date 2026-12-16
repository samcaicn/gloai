package com.tencent.liteav.videoproducer.capture;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.g;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import com.tencent.liteav.videoproducer.capture.ScreenCapturer;
import com.tencent.liteav.videoproducer.capture.VirtualCamera;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class aj extends CaptureSourceInterface {
    public CaptureSourceInterface a;
    private VirtualCamera b;
    private VirtualCamera.VirtualCameraParams c;
    private CaptureSourceInterface.CaptureParams d;
    private CaptureSourceInterface.CaptureSourceListener e;
    private final Looper f;
    private final Context g;
    private final IVideoReporter h;
    private Object i;

    @NonNull
    private final CustomHandler k;
    private boolean j = false;
    private a l = a.STOPED;
    private boolean m = false;
    private final CaptureSourceInterface.CaptureSourceListener o = new AnonymousClass1();
    private final com.tencent.liteav.videobase.utils.g n = new com.tencent.liteav.videobase.utils.g("CaptureController", 1000, new g.a(this) { // from class: com.tencent.liteav.videoproducer.capture.ak
        private final aj a;

        {
            this.a = this;
        }

        @Override // com.tencent.liteav.videobase.utils.g.a
        public final void a(double d) {
            this.a.h.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_CAPTURE_REAL_FRAME_RATE, Double.valueOf(d));
        }
    });

    /* renamed from: com.tencent.liteav.videoproducer.capture.aj$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class AnonymousClass1 implements CaptureSourceInterface.CaptureSourceListener {
        public AnonymousClass1() {
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCameraTouchEnable(boolean z) {
            if (aj.this.e != null) {
                aj.this.e.onCameraTouchEnable(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCameraZoomEnable(boolean z) {
            if (aj.this.e != null) {
                aj.this.e.onCameraZoomEnable(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCaptureError() {
            if (aj.this.e != null) {
                aj.this.e.onCaptureError();
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCaptureFirstFrame() {
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame) {
            if (!aj.this.m) {
                aj.f(aj.this);
                LiteavLog.i("CaptureController", "CaptureController received first frame.");
            }
            if (pixelFrame != null) {
                aj.this.a(ar.a(this));
            }
            if (aj.this.e != null) {
                aj.this.e.onFrameAvailable(aj.this, pixelFrame);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onScreenDisplayOrientationChanged(boolean z) {
            if (aj.this.e != null) {
                aj.this.e.onScreenDisplayOrientationChanged(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onStartFinish(boolean z) {
            if (aj.this.e != null) {
                aj.this.e.onStartFinish(z);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        STOPED,
        STARTED,
        PAUSED
    }

    public aj(@NonNull Context context, @NonNull Looper looper, @NonNull IVideoReporter iVideoReporter) {
        this.g = context.getApplicationContext();
        this.f = looper;
        this.h = iVideoReporter;
        this.k = new CustomHandler(looper);
    }

    public static /* synthetic */ void b(aj ajVar) {
        if (ajVar.l != a.PAUSED) {
            LiteavLog.w("CaptureController", "resume capture but mStatus is " + ajVar.l);
            return;
        }
        ajVar.l = a.STARTED;
        VirtualCamera virtualCamera = ajVar.b;
        if (virtualCamera != null) {
            virtualCamera.stop();
            ajVar.b = null;
        }
        CaptureSourceInterface captureSourceInterface = ajVar.a;
        if (captureSourceInterface != null) {
            captureSourceInterface.resume();
        }
    }

    public static /* synthetic */ void c(aj ajVar) {
        if (ajVar.l != a.STARTED) {
            LiteavLog.w("CaptureController", "pause capture but mStatus is " + ajVar.l);
            return;
        }
        ajVar.l = a.PAUSED;
        CaptureSourceInterface captureSourceInterface = ajVar.a;
        if (captureSourceInterface != null) {
            captureSourceInterface.pause();
        }
        if (ajVar.j) {
            if (ajVar.c == null) {
                CaptureSourceInterface.CaptureParams captureParams = ajVar.d;
                ajVar.a((Bitmap) null, 5, captureParams.c, captureParams.d);
            } else {
                ajVar.b = new VirtualCamera(ajVar.f, ajVar.h);
            }
            VirtualCamera virtualCamera = ajVar.b;
            if (virtualCamera != null) {
                virtualCamera.start(ajVar.i, ajVar.c, ajVar.o);
                return;
            }
            return;
        }
        ajVar.n.b();
    }

    public static /* synthetic */ boolean f(aj ajVar) {
        ajVar.m = true;
        return true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void pause() {
        LiteavLog.i("CaptureController", "pause");
        a(an.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void resume() {
        LiteavLog.i("CaptureController", "resume");
        a(ao.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void setCaptureCloudConfig(CaptureCloudConfig captureCloudConfig) {
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void start(Object obj, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener) {
        LiteavLog.i("CaptureController", "Start params = " + captureParams.toString() + ", glContext=" + obj);
        a(am.a(this, captureParams, captureSourceListener, obj));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void stop() {
        LiteavLog.i("CaptureController", "Stop");
        a(ap.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void updateParams(CaptureSourceInterface.CaptureParams captureParams) {
        a(aq.a(this, captureParams));
    }

    public final void a(Bitmap bitmap, int i, int i2, int i3) {
        LiteavLog.i("CaptureController", "setVirtualCameraParams fps = " + i + ",width=" + i2 + ",height=" + i3 + ",bm=" + bitmap);
        a(al.a(this, bitmap, i, i3, i2));
    }

    public static /* synthetic */ void a(aj ajVar, Bitmap bitmap, int i, int i2, int i3) {
        VirtualCamera.VirtualCameraParams virtualCameraParams = new VirtualCamera.VirtualCameraParams();
        ajVar.c = virtualCameraParams;
        virtualCameraParams.a = bitmap;
        virtualCameraParams.b = i;
        virtualCameraParams.d = i2;
        virtualCameraParams.c = i3;
        VirtualCamera virtualCamera = ajVar.b;
        if (virtualCamera != null) {
            virtualCamera.stop();
        }
        ajVar.b = new VirtualCamera(ajVar.f, ajVar.h);
        ajVar.j = true;
    }

    public static /* synthetic */ void a(aj ajVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        if (ajVar.l != a.STOPED) {
            LiteavLog.w("CaptureController", "Start capture but mStatus is " + ajVar.l);
            return;
        }
        ajVar.n.b();
        ajVar.l = a.STARTED;
        if (captureParams instanceof CameraCaptureParams) {
            ajVar.a = new t(ajVar.h, ajVar.f);
        } else if (captureParams instanceof ScreenCapturer.ScreenCaptureParams) {
            ajVar.a = new ScreenCapturer(ajVar.g, ajVar.f, ajVar.h);
        } else {
            LiteavLog.w("CaptureController", "initCaptureSource： param is VirtualCameraParams");
        }
        ajVar.e = captureSourceListener;
        ajVar.d = captureParams;
        ajVar.i = obj;
        CaptureSourceInterface captureSourceInterface = ajVar.a;
        if (captureSourceInterface != null) {
            captureSourceInterface.start(obj, captureParams, ajVar.o);
        }
    }

    public static /* synthetic */ void a(aj ajVar) {
        a aVar = ajVar.l;
        a aVar2 = a.STOPED;
        if (aVar == aVar2) {
            LiteavLog.w("CaptureController", "Stop capture but mStatus is stoped");
            return;
        }
        ajVar.l = aVar2;
        CaptureSourceInterface captureSourceInterface = ajVar.a;
        if (captureSourceInterface != null) {
            captureSourceInterface.stop();
            ajVar.a = null;
        }
        VirtualCamera virtualCamera = ajVar.b;
        if (virtualCamera != null) {
            virtualCamera.stop();
            ajVar.b = null;
        }
        ajVar.m = false;
        ajVar.n.b();
    }

    public static /* synthetic */ void a(aj ajVar, CaptureSourceInterface.CaptureParams captureParams) {
        VirtualCamera virtualCamera;
        CaptureSourceInterface captureSourceInterface = ajVar.a;
        if (captureSourceInterface == null) {
            return;
        }
        ajVar.d = captureParams;
        a aVar = ajVar.l;
        if (aVar == a.STARTED) {
            captureSourceInterface.updateParams(captureParams);
            return;
        }
        if (aVar == a.PAUSED) {
            captureSourceInterface.updateParams(captureParams);
            if (!ajVar.j || (virtualCamera = ajVar.b) == null) {
                return;
            }
            virtualCamera.updateParams(ajVar.d);
        }
    }

    public final void a(Runnable runnable) {
        if (Looper.myLooper() == this.k.getLooper()) {
            runnable.run();
        } else {
            this.k.post(runnable);
        }
    }
}
