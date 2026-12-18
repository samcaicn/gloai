package c.a.a.d;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.CaptureSession;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class i0 implements AsyncFunction {
    public final /* synthetic */ CaptureSession a;
    public final /* synthetic */ SessionConfig b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f8c;

    public /* synthetic */ i0(CaptureSession captureSession, SessionConfig sessionConfig, CameraDevice cameraDevice) {
        this.a = captureSession;
        this.b = sessionConfig;
        this.f8c = cameraDevice;
    }

    public final glide.m_.b.a.a.a apply(Object obj) {
        return this.a.d(this.b, this.f8c, (List) obj);
    }
}
