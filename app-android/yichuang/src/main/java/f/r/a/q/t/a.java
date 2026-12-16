package f.r.a.q.t;

import f.o.b.d;

/* compiled from: FloatSkipDyManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static a b;
    public d a;

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public void b() {
        d dVar = this.a;
        if (dVar != null) {
            dVar.c().setVisibility(8);
        }
    }
}
