package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j0 implements ImageReaderProxy.OnImageAvailableListener {
    public final /* synthetic */ CallbackToFutureAdapter.Completer a;

    public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
        ImageCapture.A(this.a, imageReaderProxy);
    }
}
