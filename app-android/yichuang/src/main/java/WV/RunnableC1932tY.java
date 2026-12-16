package WV;

import android.graphics.Rect;
import android.hardware.camera2.CameraDevice;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1932tY implements Runnable {
    public final /* synthetic */ C1996uY a;

    public RunnableC1932tY(C1996uY c1996uY) {
        this.a = c1996uY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1996uY c1996uY = this.a;
        CameraDevice cameraDevice = c1996uY.h;
        if (cameraDevice == null) {
            return;
        }
        cameraDevice.close();
        c1996uY.l(3);
        c1996uY.r = new Rect();
    }
}
