package c.a.b;

import androidx.camera.core.ImageSaver;
import java.io.File;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class t0 implements Runnable {
    public final /* synthetic */ ImageSaver a;
    public final /* synthetic */ File b;

    public /* synthetic */ t0(ImageSaver imageSaver, File file) {
        this.a = imageSaver;
        this.b = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f(this.b);
    }
}
