package q.b.f;

import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.select.Selector;
import q.b.f.c_;
import q.b.f.d_;
import q.b.f.j_;

/* compiled from: QueryParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class i {
    public static final char[] d = {StringUtil.COMMA, '>', '+', '~', ' '};
    public static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f591f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f592g = Pattern.compile("([+-])?(\\d+)");
    public final q.b.e.g a;
    public final String b;
    public final List<d> c = new ArrayList();

    public i(String str) {
        q.b.b.e.h(str);
        String trim = str.trim();
        this.b = trim;
        this.a = new q.b.e.g(trim);
    }

    public static d v(String str) {
        try {
            return new i(str).u();
        } catch (IllegalArgumentException e2) {
            throw new Selector.SelectorParseException(e2.getMessage());
        }
    }

    public final void a() {
        this.c.add(new d.a());
    }

    public final void b() {
        q.b.e.g gVar = new q.b.e.g(this.a.a('[', ']'));
        String i2 = gVar.i(e);
        q.b.b.e.h(i2);
        gVar.j();
        if (gVar.k()) {
            if (i2.startsWith("^")) {
                this.c.add(new d.C0045d(i2.substring(1)));
                return;
            } else {
                this.c.add(new d.b(i2));
                return;
            }
        }
        if (gVar.l("=")) {
            this.c.add(new d.e(i2, gVar.s()));
            return;
        }
        if (gVar.l("!=")) {
            this.c.add(new d.i(i2, gVar.s()));
            return;
        }
        if (gVar.l("^=")) {
            this.c.add(new d.j(i2, gVar.s()));
            return;
        }
        if (gVar.l("$=")) {
            this.c.add(new d.g(i2, gVar.s()));
        } else if (gVar.l("*=")) {
            this.c.add(new d.f(i2, gVar.s()));
        } else {
            if (gVar.l("~=")) {
                this.c.add(new d.h(i2, Pattern.compile(gVar.s())));
                return;
            }
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", new Object[]{this.b, gVar.s()});
        }
    }

    public final void c() {
        String e2 = this.a.e();
        q.b.b.e.h(e2);
        this.c.add(new d.k(e2.trim()));
    }

    public final void d() {
        String e2 = this.a.e();
        q.b.b.e.h(e2);
        this.c.add(new d.r(e2));
    }

    public final void e() {
        String b = q.b.c.b.b(this.a.f());
        q.b.b.e.h(b);
        if (b.startsWith("*|")) {
            this.c.add(new c.b(new d.n0(b.substring(2)), new d.o0(b.replace("*|", ":"))));
        } else {
            if (b.contains("|")) {
                b = b.replace("|", ":");
            }
            this.c.add(new d.n0(b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(char r11) {
        /*
            r10 = this;
            q.b.e.g r0 = r10.a
            r0.j()
            java.lang.String r0 = r10.h()
            q.b.f.d r0 = v(r0)
            java.util.List<q.b.f.d> r1 = r10.c
            int r1 = r1.size()
            r2 = 44
            r3 = 1
            r4 = 0
            if (r1 != r3) goto L33
            java.util.List<q.b.f.d> r1 = r10.c
            java.lang.Object r1 = r1.get(r4)
            q.b.f.d r1 = (q.b.f.d) r1
            boolean r5 = r1 instanceof q.b.f.c_.b
            if (r5 == 0) goto L3a
            if (r11 == r2) goto L3a
            r5 = r1
            q.b.f.c$b r5 = (q.b.f.c_.b) r5
            q.b.f.d r5 = r5.c()
            r6 = 1
            r9 = r5
            r5 = r1
            r1 = r9
            goto L3c
        L33:
            q.b.f.c$a r1 = new q.b.f.c$a
            java.util.List<q.b.f.d> r5 = r10.c
            r1.<init>(r5)
        L3a:
            r5 = r1
            r6 = 0
        L3c:
            java.util.List<q.b.f.d> r7 = r10.c
            r7.clear()
            r7 = 32
            r8 = 2
            if (r11 == r7) goto Lab
            r7 = 62
            if (r11 == r7) goto L9a
            r7 = 126(0x7e, float:1.77E-43)
            if (r11 == r7) goto L89
            r7 = 43
            if (r11 == r7) goto L78
            if (r11 != r2) goto L68
            boolean r11 = r1 instanceof q.b.f.c_.b
            if (r11 == 0) goto L5b
            q.b.f.c$b r1 = (q.b.f.c_.b) r1
            goto L64
        L5b:
            q.b.f.c$b r11 = new q.b.f.c$b
            r11.<init>()
            r11.e(r1)
            r1 = r11
        L64:
            r1.e(r0)
            goto Lbc
        L68:
            org.jsoup.select.Selector$SelectorParseException r0 = new org.jsoup.select.Selector$SelectorParseException
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.Character r11 = java.lang.Character.valueOf(r11)
            r1[r4] = r11
            java.lang.String r11 = "Unknown combinator '%s'"
            r0.<init>(r11, r1)
            throw r0
        L78:
            q.b.f.c$a r11 = new q.b.f.c$a
            q.b.f.d[] r2 = new q.b.f.d[r8]
            q.b.f.j$c r7 = new q.b.f.j$c
            r7.<init>(r1)
            r2[r4] = r7
            r2[r3] = r0
            r11.<init>(r2)
            goto Lbb
        L89:
            q.b.f.c$a r11 = new q.b.f.c$a
            q.b.f.d[] r2 = new q.b.f.d[r8]
            q.b.f.j$f r7 = new q.b.f.j$f
            r7.<init>(r1)
            r2[r4] = r7
            r2[r3] = r0
            r11.<init>(r2)
            goto Lbb
        L9a:
            q.b.f.c$a r11 = new q.b.f.c$a
            q.b.f.d[] r2 = new q.b.f.d[r8]
            q.b.f.j$b r7 = new q.b.f.j$b
            r7.<init>(r1)
            r2[r4] = r7
            r2[r3] = r0
            r11.<init>(r2)
            goto Lbb
        Lab:
            q.b.f.c$a r11 = new q.b.f.c$a
            q.b.f.d[] r2 = new q.b.f.d[r8]
            q.b.f.j$e r7 = new q.b.f.j$e
            r7.<init>(r1)
            r2[r4] = r7
            r2[r3] = r0
            r11.<init>(r2)
        Lbb:
            r1 = r11
        Lbc:
            if (r6 == 0) goto Lc5
            r11 = r5
            q.b.f.c$b r11 = (q.b.f.c_.b) r11
            r11.b(r1)
            goto Lc6
        Lc5:
            r5 = r1
        Lc6:
            java.util.List<q.b.f.d> r11 = r10.c
            r11.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.f.i_.f(char):void");
    }

    public final int g() {
        String trim = this.a.b(")").trim();
        q.b.b.e.e(q.b.c.c.h(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    public final String h() {
        StringBuilder b = q.b.c.c.b();
        while (!this.a.k()) {
            if (this.a.m("(")) {
                b.append("(");
                b.append(this.a.a('(', ')'));
                b.append(")");
            } else if (this.a.m("[")) {
                b.append("[");
                b.append(this.a.a('[', ']'));
                b.append("]");
            } else if (this.a.n(d)) {
                if (b.length() > 0) {
                    break;
                }
                this.a.c();
            } else {
                b.append(this.a.c());
            }
        }
        return q.b.c.c.n(b);
    }

    public final void i(boolean z) {
        d nVar;
        String str = z ? ":containsOwn" : ":contains";
        this.a.d(str);
        String u = q.b.e.g.u(this.a.a('(', ')'));
        q.b.b.e.i(u, str + "(text) query must not be empty");
        List<d> list = this.c;
        if (z) {
            nVar = new d.m(u);
        } else {
            nVar = new d.n(u);
        }
        list.add(nVar);
    }

    public final void j() {
        this.a.d(":containsData");
        String u = q.b.e.g.u(this.a.a('(', ')'));
        q.b.b.e.i(u, ":containsData(text) query must not be empty");
        this.c.add(new d.l(u));
    }

    public final void k(boolean z) {
        d pVar;
        String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        this.a.d(str);
        String u = q.b.e.g.u(this.a.a('(', ')'));
        q.b.b.e.i(u, str + "(text) query must not be empty");
        List<d> list = this.c;
        if (z) {
            pVar = new d.o(u);
        } else {
            pVar = new d.p(u);
        }
        list.add(pVar);
    }

    public final void l(boolean z, boolean z2) {
        String b = q.b.c.b.b(this.a.b(")"));
        Matcher matcher = f591f.matcher(b);
        Matcher matcher2 = f592g.matcher(b);
        int i2 = 2;
        if ("odd".equals(b)) {
            r5 = 1;
        } else if (!"even".equals(b)) {
            if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                r5 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i2 = parseInt;
            } else if (matcher2.matches()) {
                r5 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i2 = 0;
            } else {
                throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", new Object[]{b});
            }
        }
        if (z2) {
            if (z) {
                this.c.add(new d.d0(i2, r5));
                return;
            } else {
                this.c.add(new d.e0(i2, r5));
                return;
            }
        }
        if (z) {
            this.c.add(new d.c0(i2, r5));
        } else {
            this.c.add(new d.b0(i2, r5));
        }
    }

    public final void m() {
        if (this.a.l("#")) {
            d();
            return;
        }
        if (this.a.l(DefaultDnsRecordDecoder.ROOT)) {
            c();
            return;
        }
        if (!this.a.r() && !this.a.m("*|")) {
            if (this.a.m("[")) {
                b();
                return;
            }
            if (this.a.l(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)) {
                a();
                return;
            }
            if (this.a.l(":lt(")) {
                q();
                return;
            }
            if (this.a.l(":gt(")) {
                p();
                return;
            }
            if (this.a.l(":eq(")) {
                o();
                return;
            }
            if (this.a.m(":has(")) {
                n();
                return;
            }
            if (this.a.m(":contains(")) {
                i(false);
                return;
            }
            if (this.a.m(":containsOwn(")) {
                i(true);
                return;
            }
            if (this.a.m(":containsWholeText(")) {
                k(false);
                return;
            }
            if (this.a.m(":containsWholeOwnText(")) {
                k(true);
                return;
            }
            if (this.a.m(":containsData(")) {
                j();
                return;
            }
            if (this.a.m(":matches(")) {
                r(false);
                return;
            }
            if (this.a.m(":matchesOwn(")) {
                r(true);
                return;
            }
            if (this.a.m(":matchesWholeText(")) {
                s(false);
                return;
            }
            if (this.a.m(":matchesWholeOwnText(")) {
                s(true);
                return;
            }
            if (this.a.m(":not(")) {
                t();
                return;
            }
            if (this.a.l(":nth-child(")) {
                l(false, false);
                return;
            }
            if (this.a.l(":nth-last-child(")) {
                l(true, false);
                return;
            }
            if (this.a.l(":nth-of-type(")) {
                l(false, true);
                return;
            }
            if (this.a.l(":nth-last-of-type(")) {
                l(true, true);
                return;
            }
            if (this.a.l(":first-child")) {
                this.c.add(new d.x());
                return;
            }
            if (this.a.l(":last-child")) {
                this.c.add(new d.z());
                return;
            }
            if (this.a.l(":first-of-type")) {
                this.c.add(new d.y());
                return;
            }
            if (this.a.l(":last-of-type")) {
                this.c.add(new d.a0());
                return;
            }
            if (this.a.l(":only-child")) {
                this.c.add(new d.f0());
                return;
            }
            if (this.a.l(":only-of-type")) {
                this.c.add(new d.g0());
                return;
            }
            if (this.a.l(":empty")) {
                this.c.add(new d.w());
                return;
            } else if (this.a.l(":root")) {
                this.c.add(new d.h0());
                return;
            } else {
                if (this.a.l(":matchText")) {
                    this.c.add(new d.i0());
                    return;
                }
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", new Object[]{this.b, this.a.s()});
            }
        }
        e();
    }

    public final void n() {
        this.a.d(":has");
        String a = this.a.a('(', ')');
        q.b.b.e.i(a, ":has(selector) sub-select must not be empty");
        this.c.add(new j.a(v(a)));
    }

    public final void o() {
        this.c.add(new d.s(g()));
    }

    public final void p() {
        this.c.add(new d.u(g()));
    }

    public final void q() {
        this.c.add(new d.v(g()));
    }

    public final void r(boolean z) {
        d j0Var;
        String str = z ? ":matchesOwn" : ":matches";
        this.a.d(str);
        String a = this.a.a('(', ')');
        q.b.b.e.i(a, str + "(regex) query must not be empty");
        List<d> list = this.c;
        if (z) {
            j0Var = new d.k0(Pattern.compile(a));
        } else {
            j0Var = new d.j0(Pattern.compile(a));
        }
        list.add(j0Var);
    }

    public final void s(boolean z) {
        d m0Var;
        String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        this.a.d(str);
        String a = this.a.a('(', ')');
        q.b.b.e.i(a, str + "(regex) query must not be empty");
        List<d> list = this.c;
        if (z) {
            m0Var = new d.l0(Pattern.compile(a));
        } else {
            m0Var = new d.m0(Pattern.compile(a));
        }
        list.add(m0Var);
    }

    public final void t() {
        this.a.d(":not");
        String a = this.a.a('(', ')');
        q.b.b.e.i(a, ":not(selector) subselect must not be empty");
        this.c.add(new j.d(v(a)));
    }

    public String toString() {
        return this.b;
    }

    public d u() {
        this.a.j();
        if (this.a.n(d)) {
            this.c.add(new j.g());
            f(this.a.c());
        } else {
            m();
        }
        while (!this.a.k()) {
            boolean j2 = this.a.j();
            if (this.a.n(d)) {
                f(this.a.c());
            } else if (j2) {
                f(' ');
            } else {
                m();
            }
        }
        if (this.c.size() == 1) {
            return this.c.get(0);
        }
        return new c.a(this.c);
    }
}
