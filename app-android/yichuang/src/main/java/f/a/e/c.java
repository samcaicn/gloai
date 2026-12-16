package f.a.e;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Header.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {
    public static final g.f a = g.f.a(":");
    public static final g.f b = g.f.a(":status");
    public static final g.f c = g.f.a(":method");

    /* renamed from: d, reason: collision with root package name */
    public static final g.f f1446d = g.f.a(":path");

    /* renamed from: e, reason: collision with root package name */
    public static final g.f f1447e = g.f.a(":scheme");

    /* renamed from: f, reason: collision with root package name */
    public static final g.f f1448f = g.f.a(":authority");

    /* renamed from: g, reason: collision with root package name */
    public final g.f f1449g;
    public final g.f h;
    final int i;

    public c(String str, String str2) {
        this(g.f.a(str), g.f.a(str2));
    }

    public c(g.f fVar, String str) {
        this(fVar, g.f.a(str));
    }

    public c(g.f fVar, g.f fVar2) {
        this.f1449g = fVar;
        this.h = fVar2;
        this.i = fVar.g() + 32 + fVar2.g();
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, c.class)) {
            return false;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite");
        return this.f1449g.equals(cVar.f1449g) && this.h.equals(cVar.h);
    }

    public int hashCode() {
        return ((527 + this.f1449g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return f.a.c.a("%s: %s", this.f1449g.a(), this.h.a());
    }
}
