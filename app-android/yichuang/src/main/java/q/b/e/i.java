package q.b.e;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Token;
import q.b.d.m;
import q.b.d.p;

/* compiled from: TreeBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class i {
    public e a;
    public a b;
    public h c;
    public Document d;
    public ArrayList<Element> e;

    /* renamed from: f, reason: collision with root package name */
    public String f584f;

    /* renamed from: g, reason: collision with root package name */
    public Token f585g;

    /* renamed from: h, reason: collision with root package name */
    public d f586h;

    /* renamed from: i, reason: collision with root package name */
    public Map<String, f> f587i;

    /* renamed from: j, reason: collision with root package name */
    public Token.h f588j = new Token.h();

    /* renamed from: k, reason: collision with root package name */
    public Token.g f589k = new Token.g();

    /* renamed from: l, reason: collision with root package name */
    public boolean f590l;

    public Element a() {
        int size = this.e.size();
        return size > 0 ? this.e.get(size - 1) : this.d;
    }

    public boolean b(String str) {
        Element a;
        return (this.e.size() == 0 || (a = a()) == null || !a.J().equals(str)) ? false : true;
    }

    public abstract d c();

    public void d(String str, Object... objArr) {
        ParseErrorList a = this.a.a();
        if (a.canAddError()) {
            a.add(new c(this.b, str, objArr));
        }
    }

    @ParametersAreNonnullByDefault
    public void e(Reader reader, String str, e eVar) {
        q.b.b.e.m(reader, "input");
        q.b.b.e.m(str, "baseUri");
        q.b.b.e.k(eVar);
        Document document = new Document(str);
        this.d = document;
        document.R1(eVar);
        this.a = eVar;
        this.f586h = eVar.j();
        this.b = new a(reader);
        this.f590l = eVar.f();
        this.b.V(eVar.e() || this.f590l);
        this.f585g = null;
        this.c = new h(this.b, eVar.a());
        this.e = new ArrayList<>(32);
        this.f587i = new HashMap();
        this.f584f = str;
    }

    public boolean f(String str) {
        return false;
    }

    public void g(m mVar, Token token) {
        q(mVar, token, false);
    }

    public void h(m mVar, @Nullable Token token) {
        q(mVar, token, true);
    }

    @ParametersAreNonnullByDefault
    public Document i(Reader reader, String str, e eVar) {
        e(reader, str, eVar);
        o();
        this.b.d();
        this.b = null;
        this.c = null;
        this.e = null;
        this.f587i = null;
        return this.d;
    }

    public abstract List<m> j(String str, Element element, String str2, e eVar);

    public abstract boolean k(Token token);

    public boolean l(String str) {
        Token.g gVar = this.f585g;
        Token.g gVar2 = this.f589k;
        if (gVar == gVar2) {
            Token.g gVar3 = new Token.g();
            gVar3.I(str);
            return k(gVar3);
        }
        gVar2.L();
        gVar2.I(str);
        return k(gVar2);
    }

    public boolean m(String str) {
        Token token = this.f588j;
        if (this.f585g == token) {
            Token.h hVar = new Token.h();
            hVar.I(str);
            return k(hVar);
        }
        token.L();
        token.I(str);
        return k(token);
    }

    public boolean n(String str, q.b.d.e eVar) {
        Token token = this.f588j;
        if (this.f585g == token) {
            Token.h hVar = new Token.h();
            hVar.O(str, eVar);
            return k(hVar);
        }
        token.L();
        token.O(str, eVar);
        return k(token);
    }

    public void o() {
        Token w;
        h hVar = this.c;
        Token.TokenType tokenType = Token.TokenType.EOF;
        do {
            w = hVar.w();
            k(w);
            w.p();
        } while (w.a != tokenType);
    }

    public f p(String str, d dVar) {
        f fVar = this.f587i.get(str);
        if (fVar != null) {
            return fVar;
        }
        f q2 = glide.q(str, dVar);
        this.f587i.put(str, q2);
        return q2;
    }

    public final void q(m mVar, @Nullable Token token, boolean z) {
        int r2;
        if (!this.f590l || token == null || (r2 = token.r()) == -1) {
            return;
        }
        p.a aVar = new p.a(r2, this.b.C(r2), this.b.f(r2));
        int g2 = token.g();
        new p(aVar, new p.a(g2, this.b.C(g2), this.b.f(g2))).a(mVar, z);
    }
}
