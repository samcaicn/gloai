package c.a.b;

import androidx.camera.core.VideoCapture;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class v1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ AtomicReference a;

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return VideoCapture.f(this.a, completer);
    }
}
