package c.a.b;

import android.net.Uri;
import androidx.camera.core.ImageSaver;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class s0 implements Runnable {
    public final /* synthetic */ ImageSaver a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ s0(ImageSaver imageSaver, Uri uri) {
        this.a = imageSaver;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b);
    }
}
