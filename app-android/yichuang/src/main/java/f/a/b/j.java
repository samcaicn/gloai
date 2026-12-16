package f.a.b;

import android.graphics.Bitmap;
import f.a.c.i1;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j implements Runnable {
    public /* synthetic */ f a;

    public j(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        bitmap = this.a.p;
        if (bitmap != null) {
            bitmap2 = this.a.p;
            if (bitmap2.isRecycled()) {
                return;
            }
            i1.n(33990);
            f fVar = this.a;
            bitmap3 = fVar.p;
            fVar.m = g.a(bitmap3, this.a.m, false);
        }
    }
}
