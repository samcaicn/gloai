package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.core.impl.DeferrableSurface;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ Camera2CameraImpl a;
    public final /* synthetic */ CaptureSession b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f2c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f3d;

    public /* synthetic */ b0(Camera2CameraImpl camera2CameraImpl, CaptureSession captureSession, DeferrableSurface deferrableSurface, Runnable runnable) {
        this.a = camera2CameraImpl;
        this.b = captureSession;
        this.f2c = deferrableSurface;
        this.f3d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g(this.b, this.f2c, this.f3d);
    }
}
