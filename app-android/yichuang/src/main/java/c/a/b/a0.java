package c.a.b;

import androidx.camera.core.ImageCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class a0 implements Runnable {
    public final /* synthetic */ ImageCapture.ImageCaptureRequest a;
    public final /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f20c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f21d;

    public /* synthetic */ a0(ImageCapture.ImageCaptureRequest imageCaptureRequest, int i, String str, Throwable th) {
        this.a = imageCaptureRequest;
        this.b = i;
        this.f20c = str;
        this.f21d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b, this.f20c, this.f21d);
    }
}
