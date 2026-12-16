package q.b.e;

import javax.annotation.Nullable;

/* compiled from: ParseSettings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d {
    public static final d c = new d(false, false);
    public static final d d = new d(true, true);
    public final boolean a;
    public final boolean b;

    public d(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static String a(String str) {
        return q.b.c.b.a(str.trim());
    }

    public String b(String str) {
        String trim = str.trim();
        return !this.b ? q.b.c.b.a(trim) : trim;
    }

    @Nullable
    public q.b.d.e c(@Nullable q.b.d.e eVar) {
        if (eVar != null && !this.b) {
            eVar.w();
        }
        return eVar;
    }

    public String d(String str) {
        String trim = str.trim();
        return !this.a ? q.b.c.b.a(trim) : trim;
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        return this.a;
    }
}
