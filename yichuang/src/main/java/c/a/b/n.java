package c.a.b;

import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class n implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ CameraX a;

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return CameraX.q(this.a, completer);
    }
}
