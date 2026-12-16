package f.a.c;

import android.graphics.SurfaceTexture;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class f5 implements SurfaceTexture.OnFrameAvailableListener {
    public /* synthetic */ e5 a;

    public f5(e5 e5Var) {
        this.a = e5Var;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        AtomicBoolean atomicBoolean;
        u6 u6Var;
        u6 u6Var2;
        e5.h(this.a);
        atomicBoolean = this.a.y;
        atomicBoolean.set(true);
        u6Var = this.a.m;
        if (u6Var != null) {
            u6Var2 = this.a.m;
            u6Var2.a();
        }
    }
}
