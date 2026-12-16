package c.a.a.d;

import androidx.camera.camera2.internal.ZoomControl;
import androidx.camera.core.ZoomState;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class m1 implements Runnable {
    public final /* synthetic */ ZoomControl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ZoomState f12c;

    public /* synthetic */ m1(ZoomControl zoomControl, CallbackToFutureAdapter.Completer completer, ZoomState zoomState) {
        this.a = zoomControl;
        this.b = completer;
        this.f12c = zoomState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.f12c);
    }
}
