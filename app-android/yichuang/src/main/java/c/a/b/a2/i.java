package c.a.b.a2;

import androidx.camera.core.impl.DeferrableSurfaces;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class i implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ List a;
    public final /* synthetic */ ScheduledExecutorService b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f23c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f25e;

    public /* synthetic */ i(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j, boolean z) {
        this.a = list;
        this.b = scheduledExecutorService;
        this.f23c = executor;
        this.f24d = j;
        this.f25e = z;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return DeferrableSurfaces.d(this.a, this.b, this.f23c, this.f24d, this.f25e, completer);
    }
}
