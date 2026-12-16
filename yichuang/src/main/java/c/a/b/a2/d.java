package c.a.b.a2;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraRepository;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ CameraRepository a;
    public final /* synthetic */ CameraInternal b;

    public /* synthetic */ d(CameraRepository cameraRepository, CameraInternal cameraInternal) {
        this.a = cameraRepository;
        this.b = cameraInternal;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b);
    }
}
