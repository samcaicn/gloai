package c.a.a.d;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ Camera2CameraControlImpl.CameraControlSessionCallback a;
    public final /* synthetic */ TotalCaptureResult b;

    public /* synthetic */ g(Camera2CameraControlImpl.CameraControlSessionCallback cameraControlSessionCallback, TotalCaptureResult totalCaptureResult) {
        this.a = cameraControlSessionCallback;
        this.b = totalCaptureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
