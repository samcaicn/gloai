package c.a.b;

import androidx.camera.core.ImageCapture;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ Executor b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageCapture.OnImageCapturedCallback f40c;

    public /* synthetic */ l0(ImageCapture imageCapture, Executor executor, ImageCapture.OnImageCapturedCallback onImageCapturedCallback) {
        this.a = imageCapture;
        this.b = executor;
        this.f40c = onImageCapturedCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.v(this.b, this.f40c);
    }
}
