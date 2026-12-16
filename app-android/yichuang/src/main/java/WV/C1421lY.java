package WV;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import android.util.Log;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1421lY extends CameraCaptureSession.StateCallback {
    public final ImageReader a;
    public final CaptureRequest b;
    public final long c;
    public final /* synthetic */ C1996uY d;

    public C1421lY(C1996uY c1996uY, ImageReader imageReader, CaptureRequest captureRequest, long j) {
        this.d = c1996uY;
        this.a = imageReader;
        this.b = captureRequest;
        this.c = j;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        this.a.close();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        Log.e("cr_VideoCapture", "failed configuring capture session");
        this.d.f(this.c);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        long j = this.c;
        C1996uY c1996uY = this.d;
        TraceEvent.h("VideoCaptureCamera2.java", "CrPhotoSessionListener.onConfigured");
        try {
            TraceEvent.h("VideoCaptureCamera2.java", "Calling CameraCaptureSession.capture()");
            cameraCaptureSession.capture(this.b, null, null);
        } catch (CameraAccessException e) {
            Log.e("cr_VideoCapture", "capture() CameraAccessException", e);
            c1996uY.f(j);
        } catch (IllegalStateException e2) {
            Log.e("cr_VideoCapture", "capture() IllegalStateException", e2);
            c1996uY.f(j);
        }
    }
}
