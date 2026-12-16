package f.m.c.p.r.g.e;

import com.google.zxing.FormatException;
import com.google.zxing.oned.rss.expanded.decoders.CurrentParsingState;

/* compiled from: GeneralAppIdDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class r {
    public final f.m.c.k.a a;
    public final CurrentParsingState b = new CurrentParsingState();
    public final StringBuilder c = new StringBuilder();

    public r(f.m.c.k.a aVar) {
        this.a = aVar;
    }

    public static int g(f.m.c.k.a aVar, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (aVar.h(i + i4)) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public String a(StringBuilder sb, int i) {
        String str = null;
        while (true) {
            n c = c(i, str);
            String a = q.a(c.b());
            if (a != null) {
                sb.append(a);
            }
            String valueOf = c.d() ? String.valueOf(c.c()) : null;
            if (i != c.a()) {
                i = c.a();
                str = valueOf;
            } else {
                return sb.toString();
            }
        }
    }

    public final m b(int i) {
        char c;
        int f2 = f(i, 5);
        if (f2 == 15) {
            return new m(i + 5, '$');
        }
        if (f2 >= 5 && f2 < 15) {
            return new m(i + 5, (char) ((f2 + 48) - 5));
        }
        int f3 = f(i, 6);
        if (f3 >= 32 && f3 < 58) {
            return new m(i + 6, (char) (f3 + 33));
        }
        switch (f3) {
            case 58:
                c = '*';
                break;
            case 59:
                c = ',';
                break;
            case 60:
                c = '-';
                break;
            case 61:
                c = '.';
                break;
            case 62:
                c = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: " + f3);
        }
        return new m(i + 6, c);
    }

    public n c(int i, String str) {
        this.c.setLength(0);
        if (str != null) {
            this.c.append(str);
        }
        this.b.h(i);
        n o = o();
        if (o != null && o.d()) {
            return new n(this.b.a(), this.c.toString(), o.c());
        }
        return new n(this.b.a(), this.c.toString());
    }

    public final m d(int i) {
        char c;
        int f2 = f(i, 5);
        if (f2 == 15) {
            return new m(i + 5, '$');
        }
        if (f2 >= 5 && f2 < 15) {
            return new m(i + 5, (char) ((f2 + 48) - 5));
        }
        int f3 = f(i, 7);
        if (f3 >= 64 && f3 < 90) {
            return new m(i + 7, (char) (f3 + 1));
        }
        if (f3 >= 90 && f3 < 116) {
            return new m(i + 7, (char) (f3 + 7));
        }
        switch (f(i, 8)) {
            case 232:
                c = '!';
                break;
            case 233:
                c = '\"';
                break;
            case 234:
                c = '%';
                break;
            case 235:
                c = '&';
                break;
            case 236:
                c = '\'';
                break;
            case 237:
                c = '(';
                break;
            case 238:
                c = ')';
                break;
            case 239:
                c = '*';
                break;
            case 240:
                c = '+';
                break;
            case 241:
                c = ',';
                break;
            case 242:
                c = '-';
                break;
            case 243:
                c = '.';
                break;
            case 244:
                c = '/';
                break;
            case 245:
                c = ':';
                break;
            case 246:
                c = ';';
                break;
            case 247:
                c = '<';
                break;
            case 248:
                c = '=';
                break;
            case 249:
                c = '>';
                break;
            case 250:
                c = '?';
                break;
            case 251:
                c = '_';
                break;
            case 252:
                c = ' ';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        return new m(i + 8, c);
    }

    public final o e(int i) {
        int i2 = i + 7;
        if (i2 > this.a.l()) {
            int f2 = f(i, 4);
            if (f2 == 0) {
                return new o(this.a.l(), 10, 10);
            }
            return new o(this.a.l(), f2 - 1, 10);
        }
        int f3 = f(i, 7) - 8;
        return new o(i2, f3 / 11, f3 % 11);
    }

    public int f(int i, int i2) {
        return g(this.a, i, i2);
    }

    public final boolean h(int i) {
        int i2 = i + 3;
        if (i2 > this.a.l()) {
            return false;
        }
        while (i < i2) {
            if (this.a.h(i)) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final boolean i(int i) {
        int i2;
        if (i + 1 > this.a.l()) {
            return false;
        }
        for (int i3 = 0; i3 < 5 && (i2 = i3 + i) < this.a.l(); i3++) {
            if (i3 == 2) {
                if (!this.a.h(i + 2)) {
                    return false;
                }
            } else if (this.a.h(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(int i) {
        int i2;
        if (i + 1 > this.a.l()) {
            return false;
        }
        for (int i3 = 0; i3 < 4 && (i2 = i3 + i) < this.a.l(); i3++) {
            if (this.a.h(i2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(int i) {
        int f2;
        if (i + 5 > this.a.l()) {
            return false;
        }
        int f3 = f(i, 5);
        if (f3 < 5 || f3 >= 16) {
            return i + 6 <= this.a.l() && (f2 = f(i, 6)) >= 16 && f2 < 63;
        }
        return true;
    }

    public final boolean l(int i) {
        int f2;
        if (i + 5 > this.a.l()) {
            return false;
        }
        int f3 = f(i, 5);
        if (f3 >= 5 && f3 < 16) {
            return true;
        }
        if (i + 7 > this.a.l()) {
            return false;
        }
        int f4 = f(i, 7);
        if (f4 < 64 || f4 >= 116) {
            return i + 8 <= this.a.l() && (f2 = f(i, 8)) >= 232 && f2 < 253;
        }
        return true;
    }

    public final boolean m(int i) {
        if (i + 7 > this.a.l()) {
            return i + 4 <= this.a.l();
        }
        int i2 = i;
        while (true) {
            int i3 = i + 3;
            if (i2 < i3) {
                if (this.a.h(i2)) {
                    return true;
                }
                i2++;
            } else {
                return this.a.h(i3);
            }
        }
    }

    public final l n() {
        while (k(this.b.a())) {
            m b = b(this.b.a());
            this.b.h(b.a());
            if (b.c()) {
                return new l(new n(this.b.a(), this.c.toString()), true);
            }
            this.c.append(b.b());
        }
        if (h(this.b.a())) {
            this.b.b(3);
            this.b.g();
        } else if (i(this.b.a())) {
            if (this.b.a() + 5 < this.a.l()) {
                this.b.b(5);
            } else {
                this.b.h(this.a.l());
            }
            this.b.f();
        }
        return new l(false);
    }

    public final n o() {
        l q;
        boolean b;
        do {
            int a = this.b.a();
            if (this.b.c()) {
                q = n();
                b = q.b();
            } else if (this.b.d()) {
                q = p();
                b = q.b();
            } else {
                q = q();
                b = q.b();
            }
            if (!(a != this.b.a()) && !b) {
                break;
            }
        } while (!b);
        return q.a();
    }

    public final l p() {
        while (l(this.b.a())) {
            m d = d(this.b.a());
            this.b.h(d.a());
            if (d.c()) {
                return new l(new n(this.b.a(), this.c.toString()), true);
            }
            this.c.append(d.b());
        }
        if (h(this.b.a())) {
            this.b.b(3);
            this.b.g();
        } else if (i(this.b.a())) {
            if (this.b.a() + 5 < this.a.l()) {
                this.b.b(5);
            } else {
                this.b.h(this.a.l());
            }
            this.b.e();
        }
        return new l(false);
    }

    public final l q() {
        n nVar;
        while (m(this.b.a())) {
            o e = e(this.b.a());
            this.b.h(e.a());
            if (e.d()) {
                if (e.e()) {
                    nVar = new n(this.b.a(), this.c.toString());
                } else {
                    nVar = new n(this.b.a(), this.c.toString(), e.c());
                }
                return new l(nVar, true);
            }
            this.c.append(e.b());
            if (e.e()) {
                return new l(new n(this.b.a(), this.c.toString()), true);
            }
            this.c.append(e.c());
        }
        if (j(this.b.a())) {
            this.b.e();
            this.b.b(4);
        }
        return new l(false);
    }
}
