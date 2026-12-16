package c.a.d;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.SurfaceViewImplementation;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ SurfaceViewImplementation a;
    public final /* synthetic */ SurfaceRequest b;

    public /* synthetic */ l(SurfaceViewImplementation surfaceViewImplementation, SurfaceRequest surfaceRequest) {
        this.a = surfaceViewImplementation;
        this.b = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c(this.b);
    }
}
