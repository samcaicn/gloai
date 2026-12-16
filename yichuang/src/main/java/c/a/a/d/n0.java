package c.a.a.d;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.ExposureControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class n0 implements Camera2CameraControlImpl.CaptureResultListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallbackToFutureAdapter.Completer b;

    public /* synthetic */ n0(int i, CallbackToFutureAdapter.Completer completer) {
        this.a = i;
        this.b = completer;
    }

    public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
        return ExposureControl.a(this.a, this.b, totalCaptureResult);
    }
}
