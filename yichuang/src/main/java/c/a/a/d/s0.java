package c.a.a.d;

import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.FocusMeteringControl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class s0 implements Camera2CameraControlImpl.CaptureResultListener {
    public final /* synthetic */ FocusMeteringControl a;
    public final /* synthetic */ boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MeteringRectangle[] f13c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MeteringRectangle[] f14d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MeteringRectangle[] f15e;

    public /* synthetic */ s0(FocusMeteringControl focusMeteringControl, boolean z, MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3) {
        this.a = focusMeteringControl;
        this.b = z;
        this.f13c = meteringRectangleArr;
        this.f14d = meteringRectangleArr2;
        this.f15e = meteringRectangleArr3;
    }

    public final boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
        return this.a.h(this.b, this.f13c, this.f14d, this.f15e, totalCaptureResult);
    }
}
