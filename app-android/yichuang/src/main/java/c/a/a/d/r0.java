package c.a.a.d;

import androidx.camera.camera2.internal.FocusMeteringControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class r0 implements Runnable {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    public /* synthetic */ r0(FocusMeteringControl focusMeteringControl, CallbackToFutureAdapter.Completer completer) {
        this.a = focusMeteringControl;
        this.b = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
