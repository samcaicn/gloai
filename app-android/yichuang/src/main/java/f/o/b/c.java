package f.o.b;

import android.view.View;
import f.o.b.d;

/* compiled from: ViewClickWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c implements View.OnClickListener {
    public final d<?> a;
    public final d.a b;

    public c(d<?> dVar, d.a aVar) {
        this.a = dVar;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.a(this.a, view);
    }
}
