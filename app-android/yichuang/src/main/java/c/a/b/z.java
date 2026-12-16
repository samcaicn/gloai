package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.futures.AsyncFunction;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class z implements AsyncFunction {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ ImageCapture.ImageCaptureRequest b;

    public /* synthetic */ z(ImageCapture imageCapture, ImageCapture.ImageCaptureRequest imageCaptureRequest) {
        this.a = imageCapture;
        this.b = imageCaptureRequest;
    }

    public final f.m.b.a.a.a apply(Object obj) {
        return this.a.C(this.b, (Void) obj);
    }
}
