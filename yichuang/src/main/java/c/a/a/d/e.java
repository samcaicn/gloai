package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.impl.CameraCaptureCallback;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ CameraCaptureCallback a;

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraControlImpl.CameraCaptureCallbackSet.a(this.a);
    }
}
