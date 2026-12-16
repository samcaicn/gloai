package c.a.b;

import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceRequest;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class z0 implements Runnable {
    public final /* synthetic */ Preview.SurfaceProvider a;
    public final /* synthetic */ SurfaceRequest b;

    public /* synthetic */ z0(Preview.SurfaceProvider surfaceProvider, SurfaceRequest surfaceRequest) {
        this.a = surfaceProvider;
        this.b = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Preview.c(this.a, this.b);
    }
}
