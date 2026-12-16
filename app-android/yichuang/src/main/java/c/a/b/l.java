package c.a.b;

import android.content.Context;
import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ CameraX a;
    public final /* synthetic */ Context b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f37c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f38d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f39e;

    public /* synthetic */ l(CameraX cameraX, Context context, Executor executor, CallbackToFutureAdapter.Completer completer, long j) {
        this.a = cameraX;
        this.b = context;
        this.f37c = executor;
        this.f38d = completer;
        this.f39e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f(this.b, this.f37c, this.f38d, this.f39e);
    }
}
