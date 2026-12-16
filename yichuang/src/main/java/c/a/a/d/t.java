package c.a.a.d;

import androidx.camera.camera2.internal.Camera2CameraImpl;
import androidx.camera.core.impl.SessionConfig;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ SessionConfig.ErrorListener a;
    public final /* synthetic */ SessionConfig b;

    public /* synthetic */ t(SessionConfig.ErrorListener errorListener, SessionConfig sessionConfig) {
        this.a = errorListener;
        this.b = sessionConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraImpl.x(this.a, this.b);
    }
}
