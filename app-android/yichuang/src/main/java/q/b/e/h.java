package q.b.e;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import javax.annotation.Nullable;
import jxl.biff.BaseCompoundFile;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Token;
import org.jsoup.parser.TokeniserState;

/* compiled from: Tokeniser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h {
    public static final char[] u;
    public static final int[] v;
    public final q.b.e.a a;
    public final ParseErrorList b;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    public String f578o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    public String f579p;

    /* renamed from: q, reason: collision with root package name */
    public int f580q;
    public TokeniserState c = TokeniserState.Data;

    @Nullable
    public Token d = null;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public String f569f = null;

    /* renamed from: g, reason: collision with root package name */
    public final StringBuilder f570g = new StringBuilder(1024);

    /* renamed from: h, reason: collision with root package name */
    public StringBuilder f571h = new StringBuilder(1024);

    /* renamed from: i, reason: collision with root package name */
    public Token.h f572i = new Token.h();

    /* renamed from: j, reason: collision with root package name */
    public Token.g f573j = new Token.g();

    /* renamed from: k, reason: collision with root package name */
    public Token.i f574k = this.f572i;

    /* renamed from: l, reason: collision with root package name */
    public Token.c f575l = new Token.c();

    /* renamed from: m, reason: collision with root package name */
    public Token.e f576m = new Token.e();

    /* renamed from: n, reason: collision with root package name */
    public Token.d f577n = new Token.d();

    /* renamed from: r, reason: collision with root package name */
    public int f581r = -1;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f582s = new int[1];

    /* renamed from: t, reason: collision with root package name */
    public final int[] f583t = new int[2];

    /* compiled from: Tokeniser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TokeniserState.values().length];
            a = iArr;
            try {
                iArr[TokeniserState.TagOpen.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TokeniserState.Data.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        char[] cArr = {'\t', '\n', StringUtil.CARRIAGE_RETURN, '\f', ' ', '<', '&'};
        u = cArr;
        v = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(cArr);
    }

    public h(q.b.e.a aVar, ParseErrorList parseErrorList) {
        this.a = aVar;
        this.b = parseErrorList;
    }

    public void a(TokeniserState tokeniserState) {
        x(tokeniserState);
        this.a.a();
    }

    @Nullable
    public String b() {
        return this.f578o;
    }

    public String c() {
        if (this.f579p == null) {
            this.f579p = "</" + this.f578o;
        }
        return this.f579p;
    }

    public final void d(String str, Object... objArr) {
        if (this.b.canAddError()) {
            this.b.add(new c(this.a, String.format("Invalid character reference: " + str, objArr)));
        }
    }

    @Nullable
    public int[] e(@Nullable Character ch, boolean z) {
        int i2;
        if (this.a.x()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.a.v()) || this.a.J(u)) {
            return null;
        }
        int[] iArr = this.f582s;
        this.a.D();
        if (this.a.E("#")) {
            boolean F = this.a.F("X");
            q.b.e.a aVar = this.a;
            String k2 = F ? aVar.k() : aVar.j();
            if (k2.length() == 0) {
                d("numeric reference with no numerals", new Object[0]);
                this.a.T();
                return null;
            }
            this.a.X();
            if (!this.a.E(";")) {
                d("missing semicolon on [&#%s]", k2);
            }
            try {
                i2 = Integer.valueOf(k2, F ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                i2 = -1;
            }
            if (i2 != -1 && ((i2 < 55296 || i2 > 57343) && i2 <= 1114111)) {
                if (i2 >= 128) {
                    int[] iArr2 = v;
                    if (i2 < iArr2.length + BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) {
                        d("character [%s] is not a valid unicode code point", Integer.valueOf(i2));
                        i2 = iArr2[i2 - 128];
                    }
                }
                iArr[0] = i2;
            } else {
                d("character [%s] outside of valid range", Integer.valueOf(i2));
                iArr[0] = 65533;
            }
            return iArr;
        }
        String m2 = this.a.m();
        boolean G = this.a.G(';');
        if (!(Entities.f(m2) || (Entities.g(m2) && G))) {
            this.a.T();
            if (G) {
                d("invalid named reference [%s]", m2);
            }
            return null;
        }
        if (z && (this.a.N() || this.a.L() || this.a.I('=', '-', '_'))) {
            this.a.T();
            return null;
        }
        this.a.X();
        if (!this.a.E(";")) {
            d("missing semicolon on [&%s]", m2);
        }
        int d = Entities.d(m2, this.f583t);
        if (d == 1) {
            iArr[0] = this.f583t[0];
            return iArr;
        }
        if (d == 2) {
            return this.f583t;
        }
        q.b.b.e.a("Unexpected characters returned for " + m2);
        throw null;
    }

    public void f() {
        this.f577n.p();
        this.f577n.f = true;
    }

    public void g() {
        this.f577n.p();
    }

    public void h() {
        this.f576m.p();
    }

    public Token.i i(boolean z) {
        Token.h hVar;
        if (z) {
            hVar = this.f572i;
            hVar.L();
        } else {
            hVar = this.f573j;
            hVar.L();
        }
        this.f574k = hVar;
        return hVar;
    }

    public void j() {
        Token.q(this.f571h);
    }

    public void k(char c) {
        if (this.f569f == null) {
            this.f569f = String.valueOf(c);
        } else {
            if (this.f570g.length() == 0) {
                this.f570g.append(this.f569f);
            }
            this.f570g.append(c);
        }
        this.f575l.s(this.f581r);
        this.f575l.h(this.a.Q());
    }

    public void l(String str) {
        if (this.f569f == null) {
            this.f569f = str;
        } else {
            if (this.f570g.length() == 0) {
                this.f570g.append(this.f569f);
            }
            this.f570g.append(str);
        }
        this.f575l.s(this.f581r);
        this.f575l.h(this.a.Q());
    }

    public void m(StringBuilder sb) {
        if (this.f569f == null) {
            this.f569f = sb.toString();
        } else {
            if (this.f570g.length() == 0) {
                this.f570g.append(this.f569f);
            }
            this.f570g.append((CharSequence) sb);
        }
        this.f575l.s(this.f581r);
        this.f575l.h(this.a.Q());
    }

    public void n(Token token) {
        q.b.b.e.b(this.e);
        this.d = token;
        this.e = true;
        token.s(this.f580q);
        token.h(this.a.Q());
        this.f581r = -1;
        Token.TokenType tokenType = token.a;
        if (tokenType == Token.TokenType.StartTag) {
            this.f578o = ((Token.i) ((Token.h) token)).d;
            this.f579p = null;
        } else if (tokenType == Token.TokenType.EndTag) {
            Token.g gVar = (Token.g) token;
            if (gVar.F()) {
                t("Attributes incorrectly present on end tag [/%s]", gVar.K());
            }
        }
    }

    public void o(int[] iArr) {
        l(new String(iArr, 0, iArr.length));
    }

    public void p() {
        n(this.f577n);
    }

    public void q() {
        n(this.f576m);
    }

    public void r() {
        this.f574k.D();
        n(this.f574k);
    }

    public void s(TokeniserState tokeniserState) {
        if (this.b.canAddError()) {
            this.b.add(new c(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    public void t(String str, Object... objArr) {
        if (this.b.canAddError()) {
            this.b.add(new c(this.a, str, objArr));
        }
    }

    public void u(TokeniserState tokeniserState) {
        if (this.b.canAddError()) {
            ParseErrorList parseErrorList = this.b;
            q.b.e.a aVar = this.a;
            parseErrorList.add(new c(aVar, "Unexpected character '%s' in input state [%s]", Character.valueOf(aVar.v()), tokeniserState));
        }
    }

    public boolean v() {
        return this.f578o != null && this.f574k.H().equalsIgnoreCase(this.f578o);
    }

    public Token w() {
        while (!this.e) {
            this.c.read(this, this.a);
        }
        StringBuilder sb = this.f570g;
        if (sb.length() != 0) {
            String sb2 = sb.toString();
            sb.delete(0, sb.length());
            Token.c cVar = this.f575l;
            cVar.v(sb2);
            this.f569f = null;
            return cVar;
        }
        String str = this.f569f;
        if (str != null) {
            Token.c cVar2 = this.f575l;
            cVar2.v(str);
            this.f569f = null;
            return cVar2;
        }
        this.e = false;
        return this.d;
    }

    public void x(TokeniserState tokeniserState) {
        int i2 = a.a[tokeniserState.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 && this.f581r == -1) {
                this.f581r = this.a.Q();
            }
        } else {
            this.f580q = this.a.Q();
        }
        this.c = tokeniserState;
    }
}
