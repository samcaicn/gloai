package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.futures.AsyncFunction;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class q0 implements AsyncFunction {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ ImageCapture.TakePictureState b;

    public /* synthetic */ q0(ImageCapture imageCapture, ImageCapture.TakePictureState takePictureState) {
        this.a = imageCapture;
        this.b = takePictureState;
    }

    public final f.m.b.a.a.a apply(Object obj) {
        return this.a.q(this.b, (Void) obj);
    }
}
