package c.a.b;

import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.SafeCloseImageReaderProxy;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class f1 implements ForwardingImageProxy.OnImageCloseListener {
    public final /* synthetic */ SafeCloseImageReaderProxy a;

    public final void onImageClose(ImageProxy imageProxy) {
        this.a.b(imageProxy);
    }
}
