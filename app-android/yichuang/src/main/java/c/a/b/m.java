package c.a.b;

import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ CameraX a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    public /* synthetic */ m(CameraX cameraX, CallbackToFutureAdapter.Completer completer) {
        this.a = cameraX;
        this.b = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraX.p(this.a, this.b);
    }
}
