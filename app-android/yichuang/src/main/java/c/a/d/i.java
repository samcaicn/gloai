package c.a.d;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.view.PreviewView;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class i implements SurfaceRequest.TransformationInfoListener {
    public final /* synthetic */ PreviewView.1 a;
    public final /* synthetic */ CameraInternal b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f63c;

    public /* synthetic */ i(PreviewView.1 r1, CameraInternal cameraInternal, SurfaceRequest surfaceRequest) {
        this.a = r1;
        this.b = cameraInternal;
        this.f63c = surfaceRequest;
    }

    public final void onTransformationInfoUpdate(SurfaceRequest.TransformationInfo transformationInfo) {
        this.a.d(this.b, this.f63c, transformationInfo);
    }
}
