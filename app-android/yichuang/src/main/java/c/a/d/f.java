package c.a.d;

import androidx.camera.core.CameraInfo;
import androidx.camera.view.PreviewStreamStateObserver;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class f implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ PreviewStreamStateObserver a;
    public final /* synthetic */ CameraInfo b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f61c;

    public /* synthetic */ f(PreviewStreamStateObserver previewStreamStateObserver, CameraInfo cameraInfo, List list) {
        this.a = previewStreamStateObserver;
        this.b = cameraInfo;
        this.f61c = list;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.f(this.b, this.f61c, completer);
    }
}
