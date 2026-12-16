package q.b.e;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.Token;
import q.b.d.m;
import q.b.d.q;
import q.b.d.r;

/* compiled from: XmlTreeBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class j extends i {

    /* compiled from: XmlTreeBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            a = iArr;
            try {
                iArr[Token.TokenType.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Token.TokenType.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Token.TokenType.Comment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Token.TokenType.Character.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Token.TokenType.Doctype.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // q.b.e.i
    public d c() {
        return d.d;
    }

    @Override // q.b.e.i
    @ParametersAreNonnullByDefault
    public void e(Reader reader, String str, e eVar) {
        super.e(reader, str, eVar);
        this.e.add(this.d);
        Document.OutputSettings Q1 = this.d.Q1();
        Q1.p(Document.OutputSettings.Syntax.xml);
        Q1.g(Entities.EscapeMode.xhtml);
        Q1.m(false);
    }

    @Override // q.b.e.i
    public List<m> j(String str, Element element, String str2, e eVar) {
        return w(str, str2, eVar);
    }

    @Override // q.b.e.i
    public boolean k(Token token) {
        switch (a.a[token.a.ordinal()]) {
            case 1:
                r(token.f());
                return true;
            case 2:
                x(token.e());
                return true;
            case 3:
                t(token.c());
                return true;
            case 4:
                s(token.b());
                return true;
            case 5:
                u(token.d());
                return true;
            case 6:
                return true;
            default:
                q.b.b.e.a("Unexpected token type: " + token.a);
                throw null;
        }
    }

    public Element r(Token.h hVar) {
        f p2 = p(hVar.H(), this.f586h);
        if (hVar.F()) {
            ((Token.i) hVar).n.l(this.f586h);
        }
        d dVar = this.f586h;
        q.b.d.e eVar = ((Token.i) hVar).n;
        dVar.c(eVar);
        Element element = new Element(p2, (String) null, eVar);
        v(element, hVar);
        if (hVar.G()) {
            if (!p2.i()) {
                p2.o();
            }
        } else {
            this.e.add(element);
        }
        return element;
    }

    public void s(Token.c cVar) {
        String w = cVar.w();
        v(cVar.i() ? new q.b.d.f(w) : new q(w), cVar);
    }

    public void t(Token.d dVar) {
        r p0;
        q.b.d.g gVar = new q.b.d.g(dVar.x());
        if (dVar.f && gVar.s0() && (p0 = gVar.p0()) != null) {
            gVar = p0;
        }
        v(gVar, dVar);
    }

    public void u(Token.e eVar) {
        q.b.d.i iVar = new q.b.d.i(this.f586h.d(eVar.u()), eVar.w(), eVar.x());
        iVar.q0(eVar.v());
        v(iVar, eVar);
    }

    public void v(m mVar, Token token) {
        a().s0(mVar);
        h(mVar, token);
    }

    public List<m> w(String str, String str2, e eVar) {
        e(new StringReader(str), str2, eVar);
        o();
        return this.d.p();
    }

    public void x(Token.g gVar) {
        Element element;
        String d = this.f586h.d(((Token.i) gVar).d);
        int size = this.e.size() - 1;
        int i2 = size >= 256 ? size - 256 : 0;
        int size2 = this.e.size() - 1;
        while (true) {
            if (size2 < i2) {
                element = null;
                break;
            }
            element = this.e.get(size2);
            if (element.H().equals(d)) {
                break;
            } else {
                size2--;
            }
        }
        if (element == null) {
            return;
        }
        for (int size3 = this.e.size() - 1; size3 >= 0; size3--) {
            Element element2 = this.e.get(size3);
            this.e.remove(size3);
            if (element2 == element) {
                g(element2, gVar);
                return;
            }
        }
    }
}
