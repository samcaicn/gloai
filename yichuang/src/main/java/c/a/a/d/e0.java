package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraImpl;
import java.util.Collection;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ Camera2CameraImpl a;
    public final /* synthetic */ Collection b;

    public /* synthetic */ e0(Camera2CameraImpl camera2CameraImpl, Collection collection) {
        this.a = camera2CameraImpl;
        this.b = collection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c(this.b);
    }
}
