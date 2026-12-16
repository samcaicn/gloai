package c.a.a.d;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.camera2.internal.Camera2CameraImpl;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class d0 implements Runnable {
    public final /* synthetic */ Surface a;
    public final /* synthetic */ SurfaceTexture b;

    public /* synthetic */ d0(Surface surface, SurfaceTexture surfaceTexture) {
        this.a = surface;
        this.b = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraImpl.e(this.a, this.b);
    }
}
