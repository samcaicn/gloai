package c.a.a.d;

import androidx.camera.camera2.internal.ExposureControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class m0 implements Runnable {
    public final /* synthetic */ ExposureControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11c;

    public /* synthetic */ m0(ExposureControl exposureControl, CallbackToFutureAdapter.Completer completer, int i) {
        this.a = exposureControl;
        this.b = completer;
        this.f11c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c(this.b, this.f11c);
    }
}
