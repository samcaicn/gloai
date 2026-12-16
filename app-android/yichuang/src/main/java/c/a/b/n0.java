package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class n0 implements ImageReaderProxy.OnImageAvailableListener {
    public static final /* synthetic */ n0 a = new n0();

    public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
        ImageCapture.j(imageReaderProxy);
    }
}
