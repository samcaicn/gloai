package q.b.e;

import io.netty.handler.ssl.ApplicationProtocolNames;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.HtmlTreeBuilderState;
import org.jsoup.parser.Token;
import org.jsoup.parser.TokeniserState;
import q.b.d.k;
import q.b.d.m;
import q.b.d.q;

/* compiled from: HtmlTreeBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b extends i {
    public static final String[] A = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final String[] B = {"ol", "ul"};
    public static final String[] C = {"button"};
    public static final String[] D = {"html", "table"};
    public static final String[] E = {"optgroup", "option"};
    public static final String[] F = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    public static final String[] G = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] H = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    /* renamed from: m, reason: collision with root package name */
    public HtmlTreeBuilderState f549m;

    /* renamed from: n, reason: collision with root package name */
    public HtmlTreeBuilderState f550n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f551o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    public Element f552p;

    /* renamed from: q, reason: collision with root package name */
    @Nullable
    public k f553q;

    /* renamed from: r, reason: collision with root package name */
    @Nullable
    public Element f554r;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList<Element> f555s;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<HtmlTreeBuilderState> f556t;
    public List<Token.c> u;
    public Token.g v;
    public boolean w;
    public boolean x;
    public boolean y;
    public String[] z = {null};

    public static boolean u0(ArrayList<Element> arrayList, Element element) {
        int size = arrayList.size() - 1;
        int i2 = size >= 256 ? size - 256 : 0;
        while (size >= i2) {
            if (arrayList.get(size) == element) {
                return true;
            }
            size--;
        }
        return false;
    }

    @Nullable
    public HtmlTreeBuilderState A() {
        if (this.f556t.size() <= 0) {
            return null;
        }
        return this.f556t.get(r0.size() - 1);
    }

    public void A0(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            Element element = this.e.get(size);
            this.e.remove(size);
            if (q.b.c.c.d(element.J(), strArr)) {
                return;
            }
        }
    }

    public void B(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.a.a().canAddError()) {
            this.a.a().add(new c(this.b, "Unexpected %s token [%s] when in state [%s]", this.f585g.t(), this.f585g, htmlTreeBuilderState));
        }
    }

    @Nullable
    public HtmlTreeBuilderState B0() {
        if (this.f556t.size() <= 0) {
            return null;
        }
        return this.f556t.remove(r0.size() - 1);
    }

    public void C(boolean z) {
        this.w = z;
    }

    public int C0(Element element) {
        for (int i2 = 0; i2 < this.f555s.size(); i2++) {
            if (element == this.f555s.get(i2)) {
                return i2;
            }
        }
        return -1;
    }

    public boolean D() {
        return this.w;
    }

    public boolean D0(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f585g = token;
        return htmlTreeBuilderState.process(token, this);
    }

    public void E() {
        G(false);
    }

    public void E0(Element element) {
        this.e.add(element);
    }

    public void F(String str) {
        while (q.b.c.c.d(a().J(), F)) {
            if (str != null && b(str)) {
                return;
            } else {
                y0();
            }
        }
    }

    public void F0(Element element) {
        t(element);
        this.f555s.add(element);
    }

    public void G(boolean z) {
        String[] strArr = z ? G : F;
        while (q.b.c.c.d(a().J(), strArr)) {
            y0();
        }
    }

    public void G0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f556t.add(htmlTreeBuilderState);
    }

    @Nullable
    public Element H(String str) {
        for (int size = this.f555s.size() - 1; size >= 0; size--) {
            Element element = this.f555s.get(size);
            if (element == null) {
                return null;
            }
            if (element.J().equals(str)) {
                return element;
            }
        }
        return null;
    }

    public void H0(Element element, int i2) {
        t(element);
        try {
            this.f555s.add(i2, element);
        } catch (IndexOutOfBoundsException unused) {
            this.f555s.add(element);
        }
    }

    public String I() {
        return this.f584f;
    }

    public void I0() {
        Element q0;
        if (this.e.size() > 256 || (q0 = q0()) == null || v0(q0)) {
            return;
        }
        int size = this.f555s.size();
        int i2 = size - 12;
        if (i2 < 0) {
            i2 = 0;
        }
        boolean z = true;
        int i3 = size - 1;
        int i4 = i3;
        while (i4 != i2) {
            i4--;
            q0 = this.f555s.get(i4);
            if (q0 == null || v0(q0)) {
                z = false;
                break;
            }
        }
        while (true) {
            if (!z) {
                i4++;
                q0 = this.f555s.get(i4);
            }
            q.b.b.e.k(q0);
            Element element = new Element(p(q0.J(), this.f586h), (String) null, q0.j().clone());
            Z(element);
            this.f555s.set(i4, element);
            if (i4 == i3) {
                return;
            } else {
                z = false;
            }
        }
    }

    public Document J() {
        return this.d;
    }

    public void J0(Element element) {
        for (int size = this.f555s.size() - 1; size >= 0; size--) {
            if (this.f555s.get(size) == element) {
                this.f555s.remove(size);
                return;
            }
        }
    }

    @Nullable
    public k K() {
        return this.f553q;
    }

    public boolean K0(Element element) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == element) {
                this.e.remove(size);
                return true;
            }
        }
        return false;
    }

    @Nullable
    public Element L(String str) {
        int size = this.e.size() - 1;
        int i2 = size >= 256 ? size - 256 : 0;
        while (size >= i2) {
            Element element = this.e.get(size);
            if (element.J().equals(str)) {
                return element;
            }
            size--;
        }
        return null;
    }

    public Element L0() {
        int size = this.f555s.size();
        if (size > 0) {
            return this.f555s.remove(size - 1);
        }
        return null;
    }

    public Element M() {
        return this.f552p;
    }

    public void M0(Element element, Element element2) {
        N0(this.f555s, element, element2);
    }

    public List<Token.c> N() {
        return this.u;
    }

    public final void N0(ArrayList<Element> arrayList, Element element, Element element2) {
        int lastIndexOf = arrayList.lastIndexOf(element);
        q.b.b.e.d(lastIndexOf != -1);
        arrayList.set(lastIndexOf, element2);
    }

    public ArrayList<Element> O() {
        return this.e;
    }

    public void O0(Element element, Element element2) {
        N0(this.e, element, element2);
    }

    public boolean P(String str) {
        return S(str, C);
    }

    public void P0() {
        if (!t0("body")) {
            this.e.add(this.d.I1());
        }
        X0(HtmlTreeBuilderState.InBody);
    }

    public boolean Q(String str) {
        return S(str, B);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x0045. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x0103. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014a A[LOOP:0: B:8:0x0021->B:77:0x014a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Q0() {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.e.b.Q0():boolean");
    }

    public boolean R(String str) {
        return S(str, null);
    }

    public void R0() {
        this.u = new ArrayList();
    }

    public boolean S(String str, String[] strArr) {
        return V(str, A, strArr);
    }

    public void S0(k kVar) {
        this.f553q = kVar;
    }

    public boolean T(String[] strArr) {
        return W(strArr, A, null);
    }

    public void T0(boolean z) {
        this.x = z;
    }

    public boolean U(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            String J = this.e.get(size).J();
            if (J.equals(str)) {
                return true;
            }
            if (!q.b.c.c.d(J, E)) {
                return false;
            }
        }
        q.b.b.e.a("Should not be reachable");
        throw null;
    }

    public void U0(Element element) {
        this.f552p = element;
    }

    public final boolean V(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.z;
        strArr3[0] = str;
        return W(strArr3, strArr, strArr2);
    }

    public HtmlTreeBuilderState V0() {
        return this.f549m;
    }

    public final boolean W(String[] strArr, String[] strArr2, @Nullable String[] strArr3) {
        int size = this.e.size() - 1;
        int i2 = size > 100 ? size - 100 : 0;
        while (size >= i2) {
            String J = this.e.get(size).J();
            if (q.b.c.c.d(J, strArr)) {
                return true;
            }
            if (q.b.c.c.d(J, strArr2)) {
                return false;
            }
            if (strArr3 != null && q.b.c.c.d(J, strArr3)) {
                return false;
            }
            size--;
        }
        return false;
    }

    public int W0() {
        return this.f556t.size();
    }

    public boolean X(String str) {
        return V(str, D, null);
    }

    public void X0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f549m = htmlTreeBuilderState;
    }

    public Element Y(Token.h hVar) {
        if (hVar.F() && !((Token.i) hVar).n.isEmpty() && ((Token.i) hVar).n.l(this.f586h) > 0) {
            d("Dropped duplicate attribute(s) in tag [%s]", ((Token.i) hVar).e);
        }
        if (hVar.G()) {
            Element e0 = e0(hVar);
            this.e.add(e0);
            this.c.x(TokeniserState.Data);
            h hVar2 = this.c;
            Token.g gVar = this.v;
            gVar.L();
            gVar.I(e0.w1());
            hVar2.n(gVar);
            return e0;
        }
        f p2 = p(hVar.H(), this.f586h);
        d dVar = this.f586h;
        q.b.d.e eVar = ((Token.i) hVar).n;
        dVar.c(eVar);
        Element element = new Element(p2, (String) null, eVar);
        a0(element, hVar);
        return element;
    }

    public void Z(Element element) {
        i0(element, null);
        this.e.add(element);
    }

    public final void a0(Element element, @Nullable Token token) {
        i0(element, token);
        this.e.add(element);
    }

    public void b0(Token.c cVar) {
        c0(cVar, a());
    }

    @Override // q.b.e.i
    public d c() {
        return d.c;
    }

    public void c0(Token.c cVar, Element element) {
        m qVar;
        String J = element.J();
        String w = cVar.w();
        if (cVar.i()) {
            qVar = new q.b.d.f(w);
        } else if (f(J)) {
            qVar = new q.b.d.h(w);
        } else {
            qVar = new q(w);
        }
        element.s0(qVar);
        h(qVar, cVar);
    }

    public void d0(Token.d dVar) {
        i0(new q.b.d.g(dVar.x()), dVar);
    }

    @Override // q.b.e.i
    @ParametersAreNonnullByDefault
    public void e(Reader reader, String str, e eVar) {
        super.e(reader, str, eVar);
        this.f549m = HtmlTreeBuilderState.Initial;
        this.f550n = null;
        this.f551o = false;
        this.f552p = null;
        this.f553q = null;
        this.f554r = null;
        this.f555s = new ArrayList<>();
        this.f556t = new ArrayList<>();
        this.u = new ArrayList();
        this.v = new Token.g();
        this.w = true;
        this.x = false;
        this.y = false;
    }

    public Element e0(Token.h hVar) {
        f p2 = p(hVar.H(), this.f586h);
        d dVar = this.f586h;
        q.b.d.e eVar = ((Token.i) hVar).n;
        dVar.c(eVar);
        Element element = new Element(p2, (String) null, eVar);
        i0(element, hVar);
        if (hVar.G()) {
            if (p2.i()) {
                if (!p2.f()) {
                    this.c.t("Tag [%s] cannot be self closing; not a void tag", p2.l());
                }
            } else {
                p2.o();
            }
        }
        return element;
    }

    @Override // q.b.e.i
    public boolean f(String str) {
        return str.equals("script") || str.equals("style");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [q.b.d.m, q.b.d.k, java.lang.Object] */
    public k f0(Token.h hVar, boolean z, boolean z2) {
        f p2 = p(hVar.H(), this.f586h);
        d dVar = this.f586h;
        q.b.d.e eVar = ((Token.i) hVar).n;
        dVar.c(eVar);
        var kVar = new k(p2, null, eVar);
        if (z2) {
            if (!t0("template")) {
                S0(kVar);
            }
        } else {
            S0(kVar);
        }
        i0(kVar, hVar);
        if (z) {
            this.e.add(kVar);
        }
        return kVar;
    }

    public void g0(m mVar) {
        Element element;
        Element L = L("table");
        boolean z = false;
        if (L != null) {
            if (L.g1() != null) {
                element = L.g1();
                z = true;
            } else {
                element = r(L);
            }
        } else {
            element = this.e.get(0);
        }
        if (z) {
            q.b.b.e.k(L);
            L.z0(mVar);
        } else {
            element.s0(mVar);
        }
    }

    public void h0() {
        this.f555s.add(null);
    }

    public final void i0(m mVar, @Nullable Token token) {
        k kVar;
        if (this.e.isEmpty()) {
            this.d.s0(mVar);
        } else if (l0() && q.b.c.c.d(a().J(), HtmlTreeBuilderState.b.B)) {
            g0(mVar);
        } else {
            a().s0(mVar);
        }
        if (mVar instanceof Element) {
            Element element = (Element) mVar;
            if (element.v1().g() && (kVar = this.f553q) != null) {
                kVar.I1(element);
            }
        }
        h(mVar, token);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a6, code lost:
    
        if (r0.equals("iframe") == false) goto L9;
     */
    @Override // q.b.e.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<q.b.d.m> j(java.lang.String r3, @javax.annotation.Nullable org.jsoup.nodes.Element r4, java.lang.String r5, q.b.e.e r6) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.e.b.j(java.lang.String, org.jsoup.nodes.Element, java.lang.String, q.b.e.e):java.util.List");
    }

    public void j0(Element element, Element element2) {
        int lastIndexOf = this.e.lastIndexOf(element);
        q.b.b.e.d(lastIndexOf != -1);
        this.e.add(lastIndexOf + 1, element2);
    }

    @Override // q.b.e.i
    public boolean k(Token token) {
        this.f585g = token;
        return this.f549m.process(token, this);
    }

    public Element k0(String str) {
        Element element = new Element(p(str, this.f586h), (String) null);
        Z(element);
        return element;
    }

    public boolean l0() {
        return this.x;
    }

    public boolean m0() {
        return this.y;
    }

    public boolean n0(Element element) {
        return u0(this.f555s, element);
    }

    public final boolean o0(Element element, Element element2) {
        return element.J().equals(element2.J()) && element.j().equals(element2.j());
    }

    public boolean p0(Element element) {
        return q.b.c.c.d(element.J(), H);
    }

    public Element q0() {
        if (this.f555s.size() <= 0) {
            return null;
        }
        return this.f555s.get(r0.size() - 1);
    }

    @Nullable
    public Element r(Element element) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == element) {
                return this.e.get(size - 1);
            }
        }
        return null;
    }

    public void r0() {
        this.f550n = this.f549m;
    }

    public void s(Token.c cVar) {
        this.u.add(cVar.u());
    }

    public void s0(Element element) {
        if (this.f551o) {
            return;
        }
        String b = element.b("href");
        if (b.length() != 0) {
            this.f584f = b;
            this.f551o = true;
            this.d.e0(b);
        }
    }

    public void t(Element element) {
        int size = this.f555s.size() - 1;
        int i2 = size - 12;
        int i3 = 0;
        if (i2 < 0) {
            i2 = 0;
        }
        while (size >= i2) {
            Element element2 = this.f555s.get(size);
            if (element2 == null) {
                return;
            }
            if (o0(element, element2)) {
                i3++;
            }
            if (i3 == 3) {
                this.f555s.remove(size);
                return;
            }
            size--;
        }
    }

    public boolean t0(String str) {
        return L(str) != null;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f585g + ", state=" + this.f549m + ", currentElement=" + a() + '}';
    }

    public void u() {
        while (!this.f555s.isEmpty() && L0() != null) {
        }
    }

    public final void v(String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            Element element = this.e.get(size);
            if (q.b.c.c.c(element.J(), strArr) || element.J().equals("html")) {
                return;
            }
            this.e.remove(size);
        }
    }

    public boolean v0(Element element) {
        return u0(this.e, element);
    }

    public void w() {
        v("tbody", "tfoot", "thead", "template");
    }

    public boolean w0(String[] strArr) {
        int size = this.e.size() - 1;
        int i2 = size > 100 ? size - 100 : 0;
        while (size >= i2) {
            if (!q.b.c.c.d(this.e.get(size).J(), strArr)) {
                return true;
            }
            size--;
        }
        return false;
    }

    public void x() {
        v("table", "template");
    }

    public HtmlTreeBuilderState x0() {
        return this.f550n;
    }

    public void y() {
        v("tr", "template");
    }

    public Element y0() {
        return this.e.remove(this.e.size() - 1);
    }

    public void z(String str) {
        F(str);
        if (!str.equals(a().J())) {
            B(V0());
        }
        z0(str);
    }

    @Nullable
    public Element z0(String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            Element element = this.e.get(size);
            this.e.remove(size);
            if (element.J().equals(str)) {
                Token token = this.f585g;
                if (token instanceof Token.g) {
                    g(element, token);
                }
                return element;
            }
        }
        return null;
    }
}
