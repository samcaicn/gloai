package c.a.d;

import androidx.camera.view.CameraController;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ CameraController a;
    public final /* synthetic */ int b;

    public /* synthetic */ b(CameraController cameraController, int i) {
        this.a = cameraController;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f(this.b);
    }
}
