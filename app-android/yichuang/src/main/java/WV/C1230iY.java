package WV;

import android.hardware.Camera;
import org.chromium.media.VideoCapture;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1230iY implements Camera.ErrorCallback {
    public final /* synthetic */ C2060vY a;

    public C1230iY(C2060vY c2060vY) {
        this.a = c2060vY;
    }

    @Override // android.hardware.Camera.ErrorCallback
    public final void onError(int i, Camera camera) {
        VideoCapture videoCapture = this.a;
        videoCapture.g(videoCapture, 68, "Error id: " + i);
        synchronized (this.a.h) {
            try {
                C2060vY c2060vY = this.a;
                long j = c2060vY.i;
                if (j == 0) {
                    return;
                }
                c2060vY.f(j);
                this.a.i = 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
