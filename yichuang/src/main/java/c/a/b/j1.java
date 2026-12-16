package c.a.b;

import androidx.camera.core.SurfaceRequest;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j1 implements Runnable {
    public final /* synthetic */ SurfaceRequest.TransformationInfoListener a;
    public final /* synthetic */ SurfaceRequest.TransformationInfo b;

    public /* synthetic */ j1(SurfaceRequest.TransformationInfoListener transformationInfoListener, SurfaceRequest.TransformationInfo transformationInfo) {
        this.a = transformationInfoListener;
        this.b = transformationInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceRequest.i(this.a, this.b);
    }
}
