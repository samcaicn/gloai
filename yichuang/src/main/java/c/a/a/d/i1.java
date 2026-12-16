package c.a.a.d;

import androidx.camera.camera2.internal.TorchControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class i1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ TorchControl a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ i1(TorchControl torchControl, boolean z) {
        this.a = torchControl;
        this.b = z;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.d(this.b, completer);
    }
}
