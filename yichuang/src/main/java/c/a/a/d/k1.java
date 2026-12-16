package c.a.a.d;

import androidx.camera.camera2.internal.ZoomControl;
import androidx.camera.core.ZoomState;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class k1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ZoomControl a;
    public final /* synthetic */ ZoomState b;

    public /* synthetic */ k1(ZoomControl zoomControl, ZoomState zoomState) {
        this.a = zoomControl;
        this.b = zoomState;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.h(this.b, completer);
    }
}
