package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ Camera2CameraControlImpl a;
    public final /* synthetic */ boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f10c;

    public /* synthetic */ l(Camera2CameraControlImpl camera2CameraControlImpl, boolean z, boolean z2) {
        this.a = camera2CameraControlImpl;
        this.b = z;
        this.f10c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e(this.b, this.f10c);
    }
}
