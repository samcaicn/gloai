package f.a.c;

import android.graphics.SurfaceTexture;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class t1 implements Runnable {
    public /* synthetic */ SurfaceTexture a;
    public /* synthetic */ List b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ r f569c;

    public t1(r rVar, SurfaceTexture surfaceTexture, List list) {
        this.f569c = rVar;
        this.a = surfaceTexture;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<y1> list;
        list = this.f569c.A;
        for (y1 y1Var : list) {
            if (y1Var.g(this.a)) {
                List list2 = this.b;
                y1Var.g.clear();
                y1Var.g.addAll(list2);
            }
        }
    }
}
