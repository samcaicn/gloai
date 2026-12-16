package c.a.b;

import androidx.camera.core.ImageCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class c0 implements Runnable {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ ImageCapture.OnImageCapturedCallback b;

    public /* synthetic */ c0(ImageCapture imageCapture, ImageCapture.OnImageCapturedCallback onImageCapturedCallback) {
        this.a = imageCapture;
        this.b = onImageCapturedCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.t(this.b);
    }
}
