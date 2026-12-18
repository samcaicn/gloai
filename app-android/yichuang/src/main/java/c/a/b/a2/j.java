package c.a.b.a2;

import androidx.camera.core.impl.DeferrableSurfaces;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ glide.m_.b.a.a.a b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f26c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f27d;

    public /* synthetic */ j(Executor executor, glide.m_.b.a.a.a aVar, CallbackToFutureAdapter.Completer completer, long j) {
        this.a = executor;
        this.b = aVar;
        this.f26c = completer;
        this.f27d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeferrableSurfaces.b(this.a, this.b, this.f26c, this.f27d);
    }
}
