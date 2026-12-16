package c.a.b;

import androidx.camera.core.ImageCapture;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class g0 implements Runnable {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ ImageCapture.OutputFileOptions b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f33c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCapture.OnImageSavedCallback f34d;

    public /* synthetic */ g0(ImageCapture imageCapture, ImageCapture.OutputFileOptions outputFileOptions, Executor executor, ImageCapture.OnImageSavedCallback onImageSavedCallback) {
        this.a = imageCapture;
        this.b = outputFileOptions;
        this.f33c = executor;
        this.f34d = onImageSavedCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.x(this.b, this.f33c, this.f34d);
    }
}
