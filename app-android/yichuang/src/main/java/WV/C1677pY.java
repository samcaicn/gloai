package WV;

import android.hardware.camera2.CameraDevice;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1677pY extends CameraDevice.StateCallback {
    public final /* synthetic */ C1996uY a;

    public C1677pY(C1996uY c1996uY) {
        this.a = c1996uY;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        C1996uY c1996uY = this.a;
        if (c1996uY.i != null) {
            c1996uY.i = null;
        }
        c1996uY.n.open();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        Log.e("cr_VideoCapture", "cameraDevice was closed unexpectedly");
        cameraDevice.close();
        C1996uY c1996uY = this.a;
        c1996uY.h = null;
        c1996uY.l(3);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        Log.e("cr_VideoCapture", "cameraDevice encountered an error");
        cameraDevice.close();
        C1996uY c1996uY = this.a;
        c1996uY.h = null;
        c1996uY.l(3);
        c1996uY.g(c1996uY, 69, "Camera device error " + Integer.toString(i));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        Log.e("cr_VideoCapture", "CameraDevice.StateCallback onOpened");
        C1996uY c1996uY = this.a;
        c1996uY.h = cameraDevice;
        c1996uY.n.close();
        c1996uY.l(1);
        C1996uY.k(c1996uY, 114);
    }
}
