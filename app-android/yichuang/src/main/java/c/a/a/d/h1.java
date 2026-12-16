package c.a.a.d;

import androidx.camera.camera2.internal.TorchControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class h1 implements Runnable {
    public final /* synthetic */ TorchControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6c;

    public /* synthetic */ h1(TorchControl torchControl, CallbackToFutureAdapter.Completer completer, boolean z) {
        this.a = torchControl;
        this.b = completer;
        this.f6c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.f6c);
    }
}
