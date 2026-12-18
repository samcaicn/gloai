package org.jsoup.nodes;

import com.umeng.socialize.weixin.BuildConfig;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import javax.annotation.Nullable;
import org.jsoup.Connection;
import org.jsoup.nodes.Entities;
import q.b.b.b;
import q.b.d.m;
import q.b.d.r;
import q.b.e.d;
import q.b.e.e;
import q.b.e.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class Document extends Element {
    public OutputSettings k;
    public e l;
    public QuirksMode m;
    public boolean n;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static class OutputSettings implements Cloneable {

        @Nullable
        public Entities.CoreCharset d;
        public Entities.EscapeMode a = Entities.EscapeMode.base;
        public Charset b = b.b;
        public final ThreadLocal<CharsetEncoder> c = new ThreadLocal<>();
        public boolean e = true;
        public boolean f = false;
        public int g = 1;
        public int h = 30;
        public Syntax i = Syntax.html;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
        public enum Syntax {
            html,
            xml
        }

        public Charset b() {
            return this.b;
        }

        public OutputSettings c(String str) {
            d(Charset.forName(str));
            return this;
        }

        public OutputSettings d(Charset charset) {
            this.b = charset;
            return this;
        }

        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.c(this.b.name());
                outputSettings.a = Entities.EscapeMode.valueOf(this.a.name());
                return outputSettings;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

        public CharsetEncoder f() {
            CharsetEncoder charsetEncoder = this.c.get();
            return charsetEncoder != null ? charsetEncoder : l();
        }

        public OutputSettings g(Entities.EscapeMode escapeMode) {
            this.a = escapeMode;
            return this;
        }

        public Entities.EscapeMode h() {
            return this.a;
        }

        public int i() {
            return this.g;
        }

        public int j() {
            return this.h;
        }

        public boolean k() {
            return this.f;
        }

        public CharsetEncoder l() {
            CharsetEncoder newEncoder = this.b.newEncoder();
            this.c.set(newEncoder);
            this.d = Entities.CoreCharset.byName(newEncoder.charset().name());
            return newEncoder;
        }

        public OutputSettings m(boolean z) {
            this.e = z;
            return this;
        }

        public boolean n() {
            return this.e;
        }

        public Syntax o() {
            return this.i;
        }

        public OutputSettings p(Syntax syntax) {
            this.i = syntax;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document(String str) {
        super(glide.q("#root", d.c), str);
        this.k = new OutputSettings();
        this.m = QuirksMode.noQuirks;
        this.n = false;
        this.l = e.c();
    }

    @Override // org.jsoup.nodes.Element
    public String H() {
        return "#document";
    }

    public Element I1() {
        Element P1 = P1();
        for (Element element : P1.B0()) {
            if ("body".equals(element.J()) || "frameset".equals(element.J())) {
                return element;
            }
        }
        return P1.u0("body");
    }

    public Charset J1() {
        return this.k.b();
    }

    public String K() {
        return super.R0();
    }

    public void K1(Charset charset) {
        W1(true);
        this.k.d(charset);
        N1();
    }

    @Override // org.jsoup.nodes.Element
    /* renamed from: L1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Document r() {
        Document document = (Document) super.r();
        document.k = this.k.clone();
        return document;
    }

    public Document M1(Connection connection) {
        q.b.b.e.k(connection);
        return this;
    }

    public final void N1() {
        if (this.n) {
            OutputSettings.Syntax o = Q1().o();
            if (o == OutputSettings.Syntax.html) {
                Element s1 = s1("meta[charset]");
                if (s1 != null) {
                    s1.x0("charset", J1().displayName());
                } else {
                    O1().u0("meta").x0("charset", J1().displayName());
                }
                r1("meta[name=charset]").remove();
                return;
            }
            if (o == OutputSettings.Syntax.xml) {
                r rVar = (m) v().get(0);
                if (rVar instanceof r) {
                    r rVar2 = rVar;
                    if (rVar2.r0().equals("xml")) {
                        rVar2.i("encoding", J1().displayName());
                        if (rVar2.z("version")) {
                            rVar2.i("version", BuildConfig.VERSION_NAME);
                            return;
                        }
                        return;
                    }
                    r rVar3 = new r("xml", false);
                    rVar3.i("version", BuildConfig.VERSION_NAME);
                    rVar3.i("encoding", J1().displayName());
                    j1(rVar3);
                    return;
                }
                r rVar4 = new r("xml", false);
                rVar4.i("version", BuildConfig.VERSION_NAME);
                rVar4.i("encoding", J1().displayName());
                j1(rVar4);
            }
        }
    }

    public Element O1() {
        Element P1 = P1();
        for (Element element : P1.B0()) {
            if (element.J().equals("head")) {
                return element;
            }
        }
        return P1.k1("head");
    }

    public final Element P1() {
        for (Element element : B0()) {
            if (element.J().equals("html")) {
                return element;
            }
        }
        return u0("html");
    }

    public OutputSettings Q1() {
        return this.k;
    }

    public Document R1(e eVar) {
        this.l = eVar;
        return this;
    }

    public e S1() {
        return this.l;
    }

    public QuirksMode T1() {
        return this.m;
    }

    public Document U1(QuirksMode quirksMode) {
        this.m = quirksMode;
        return this;
    }

    public Document V1() {
        Document document = new Document(k());
        q.b.d.e eVar = this.g;
        if (eVar != null) {
            document.g = eVar.k();
        }
        document.k = this.k.clone();
        return document;
    }

    public void W1(boolean z) {
        this.n = z;
    }

    @Override // org.jsoup.nodes.Element
    public Element z1(String str) {
        I1().z1(str);
        return this;
    }
}
