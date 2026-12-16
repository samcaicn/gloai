package org.chromium.media;

import J.N;
import WV.AbstractC0721ah;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CameraAvailabilityObserver extends CameraManager.AvailabilityCallback {
    public final Object a;
    public long b;
    public final CameraManager c;
    public final Handler d;

    public CameraAvailabilityObserver(long j) {
        Object obj = new Object();
        this.a = obj;
        synchronized (obj) {
            this.b = j;
        }
        this.c = (CameraManager) AbstractC0721ah.a.getSystemService("camera");
        HandlerThread handlerThread = new HandlerThread("CameraAvailabilityObserver_ObservationThread");
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
    }

    public static CameraAvailabilityObserver createCameraAvailabilityObserver(long j) {
        return new CameraAvailabilityObserver(j);
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        synchronized (this.a) {
            try {
                long j = this.b;
                if (j == 0) {
                    return;
                }
                N.VJO(120, j, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        synchronized (this.a) {
            try {
                long j = this.b;
                if (j == 0) {
                    return;
                }
                N.VJO(120, j, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void startObservation() {
        this.c.registerAvailabilityCallback(this, this.d);
    }

    public final void stopObservation() {
        synchronized (this.a) {
            this.b = 0L;
        }
        this.c.unregisterAvailabilityCallback(this);
    }
}
