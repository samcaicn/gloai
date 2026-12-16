package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureResult;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ CameraCaptureCallback a;
    public final /* synthetic */ CameraCaptureResult b;

    public /* synthetic */ d(CameraCaptureCallback cameraCaptureCallback, CameraCaptureResult cameraCaptureResult) {
        this.a = cameraCaptureCallback;
        this.b = cameraCaptureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraControlImpl.CameraCaptureCallbackSet.b(this.a, this.b);
    }
}
