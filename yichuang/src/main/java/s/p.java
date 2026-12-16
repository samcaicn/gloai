package s;

import java.util.regex.Pattern;
import javax.annotation.Nullable;
import o.c0;
import o.d0;
import o.g0;
import o.h0;
import o.w;
import o.y;
import o.z;

/* compiled from: RequestBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class p {

    /* renamed from: l, reason: collision with root package name */
    public static final char[] f662l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f663m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final z b;

    @Nullable
    public String c;

    @Nullable
    public z.a d;
    public final g0.a e = new g0.a();

    /* renamed from: f, reason: collision with root package name */
    public final y.a f664f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    public c0 f665g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f666h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    public d0.a f667i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public w.a f668j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    public h0 f669k;

    /* compiled from: RequestBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a extends h0 {
        public final h0 a;
        public final c0 b;

        public a(h0 h0Var, c0 c0Var) {
            this.a = h0Var;
            this.b = c0Var;
        }

        @Override // o.h0
        public long a() {
            return this.a.a();
        }

        @Override // o.h0
        public c0 b() {
            return this.b;
        }

        @Override // o.h0
        public void j(p.d dVar) {
            this.a.j(dVar);
        }
    }

    public p(String str, z zVar, @Nullable String str2, @Nullable y yVar, @Nullable c0 c0Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = zVar;
        this.c = str2;
        this.f665g = c0Var;
        this.f666h = z;
        if (yVar != null) {
            this.f664f = yVar.f();
        } else {
            this.f664f = new y.a();
        }
        if (z2) {
            this.f668j = new w.a();
        } else if (z3) {
            d0.a aVar = new d0.a();
            this.f667i = aVar;
            aVar.f(d0.f212f);
        }
    }

    public static String i(String str, boolean z) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z || (codePointAt != 47 && codePointAt != 37))) {
                i2 += Character.charCount(codePointAt);
            } else {
                p.c cVar = new p.c();
                cVar.w0(str, 0, i2);
                j(cVar, str, i2, length, z);
                return cVar.b0();
            }
        }
        return str;
    }

    public static void j(p.c cVar, String str, int i2, int i3, boolean z) {
        p.c cVar2 = null;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z || (codePointAt != 47 && codePointAt != 37))) {
                    cVar.x0(codePointAt);
                } else {
                    if (cVar2 == null) {
                        cVar2 = new p.c();
                    }
                    cVar2.x0(codePointAt);
                    while (!cVar2.m()) {
                        int readByte = cVar2.readByte() & 255;
                        cVar.l0(37);
                        char[] cArr = f662l;
                        cVar.l0(cArr[(readByte >> 4) & 15]);
                        cVar.l0(cArr[readByte & 15]);
                    }
                }
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    public void a(String str, String str2, boolean z) {
        if (z) {
            this.f668j.b(str, str2);
        } else {
            this.f668j.a(str, str2);
        }
    }

    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f665g = c0.c(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        }
        this.f664f.a(str, str2);
    }

    public void c(y yVar) {
        this.f664f.b(yVar);
    }

    public void d(y yVar, h0 h0Var) {
        this.f667i.c(yVar, h0Var);
    }

    public void e(d0.b bVar) {
        this.f667i.d(bVar);
    }

    public void f(String str, String str2, boolean z) {
        if (this.c != null) {
            String i2 = i(str2, z);
            String replace = this.c.replace("{" + str + "}", i2);
            if (!f663m.matcher(replace).matches()) {
                this.c = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    public void g(String str, @Nullable String str2, boolean z) {
        String str3 = this.c;
        if (str3 != null) {
            z.a q2 = this.b.q(str3);
            this.d = q2;
            if (q2 != null) {
                this.c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
            }
        }
        if (z) {
            this.d.a(str, str2);
        } else {
            this.d.b(str, str2);
        }
    }

    public <T> void h(Class<T> cls, @Nullable T t2) {
        this.e.j(cls, t2);
    }

    public g0.a k() {
        z C;
        z.a aVar = this.d;
        if (aVar != null) {
            C = aVar.c();
        } else {
            C = this.b.C(this.c);
            if (C == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
            }
        }
        h0 h0Var = this.f669k;
        if (h0Var == null) {
            w.a aVar2 = this.f668j;
            if (aVar2 != null) {
                h0Var = aVar2.c();
            } else {
                d0.a aVar3 = this.f667i;
                if (aVar3 != null) {
                    h0Var = aVar3.e();
                } else if (this.f666h) {
                    h0Var = h0.f(null, new byte[0]);
                }
            }
        }
        c0 c0Var = this.f665g;
        if (c0Var != null) {
            if (h0Var != null) {
                h0Var = new a(h0Var, c0Var);
            } else {
                this.f664f.a("Content-Type", c0Var.toString());
            }
        }
        g0.a aVar4 = this.e;
        aVar4.l(C);
        aVar4.f(this.f664f.f());
        aVar4.g(this.a, h0Var);
        return aVar4;
    }

    public void l(h0 h0Var) {
        this.f669k = h0Var;
    }

    public void m(Object obj) {
        this.c = obj.toString();
    }
}
