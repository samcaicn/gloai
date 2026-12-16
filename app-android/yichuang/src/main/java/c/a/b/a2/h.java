package c.a.b.a2;

import androidx.camera.core.impl.DeferrableSurfaces;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ f.m.b.a.a.a a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f22c;

    public /* synthetic */ h(f.m.b.a.a.a aVar, CallbackToFutureAdapter.Completer completer, long j) {
        this.a = aVar;
        this.b = completer;
        this.f22c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeferrableSurfaces.a(this.a, this.b, this.f22c);
    }
}
