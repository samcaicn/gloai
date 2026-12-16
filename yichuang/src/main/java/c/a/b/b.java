package c.a.b;

import android.media.ImageReader;
import androidx.camera.core.AndroidImageReaderProxy;
import androidx.camera.core.impl.ImageReaderProxy;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class b implements ImageReader.OnImageAvailableListener {
    public final /* synthetic */ AndroidImageReaderProxy a;
    public final /* synthetic */ Executor b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageReaderProxy.OnImageAvailableListener f28c;

    public /* synthetic */ b(AndroidImageReaderProxy androidImageReaderProxy, Executor executor, ImageReaderProxy.OnImageAvailableListener onImageAvailableListener) {
        this.a = androidImageReaderProxy;
        this.b = executor;
        this.f28c = onImageAvailableListener;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        this.a.d(this.b, this.f28c, imageReader);
    }
}
