package com.tencent.liteav.videoproducer.capture;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class at extends CaptureSourceInterface {

    @NonNull
    public final CustomHandler a;

    @NonNull
    public final IVideoReporter b;

    @Nullable
    public com.tencent.liteav.videobase.b.e c;
    public CaptureSourceInterface.CaptureSourceListener d;
    public com.tencent.liteav.videobase.frame.e e;

    public at(@NonNull Looper looper, @NonNull IVideoReporter iVideoReporter) {
        this.a = new CustomHandler(looper);
        this.b = iVideoReporter;
    }

    public static /* synthetic */ void a(at atVar, CaptureSourceInterface.CaptureSourceListener captureSourceListener, Object obj, CaptureSourceInterface.CaptureParams captureParams) {
        if (atVar.c != null) {
            LiteavLog.e("GLCapturerSource", "capture source has already started!");
            return;
        }
        atVar.d = captureSourceListener;
        com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
        atVar.c = eVar;
        try {
            eVar.a(obj, null, 128, 128);
            atVar.c.a();
            atVar.e = new com.tencent.liteav.videobase.frame.e();
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e("GLCapturerSource", "initializeEGL failed.", e);
            atVar.b.notifyError(i.a.ERR_VIDEO_CAPTURE_EGL_CORE_CREATE_FAILED, "create EGLCore failed, errorCode:" + e.mErrorCode, new Object[0]);
            atVar.c = null;
        }
        atVar.a(captureParams);
    }

    public abstract void a(CaptureSourceInterface.CaptureParams captureParams);

    public abstract void b();

    public final void b(Runnable runnable) {
        if (this.a.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.a.a(runnable);
        }
    }

    public final boolean c() {
        com.tencent.liteav.videobase.b.e eVar = this.c;
        if (eVar == null) {
            LiteavLog.e("GLCapturerSource", "makeCurrent on mEGLCore is null");
            return false;
        }
        try {
            eVar.a();
            return true;
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e("GLCapturerSource", "make current failed.", e);
            this.b.notifyError(i.a.ERR_VIDEO_CAPTURE_OPENGL_ERROR, "OpenGL report error, errorCode:" + e.mErrorCode, new Object[0]);
            return false;
        }
    }

    public final void d() {
        CaptureSourceInterface.CaptureSourceListener captureSourceListener = this.d;
        if (captureSourceListener != null) {
            captureSourceListener.onCaptureError();
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public void setCaptureCloudConfig(CaptureCloudConfig captureCloudConfig) {
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public void start(Object obj, CaptureSourceInterface.CaptureParams captureParams, CaptureSourceInterface.CaptureSourceListener captureSourceListener) {
        a(au.a(this, captureSourceListener, obj, captureParams));
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public void stop() {
        a(av.a(this));
    }

    public final void a() {
        b();
        com.tencent.liteav.videobase.b.e eVar = this.c;
        if (eVar != null) {
            try {
                eVar.a();
                com.tencent.liteav.videobase.frame.e eVar2 = this.e;
                if (eVar2 != null) {
                    eVar2.b();
                    this.e = null;
                }
            } catch (com.tencent.liteav.videobase.b.g e) {
                LiteavLog.e("GLCapturerSource", "EGLCore destroy failed.", e);
            }
            com.tencent.liteav.videobase.b.e.a(this.c);
            this.c = null;
        }
        this.d = null;
    }

    public final void a(Runnable runnable) {
        if (this.a.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.a.post(runnable);
        }
    }

    public final void a(boolean z) {
        CaptureSourceInterface.CaptureSourceListener captureSourceListener = this.d;
        if (captureSourceListener != null) {
            captureSourceListener.onStartFinish(z);
        }
    }
}
