package c.a.b;

import androidx.camera.core.CameraX;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ CameraX a;
    public final /* synthetic */ Executor b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f32d;

    public /* synthetic */ g(CameraX cameraX, Executor executor, long j, CallbackToFutureAdapter.Completer completer) {
        this.a = cameraX;
        this.b = executor;
        this.f31c = j;
        this.f32d = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b, this.f31c, this.f32d);
    }
}
