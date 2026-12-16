package c.a.a.d;

import androidx.camera.camera2.internal.ExposureControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class l0 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ExposureControl a;
    public final /* synthetic */ int b;

    public /* synthetic */ l0(ExposureControl exposureControl, int i) {
        this.a = exposureControl;
        this.b = i;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.e(this.b, completer);
    }
}
