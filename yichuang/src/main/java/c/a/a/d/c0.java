package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.UseCase;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class c0 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ Camera2CameraImpl a;
    public final /* synthetic */ UseCase b;

    public /* synthetic */ c0(Camera2CameraImpl camera2CameraImpl, UseCase useCase) {
        this.a = camera2CameraImpl;
        this.b = useCase;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.m(this.b, completer);
    }
}
