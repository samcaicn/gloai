package c.a.a.e;

import androidx.camera.camera2.interop.Camera2CameraControl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ Camera2CameraControl a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ g(Camera2CameraControl camera2CameraControl, boolean z) {
        this.a = camera2CameraControl;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l(this.b);
    }
}
