package c.a.d;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.TextureViewImplementation;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ TextureViewImplementation a;
    public final /* synthetic */ Surface b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f.m.b.a.a.a f64c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f65d;

    public /* synthetic */ q(TextureViewImplementation textureViewImplementation, Surface surface, f.m.b.a.a.a aVar, SurfaceRequest surfaceRequest) {
        this.a = textureViewImplementation;
        this.b = surface;
        this.f64c = aVar;
        this.f65d = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f(this.b, this.f64c, this.f65d);
    }
}
