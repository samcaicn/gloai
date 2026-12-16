package WV;

import android.hardware.Camera;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jY, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1293jY implements Camera.PictureCallback {
    public final /* synthetic */ C2060vY a;

    public C1293jY(C2060vY c2060vY) {
        this.a = c2060vY;
    }

    @Override // android.hardware.Camera.PictureCallback
    public final void onPictureTaken(byte[] bArr, Camera camera) {
        try {
            this.a.m.flatten();
            camera.setParameters(this.a.m);
        } catch (RuntimeException e) {
            Log.e("cr_VideoCapture", "onPictureTaken, setParameters() ".concat(String.valueOf(e)));
        }
        try {
            camera.startPreview();
        } catch (RuntimeException e2) {
            Log.e("cr_VideoCapture", "onPictureTaken, startPreview() ".concat(String.valueOf(e2)));
        }
        synchronized (this.a.h) {
            C2060vY c2060vY = this.a;
            long j = c2060vY.i;
            if (j != 0) {
                synchronized (c2060vY.f) {
                    long j2 = c2060vY.e;
                    if (j2 != 0) {
                        J.N.VJJOO(4, j2, j, c2060vY, bArr);
                    }
                }
            }
            this.a.i = 0L;
        }
    }
}
