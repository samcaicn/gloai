package f.a.c;

import android.graphics.SurfaceTexture;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v1 implements Runnable {
    public /* synthetic */ SurfaceTexture a;
    public /* synthetic */ r b;

    public v1(r rVar, SurfaceTexture surfaceTexture) {
        this.b = rVar;
        this.a = surfaceTexture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        List list2;
        List list3;
        list = this.b.A;
        for (int size = list.size() - 1; size >= 0; size--) {
            list2 = this.b.A;
            y1 y1Var = (y1) list2.get(size);
            if (y1Var.g(this.a)) {
                List<o> list4 = y1Var.g;
                if (list4 != null) {
                    list4.clear();
                }
                y1Var.a();
                if (y1Var.f601c != null) {
                    y1Var.f601c = null;
                }
                list3 = this.b.A;
                list3.remove(y1Var);
            }
        }
    }
}
