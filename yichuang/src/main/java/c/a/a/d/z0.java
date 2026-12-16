package c.a.a.d;

import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class z0 implements Runnable {
    public final /* synthetic */ SynchronizedCaptureSessionBaseImpl a;
    public final /* synthetic */ SynchronizedCaptureSession b;

    public /* synthetic */ z0(SynchronizedCaptureSessionBaseImpl synchronizedCaptureSessionBaseImpl, SynchronizedCaptureSession synchronizedCaptureSession) {
        this.a = synchronizedCaptureSessionBaseImpl;
        this.b = synchronizedCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f(this.b);
    }
}
