package c.a.a.d;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class e1 implements AsyncFunction {
    public final /* synthetic */ SynchronizedCaptureSessionImpl a;
    public final /* synthetic */ CameraDevice b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SessionConfigurationCompat f4c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f5d;

    public /* synthetic */ e1(SynchronizedCaptureSessionImpl synchronizedCaptureSessionImpl, CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list) {
        this.a = synchronizedCaptureSessionImpl;
        this.b = cameraDevice;
        this.f4c = sessionConfigurationCompat;
        this.f5d = list;
    }

    public final glide.m_.b.a.a.a apply(Object obj) {
        return this.a.o(this.b, this.f4c, this.f5d, (List) obj);
    }
}
