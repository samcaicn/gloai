package c.a.b;

import androidx.camera.core.ProcessingImageReader;
import androidx.camera.core.impl.ImageReaderProxy;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class a1 implements Runnable {
    public final /* synthetic */ ProcessingImageReader.2 a;
    public final /* synthetic */ ImageReaderProxy.OnImageAvailableListener b;

    public /* synthetic */ a1(ProcessingImageReader.2 r1, ImageReaderProxy.OnImageAvailableListener onImageAvailableListener) {
        this.a = r1;
        this.b = onImageAvailableListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
