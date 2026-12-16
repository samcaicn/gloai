package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ Camera2CameraControlImpl a;
    public final /* synthetic */ List b;

    public /* synthetic */ o(Camera2CameraControlImpl camera2CameraControlImpl, List list) {
        this.a = camera2CameraControlImpl;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l(this.b);
    }
}
