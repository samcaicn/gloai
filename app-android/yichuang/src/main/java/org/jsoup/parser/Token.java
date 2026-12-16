package org.jsoup.parser;

import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public abstract class Token {
    public TokenType a;
    public int b;
    public int c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class b extends c {
        public b(String str) {
            v(str);
        }

        @Override // org.jsoup.parser.Token.c
        public String toString() {
            return "<![CDATA[" + w() + "]]>";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class c extends Token implements Cloneable {
        public String d;

        public c() {
            super();
            this.a = TokenType.Character;
        }

        @Override // org.jsoup.parser.Token
        public Token p() {
            super.p();
            this.d = null;
            return this;
        }

        public String toString() {
            return w();
        }

        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        public c v(String str) {
            this.d = str;
            return this;
        }

        public String w() {
            return this.d;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class d extends Token {
        public final StringBuilder d;
        public String e;
        public boolean f;

        public d() {
            super();
            this.d = new StringBuilder();
            this.f = false;
            this.a = TokenType.Comment;
        }

        @Override // org.jsoup.parser.Token
        public Token p() {
            super.p();
            Token.q(this.d);
            this.e = null;
            this.f = false;
            return this;
        }

        public String toString() {
            return "<!--" + x() + "-->";
        }

        public final d u(char c) {
            w();
            this.d.append(c);
            return this;
        }

        public final d v(String str) {
            w();
            if (this.d.length() == 0) {
                this.e = str;
            } else {
                this.d.append(str);
            }
            return this;
        }

        public final void w() {
            String str = this.e;
            if (str != null) {
                this.d.append(str);
                this.e = null;
            }
        }

        public String x() {
            String str = this.e;
            return str != null ? str : this.d.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class e extends Token {
        public final StringBuilder d;
        public String e;
        public final StringBuilder f;
        public final StringBuilder g;
        public boolean h;

        public e() {
            super();
            this.d = new StringBuilder();
            this.e = null;
            this.f = new StringBuilder();
            this.g = new StringBuilder();
            this.h = false;
            this.a = TokenType.Doctype;
        }

        @Override // org.jsoup.parser.Token
        public Token p() {
            super.p();
            Token.q(this.d);
            this.e = null;
            Token.q(this.f);
            Token.q(this.g);
            this.h = false;
            return this;
        }

        public String toString() {
            return "<!doctype " + u() + ">";
        }

        public String u() {
            return this.d.toString();
        }

        public String v() {
            return this.e;
        }

        public String w() {
            return this.f.toString();
        }

        public String x() {
            return this.g.toString();
        }

        public boolean y() {
            return this.h;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class f extends Token {
        public f() {
            super();
            this.a = TokenType.EOF;
        }

        @Override // org.jsoup.parser.Token
        public Token p() {
            super.p();
            return this;
        }

        public String toString() {
            return "";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class g extends i {
        public g() {
            this.a = TokenType.EndTag;
        }

        public String toString() {
            return "</" + N() + ">";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class h extends i {
        public h() {
            this.a = TokenType.StartTag;
        }

        @Override // org.jsoup.parser.Token.i
        /* renamed from: L */
        public i p() {
            super.p();
            this.n = null;
            return this;
        }

        public h O(String str, q.b.d.e eVar) {
            this.d = str;
            this.n = eVar;
            this.e = q.b.e.d.a(str);
            return this;
        }

        @Override // org.jsoup.parser.Token.i, org.jsoup.parser.Token
        public /* bridge */ /* synthetic */ Token p() {
            p();
            return this;
        }

        public String toString() {
            if (F() && this.n.size() > 0) {
                return "<" + N() + " " + this.n.toString() + ">";
            }
            return "<" + N() + ">";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static abstract class i extends Token {

        @Nullable
        public String d;

        @Nullable
        public String e;
        public final StringBuilder f;

        @Nullable
        public String g;
        public boolean h;
        public final StringBuilder i;

        @Nullable
        public String j;
        public boolean k;
        public boolean l;
        public boolean m;

        @Nullable
        public q.b.d.e n;

        public i() {
            super();
            this.f = new StringBuilder();
            this.h = false;
            this.i = new StringBuilder();
            this.k = false;
            this.l = false;
            this.m = false;
        }

        public final void A(String str) {
            String replace = str.replace((char) 0, (char) 65533);
            String str2 = this.d;
            if (str2 != null) {
                replace = str2.concat(replace);
            }
            this.d = replace;
            this.e = q.b.e.d.a(replace);
        }

        public final void B() {
            this.h = true;
            String str = this.g;
            if (str != null) {
                this.f.append(str);
                this.g = null;
            }
        }

        public final void C() {
            this.k = true;
            String str = this.j;
            if (str != null) {
                this.i.append(str);
                this.j = null;
            }
        }

        public final void D() {
            if (this.h) {
                J();
            }
        }

        public final boolean E(String str) {
            q.b.d.e eVar = this.n;
            return eVar != null && eVar.o(str);
        }

        public final boolean F() {
            return this.n != null;
        }

        public final boolean G() {
            return this.m;
        }

        public final String H() {
            String str = this.d;
            q.b.b.e.b(str == null || str.length() == 0);
            return this.d;
        }

        public final i I(String str) {
            this.d = str;
            this.e = q.b.e.d.a(str);
            return this;
        }

        public final void J() {
            String str;
            if (this.n == null) {
                this.n = new q.b.d.e();
            }
            if (this.h && this.n.size() < 512) {
                String trim = (this.f.length() > 0 ? this.f.toString() : this.g).trim();
                if (trim.length() > 0) {
                    if (this.k) {
                        str = this.i.length() > 0 ? this.i.toString() : this.j;
                    } else {
                        str = this.l ? "" : null;
                    }
                    this.n.e(trim, str);
                }
            }
            Token.q(this.f);
            this.g = null;
            this.h = false;
            Token.q(this.i);
            this.j = null;
            this.k = false;
            this.l = false;
        }

        public final String K() {
            return this.e;
        }

        @Override // org.jsoup.parser.Token
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public i p() {
            super.p();
            this.d = null;
            this.e = null;
            Token.q(this.f);
            this.g = null;
            this.h = false;
            Token.q(this.i);
            this.j = null;
            this.l = false;
            this.k = false;
            this.m = false;
            this.n = null;
            return this;
        }

        public final void M() {
            this.l = true;
        }

        public final String N() {
            String str = this.d;
            return str != null ? str : "[unset]";
        }

        public final void u(char c) {
            B();
            this.f.append(c);
        }

        public final void v(String str) {
            String replace = str.replace((char) 0, (char) 65533);
            B();
            if (this.f.length() == 0) {
                this.g = replace;
            } else {
                this.f.append(replace);
            }
        }

        public final void w(char c) {
            C();
            this.i.append(c);
        }

        public final void x(String str) {
            C();
            if (this.i.length() == 0) {
                this.j = str;
            } else {
                this.i.append(str);
            }
        }

        public final void y(int[] iArr) {
            C();
            for (int i : iArr) {
                this.i.appendCodePoint(i);
            }
        }

        public final void z(char c) {
            A(String.valueOf(c));
        }
    }

    public static void q(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final c b() {
        return (c) this;
    }

    public final d c() {
        return (d) this;
    }

    public final e d() {
        return (e) this;
    }

    public final g e() {
        return (g) this;
    }

    public final h f() {
        return (h) this;
    }

    public int g() {
        return this.c;
    }

    public void h(int i2) {
        this.c = i2;
    }

    public final boolean i() {
        return this instanceof b;
    }

    public final boolean j() {
        return this.a == TokenType.Character;
    }

    public final boolean k() {
        return this.a == TokenType.Comment;
    }

    public final boolean l() {
        return this.a == TokenType.Doctype;
    }

    public final boolean m() {
        return this.a == TokenType.EOF;
    }

    public final boolean n() {
        return this.a == TokenType.EndTag;
    }

    public final boolean o() {
        return this.a == TokenType.StartTag;
    }

    public Token p() {
        this.b = -1;
        this.c = -1;
        return this;
    }

    public int r() {
        return this.b;
    }

    public void s(int i2) {
        this.b = i2;
    }

    public String t() {
        return getClass().getSimpleName();
    }

    public Token() {
        this.c = -1;
    }
}
