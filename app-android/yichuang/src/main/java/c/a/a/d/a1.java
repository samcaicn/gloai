package c.a.a.d;

import androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl;
import androidx.camera.camera2.internal.compat.CameraDeviceCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class a1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ SynchronizedCaptureSessionBaseImpl a;
    public final /* synthetic */ List b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraDeviceCompat f0c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SessionConfigurationCompat f1d;

    public /* synthetic */ a1(SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl, List list, CameraDeviceCompat cameraDeviceCompat, SessionConfigurationCompat sessionConfigurationCompat) {
        this.a = synchronizedCaptureSessionBaseImpl;
        this.b = list;
        this.f0c = cameraDeviceCompat;
        this.f1d = sessionConfigurationCompat;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.h(this.b, this.f0c, this.f1d, completer);
    }
}
