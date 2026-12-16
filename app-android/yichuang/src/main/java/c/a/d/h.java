package c.a.d;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.view.PreviewStreamStateObserver;
import androidx.camera.view.PreviewView;
import androidx.camera.view.PreviewViewImplementation;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class h implements PreviewViewImplementation.OnSurfaceNotInUseListener {
    public final /* synthetic */ PreviewView.1 a;
    public final /* synthetic */ PreviewStreamStateObserver b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraInternal f62c;

    public /* synthetic */ h(PreviewView.1 r1, PreviewStreamStateObserver previewStreamStateObserver, CameraInternal cameraInternal) {
        this.a = r1;
        this.b = previewStreamStateObserver;
        this.f62c = cameraInternal;
    }

    public final void onSurfaceNotInUse() {
        this.a.f(this.b, this.f62c);
    }
}
