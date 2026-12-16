package com.tencent.liteav.videoproducer.capture;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import com.tencent.liteav.videoproducer.capture.ah;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class t extends CaptureSourceInterface {

    @NonNull
    public final Handler a;
    private final IVideoReporter b;
    private CaptureSourceInterface.CaptureSourceListener c;
    private CameraCaptureParams g;
    private boolean d = true;
    private boolean e = false;
    private boolean f = false;
    private final CaptureSourceInterface.CaptureSourceListener h = new AnonymousClass1();

    public t(@NonNull IVideoReporter iVideoReporter, @NonNull Looper looper) {
        this.b = iVideoReporter;
        this.a = new CustomHandler(looper);
    }

    public static /* synthetic */ void c(t tVar) {
        tVar.c = null;
        CameraCaptureSingleton.getInstance().removeListener(tVar.h);
        tVar.d = true;
        tVar.e = false;
        tVar.f = false;
        CameraCaptureSingleton.getInstance().stop();
    }

    public static /* synthetic */ boolean h(t tVar) {
        tVar.f = true;
        return true;
    }

    public final void a(Runnable runnable) {
        if (this.a != null) {
            if (Looper.myLooper() == this.a.getLooper()) {
                runnable.run();
            } else {
                this.a.post(runnable);
            }
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void pause() {
        LiteavLog.i("CameraCapturer", "pause");
        a(ab.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void resume() {
        LiteavLog.i("CameraCapturer", "resume");
        a(u.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void setCaptureCloudConfig(CaptureCloudConfig captureCloudConfig) {
        a(v.a(captureCloudConfig));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void start(Object obj, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener) {
        LiteavLog.i("CameraCapturer", "Start: ");
        a(y.a(this, captureParams, captureSourceListener, obj));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void stop() {
        LiteavLog.i("CameraCapturer", "Stop");
        a(z.a(this));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void updateParams(CaptureSourceInterface.CaptureParams captureParams) {
        LiteavLog.i("CameraCapturer", "updateParams");
        a(aa.a(this, captureParams));
    }

    /* renamed from: com.tencent.liteav.videoproducer.capture.t$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class AnonymousClass1 implements CaptureSourceInterface.CaptureSourceListener {
        public AnonymousClass1() {
        }

        public static /* synthetic */ void a(AnonymousClass1 anonymousClass1, boolean z) {
            t.a(t.this, z);
            if (t.this.c != null) {
                t.this.c.onStartFinish(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCameraTouchEnable(boolean z) {
            if (t.this.c != null) {
                t.this.c.onCameraTouchEnable(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCameraZoomEnable(boolean z) {
            if (t.this.c != null) {
                t.this.c.onCameraZoomEnable(z);
            }
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCaptureError() {
            t.this.a(ae.a(this));
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onCaptureFirstFrame() {
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame) {
            if (pixelFrame != null) {
                pixelFrame.retain();
            }
            t.this.a(ad.a(this, pixelFrame));
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onScreenDisplayOrientationChanged(boolean z) {
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
        public final void onStartFinish(boolean z) {
            t.this.a(ac.a(this, z));
        }

        public static /* synthetic */ void a(AnonymousClass1 anonymousClass1, PixelFrame pixelFrame) {
            if (!t.this.d) {
                if (t.this.c != null) {
                    if (!t.this.f) {
                        t.h(t.this);
                        t.this.c.onCaptureFirstFrame();
                    }
                    t.this.c.onFrameAvailable(t.this, pixelFrame);
                    pixelFrame.release();
                    return;
                }
                pixelFrame.release();
                return;
            }
            pixelFrame.release();
        }

        public static /* synthetic */ void a(AnonymousClass1 anonymousClass1) {
            if (t.this.b != null) {
                t.this.b.notifyError(i.a.ERR_VIDEO_CAPTURE_CAMERA_INVALID_DEVICE, "create EGLCore failed", new Object[0]);
            }
            if (t.this.c != null) {
                t.this.c.onCaptureError();
            }
        }
    }

    public static Rotation b() {
        return CameraCaptureSingleton.getInstance().getCameraRotation();
    }

    public static /* synthetic */ void b(t tVar) {
        if (tVar.d) {
            return;
        }
        tVar.d = true;
        CameraCaptureSingleton.getInstance().pause();
    }

    public static boolean a() {
        return !CameraCaptureSingleton.getInstance().isAutoFocusEnabled();
    }

    public final void a(int i, int i2) {
        a(w.a(i, i2));
    }

    public final void a(float f) {
        LiteavLog.i("CameraCapturer", "setZoom: ".concat(String.valueOf(f)));
        a(x.a(f));
    }

    public static /* synthetic */ void a(t tVar, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj) {
        tVar.d = false;
        tVar.g = new CameraCaptureParams((CameraCaptureParams) captureParams);
        tVar.c = captureSourceListener;
        CameraCaptureSingleton.getInstance().start(obj, tVar.g, tVar.h);
        tVar.g.a = null;
    }

    public static /* synthetic */ void a(t tVar, CaptureSourceInterface.CaptureParams captureParams) {
        tVar.g = new CameraCaptureParams((CameraCaptureParams) captureParams);
        if (tVar.d) {
            tVar.e = true;
        } else {
            CameraCaptureSingleton.getInstance().updateParams(tVar.g);
            tVar.g.a = null;
        }
    }

    public static /* synthetic */ void a(t tVar) {
        if (tVar.d) {
            tVar.d = false;
            if (tVar.e) {
                tVar.e = false;
                CameraCaptureSingleton.getInstance().updateParams(tVar.g);
                tVar.g.a = null;
                return;
            }
            CameraCaptureSingleton.getInstance().resume();
        }
    }

    public static /* synthetic */ void a(t tVar, boolean z) {
        if (tVar.b != null) {
            ah.a cameraAPIType = CameraCaptureSingleton.getInstance().getCameraAPIType();
            if (z) {
                tVar.b.notifyEvent(i.b.EVT_VIDEO_CAPTURE_CAMERA_START_SUCCESS, "cameraAPIType " + cameraAPIType + " params:" + tVar.g, new Object[0]);
                return;
            }
            tVar.b.notifyError(i.a.ERR_VIDEO_CAPTURE_CAMERA_INVALID_DEVICE, "cameraAPIType " + cameraAPIType + " params:" + tVar.g, new Object[0]);
        }
    }
}
