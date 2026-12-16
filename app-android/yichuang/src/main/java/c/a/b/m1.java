package c.a.b;

import androidx.camera.core.SurfaceRequest;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class m1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;

    public /* synthetic */ m1(AtomicReference atomicReference, String str) {
        this.a = atomicReference;
        this.b = str;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return SurfaceRequest.a(this.a, this.b, completer);
    }
}
