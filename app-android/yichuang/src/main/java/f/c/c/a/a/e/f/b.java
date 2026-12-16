package f.c.c.a.a.e.f;

import android.content.Context;
import f.c.c.a.a.e.d;
import f.c.c.a.a.e.e.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements a {
    public static a a;
    public static f.c.c.a.a.e.a b;

    public static a b(Context context, String str) {
        if (context == null) {
            return null;
        }
        if (a == null) {
            b = d.a(context, str);
            a = new b();
        }
        return a;
    }

    @Override // f.c.c.a.a.e.f.a
    public c a(f.c.c.a.a.e.e.d dVar) {
        return f.c.c.a.a.e.e.b.a(b.a(f.c.c.a.a.e.e.b.b(dVar)));
    }

    @Override // f.c.c.a.a.e.f.a
    public boolean a(String str) {
        return b.a(str);
    }
}
