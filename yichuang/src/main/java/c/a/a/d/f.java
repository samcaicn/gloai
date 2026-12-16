package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureFailure;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ CameraCaptureCallback a;
    public final /* synthetic */ CameraCaptureFailure b;

    public /* synthetic */ f(CameraCaptureCallback cameraCaptureCallback, CameraCaptureFailure cameraCaptureFailure) {
        this.a = cameraCaptureCallback;
        this.b = cameraCaptureFailure;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraControlImpl.CameraCaptureCallbackSet.c(this.a, this.b);
    }
}
