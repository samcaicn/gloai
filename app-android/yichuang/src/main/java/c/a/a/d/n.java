package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ Camera2CameraControlImpl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    public /* synthetic */ n(Camera2CameraControlImpl camera2CameraControlImpl, CallbackToFutureAdapter.Completer completer) {
        this.a = camera2CameraControlImpl;
        this.b = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.n(this.b);
    }
}
