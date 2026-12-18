package glide.u_.a.a.b.d;

import android.graphics.PointF;
import android.view.View;
import glide.u_.a.a.b.c.i;
import glide.u_.a.a.b.e.b;

/* compiled from: SimpleBoundaryDecider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a implements i {
    public PointF a;
    public i b;
    public boolean c = true;

    @Override // glide.u_.a.a.b.c.i
    public boolean a(View view) {
        i iVar = this.b;
        if (iVar != null) {
            return iVar.a(view);
        }
        return b.b(view, this.a);
    }

    @Override // glide.u_.a.a.b.c.i
    public boolean b(View view) {
        i iVar = this.b;
        if (iVar != null) {
            return iVar.b(view);
        }
        return b.a(view, this.a, this.c);
    }
}
