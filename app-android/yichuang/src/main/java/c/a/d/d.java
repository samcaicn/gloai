package c.a.d;

import androidx.camera.core.CameraSelector;
import androidx.camera.view.CameraController;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ CameraController a;
    public final /* synthetic */ CameraSelector b;

    public /* synthetic */ d(CameraController cameraController, CameraSelector cameraSelector) {
        this.a = cameraController;
        this.b = cameraSelector;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b);
    }
}
