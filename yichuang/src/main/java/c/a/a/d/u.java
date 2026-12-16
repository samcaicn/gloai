package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.UseCase;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ Camera2CameraImpl a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UseCase f16c;

    public /* synthetic */ u(Camera2CameraImpl camera2CameraImpl, CallbackToFutureAdapter.Completer completer, UseCase useCase) {
        this.a = camera2CameraImpl;
        this.b = completer;
        this.f16c = useCase;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.o(this.b, this.f16c);
    }
}
