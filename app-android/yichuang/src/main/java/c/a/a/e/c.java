package c.a.a.e;

import androidx.camera.camera2.interop.Camera2CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ Camera2CameraControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    public /* synthetic */ c(Camera2CameraControl camera2CameraControl, CallbackToFutureAdapter.Completer completer) {
        this.a = camera2CameraControl;
        this.b = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
