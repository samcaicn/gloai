package c.a.d;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.view.PreviewView;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ PreviewView.1 a;
    public final /* synthetic */ SurfaceRequest b;

    public /* synthetic */ j(PreviewView.1 r1, SurfaceRequest surfaceRequest) {
        this.a = r1;
        this.b = surfaceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b);
    }
}
