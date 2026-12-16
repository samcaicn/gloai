package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageProxy;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ ImageCapture.ImageCaptureRequest a;
    public final /* synthetic */ ImageProxy b;

    public /* synthetic */ b0(ImageCapture.ImageCaptureRequest imageCaptureRequest, ImageProxy imageProxy) {
        this.a = imageCaptureRequest;
        this.b = imageProxy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
