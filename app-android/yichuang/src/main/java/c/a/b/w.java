package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.internal.YuvToJpegProcessor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ YuvToJpegProcessor a;

    @Override // java.lang.Runnable
    public final void run() {
        ImageCapture.b(this.a);
    }
}
