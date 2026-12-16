package c.a.d;

import androidx.camera.core.SurfaceRequest;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Consumer;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class t implements Consumer {
    public final /* synthetic */ CallbackToFutureAdapter.Completer a;

    public final void accept(Object obj) {
        this.a.set((SurfaceRequest.Result) obj);
    }
}
