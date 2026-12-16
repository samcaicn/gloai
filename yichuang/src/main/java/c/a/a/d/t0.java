package c.a.a.d;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.FocusMeteringControl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class t0 implements Camera2CameraControlImpl.CaptureResultListener {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ int b;

    public /* synthetic */ t0(FocusMeteringControl focusMeteringControl, int i) {
        this.a = focusMeteringControl;
        this.b = i;
    }

    public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
        return this.a.f(this.b, totalCaptureResult);
    }
}
