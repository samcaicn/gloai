package c.a.d;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.TextureViewImplementation;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ TextureViewImplementation a;
    public final /* synthetic */ SurfaceRequest b;

    public /* synthetic */ p(TextureViewImplementation textureViewImplementation, SurfaceRequest surfaceRequest) {
        this.a = textureViewImplementation;
        this.b = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
