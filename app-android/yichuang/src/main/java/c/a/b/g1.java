package c.a.b;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.core.util.Consumer;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class g1 implements Runnable {
    public final /* synthetic */ Consumer a;
    public final /* synthetic */ Surface b;

    public /* synthetic */ g1(Consumer consumer, Surface surface) {
        this.a = consumer;
        this.b = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceRequest.f(this.a, this.b);
    }
}
