package org.jsoup.parser;

import com.umeng.commonsdk.statistics.UMErrorCode;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.shareboard.ShareBoardConfig;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Token;
import q.b.c.c;
import q.b.d.e;
import q.b.d.i;
import q.b.d.k;
import q.b.d.m;
import q.b.e.d;
import q.b.e.f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public enum HtmlTreeBuilderState {
    Initial { // from class: org.jsoup.parser.HtmlTreeBuilderState.1
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                return true;
            }
            if (token.k()) {
                bVar.d0(token.c());
            } else if (token.l()) {
                Token.e d = token.d();
                m iVar = new i(((q.b.e.i) bVar).h.d(d.u()), d.w(), d.x());
                iVar.q0(d.v());
                bVar.J().s0(iVar);
                bVar.h(iVar, token);
                if (d.y()) {
                    bVar.J().U1(Document.QuirksMode.quirks);
                }
                bVar.X0(HtmlTreeBuilderState.BeforeHtml);
            } else {
                bVar.X0(HtmlTreeBuilderState.BeforeHtml);
                return bVar.k(token);
            }
            return true;
        }
    },
    BeforeHtml { // from class: org.jsoup.parser.HtmlTreeBuilderState.2
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            bVar.k0("html");
            bVar.X0(HtmlTreeBuilderState.BeforeHead);
            return bVar.k(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.l()) {
                bVar.B(this);
                return false;
            }
            if (!token.k()) {
                if (HtmlTreeBuilderState.d(token)) {
                    bVar.b0(token.b());
                    return true;
                }
                if (token.o() && token.f().K().equals("html")) {
                    bVar.Y(token.f());
                    bVar.X0(HtmlTreeBuilderState.BeforeHead);
                    return true;
                }
                if (token.n() && c.d(token.e().K(), b.e)) {
                    return anythingElse(token, bVar);
                }
                if (token.n()) {
                    bVar.B(this);
                    return false;
                }
                return anythingElse(token, bVar);
            }
            bVar.d0(token.c());
            return true;
        }
    },
    BeforeHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.3
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                bVar.b0(token.b());
                return true;
            }
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (token.l()) {
                bVar.B(this);
                return false;
            }
            if (token.o() && token.f().K().equals("html")) {
                return HtmlTreeBuilderState.InBody.process(token, bVar);
            }
            if (token.o() && token.f().K().equals("head")) {
                bVar.U0(bVar.Y(token.f()));
                bVar.X0(HtmlTreeBuilderState.InHead);
                return true;
            }
            if (token.n() && c.d(token.e().K(), b.e)) {
                bVar.m("head");
                return bVar.k(token);
            }
            if (token.n()) {
                bVar.B(this);
                return false;
            }
            bVar.m("head");
            return bVar.k(token);
        }
    },
    InHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.4
        public final boolean e(Token token, q.b.e.i iVar) {
            iVar.l("head");
            return iVar.k(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                bVar.b0(token.b());
                return true;
            }
            int i = a.a[token.a.ordinal()];
            if (i == 1) {
                bVar.d0(token.c());
            } else {
                if (i == 2) {
                    bVar.B(this);
                    return false;
                }
                if (i == 3) {
                    Token.h f = token.f();
                    String K = glide.K();
                    if (K.equals("html")) {
                        return HtmlTreeBuilderState.InBody.process(token, bVar);
                    }
                    if (c.d(K, b.a)) {
                        Element e0 = bVar.e0(f);
                        if (K.equals("base") && e0.z("href")) {
                            bVar.s0(e0);
                        }
                    } else if (K.equals("meta")) {
                        bVar.e0(f);
                    } else if (K.equals("title")) {
                        HtmlTreeBuilderState.c(f, bVar);
                    } else if (c.d(K, b.b)) {
                        HtmlTreeBuilderState.b(f, bVar);
                    } else if (K.equals("noscript")) {
                        bVar.Y(f);
                        bVar.X0(HtmlTreeBuilderState.InHeadNoscript);
                    } else if (K.equals("script")) {
                        ((q.b.e.i) bVar).c.x(TokeniserState.ScriptData);
                        bVar.r0();
                        bVar.X0(HtmlTreeBuilderState.Text);
                        bVar.Y(f);
                    } else {
                        if (K.equals("head")) {
                            bVar.B(this);
                            return false;
                        }
                        if (K.equals("template")) {
                            bVar.Y(f);
                            bVar.h0();
                            bVar.C(false);
                            HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTemplate;
                            bVar.X0(htmlTreeBuilderState);
                            bVar.G0(htmlTreeBuilderState);
                        } else {
                            return e(token, bVar);
                        }
                    }
                } else {
                    if (i != 4) {
                        return e(token, bVar);
                    }
                    String K2 = token.e().K();
                    if (K2.equals("head")) {
                        bVar.y0();
                        bVar.X0(HtmlTreeBuilderState.AfterHead);
                    } else {
                        if (c.d(K2, b.c)) {
                            return e(token, bVar);
                        }
                        if (K2.equals("template")) {
                            if (!bVar.t0(K2)) {
                                bVar.B(this);
                            } else {
                                bVar.G(true);
                                if (!K2.equals(bVar.a().J())) {
                                    bVar.B(this);
                                }
                                bVar.z0(K2);
                                bVar.u();
                                bVar.B0();
                                bVar.Q0();
                            }
                        } else {
                            bVar.B(this);
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    },
    InHeadNoscript { // from class: org.jsoup.parser.HtmlTreeBuilderState.5
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            bVar.B(this);
            Token.c cVar = new Token.c();
            cVar.v(token.toString());
            bVar.b0(cVar);
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.l()) {
                bVar.B(this);
                return true;
            }
            if (token.o() && token.f().K().equals("html")) {
                return bVar.D0(token, HtmlTreeBuilderState.InBody);
            }
            if (!token.n() || !token.e().K().equals("noscript")) {
                if (!HtmlTreeBuilderState.d(token) && !token.k() && (!token.o() || !c.d(token.f().K(), b.f))) {
                    if (token.n() && token.e().K().equals("br")) {
                        return anythingElse(token, bVar);
                    }
                    if ((token.o() && c.d(token.f().K(), b.J)) || token.n()) {
                        bVar.B(this);
                        return false;
                    }
                    return anythingElse(token, bVar);
                }
                return bVar.D0(token, HtmlTreeBuilderState.InHead);
            }
            bVar.y0();
            bVar.X0(HtmlTreeBuilderState.InHead);
            return true;
        }
    },
    AfterHead { // from class: org.jsoup.parser.HtmlTreeBuilderState.6
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            bVar.m("body");
            bVar.C(true);
            return bVar.k(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                bVar.b0(token.b());
                return true;
            }
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (token.l()) {
                bVar.B(this);
                return true;
            }
            if (token.o()) {
                Token.h f = token.f();
                String K = glide.K();
                if (K.equals("html")) {
                    return bVar.D0(token, HtmlTreeBuilderState.InBody);
                }
                if (K.equals("body")) {
                    bVar.Y(f);
                    bVar.C(false);
                    bVar.X0(HtmlTreeBuilderState.InBody);
                    return true;
                }
                if (K.equals("frameset")) {
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InFrameset);
                    return true;
                }
                if (c.d(K, b.g)) {
                    bVar.B(this);
                    Element M = bVar.M();
                    bVar.E0(M);
                    bVar.D0(token, HtmlTreeBuilderState.InHead);
                    bVar.K0(M);
                    return true;
                }
                if (K.equals("head")) {
                    bVar.B(this);
                    return false;
                }
                anythingElse(token, bVar);
                return true;
            }
            if (token.n()) {
                String K2 = token.e().K();
                if (c.d(K2, b.d)) {
                    anythingElse(token, bVar);
                    return true;
                }
                if (K2.equals("template")) {
                    bVar.D0(token, HtmlTreeBuilderState.InHead);
                    return true;
                }
                bVar.B(this);
                return false;
            }
            anythingElse(token, bVar);
            return true;
        }
    },
    InBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.7
        public boolean anyOtherEndTag(Token token, q.b.e.b bVar) {
            String str = token.e().e;
            ArrayList O = bVar.O();
            if (bVar.L(str) == null) {
                bVar.B(this);
                return false;
            }
            int size = O.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Element element = (Element) O.get(size);
                if (element.J().equals(str)) {
                    bVar.F(str);
                    if (!bVar.b(str)) {
                        bVar.B(this);
                    }
                    bVar.z0(str);
                } else {
                    if (bVar.p0(element)) {
                        bVar.B(this);
                        return false;
                    }
                    size--;
                }
            }
            return true;
        }

        public final boolean e(Token token, q.b.e.b bVar) {
            Token.g e = token.e();
            String K = e.K();
            K.hashCode();
            char c = 65535;
            switch (K.hashCode()) {
                case -1321546630:
                    if (K.equals("template")) {
                        c = 0;
                        break;
                    }
                    break;
                case UMErrorCode.E_UM_BE_DEFLATE_FAILED /* 112 */:
                    if (K.equals("p")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3152:
                    if (K.equals("br")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3200:
                    if (K.equals("dd")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3216:
                    if (K.equals(SocializeProtocolConstants.PROTOCOL_KEY_DT)) {
                        c = 4;
                        break;
                    }
                    break;
                case 3273:
                    if (K.equals("h1")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3274:
                    if (K.equals("h2")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3275:
                    if (K.equals("h3")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3276:
                    if (K.equals("h4")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 3277:
                    if (K.equals("h5")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 3278:
                    if (K.equals("h6")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 3453:
                    if (K.equals("li")) {
                        c = 11;
                        break;
                    }
                    break;
                case 3029410:
                    if (K.equals("body")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 3148996:
                    if (K.equals("form")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 3213227:
                    if (K.equals("html")) {
                        c = 14;
                        break;
                    }
                    break;
                case 3536714:
                    if (K.equals("span")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1869063452:
                    if (K.equals("sarcasm")) {
                        c = 16;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    bVar.D0(token, HtmlTreeBuilderState.InHead);
                    return true;
                case 1:
                    if (!bVar.P(K)) {
                        bVar.B(this);
                        bVar.m(K);
                        return bVar.k(e);
                    }
                    bVar.F(K);
                    if (!bVar.b(K)) {
                        bVar.B(this);
                    }
                    bVar.z0(K);
                    return true;
                case 2:
                    bVar.B(this);
                    bVar.m("br");
                    return false;
                case 3:
                case 4:
                    if (!bVar.R(K)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.F(K);
                    if (!bVar.b(K)) {
                        bVar.B(this);
                    }
                    bVar.z0(K);
                    return true;
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                    String[] strArr = b.i;
                    if (!bVar.T(strArr)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.F(K);
                    if (!bVar.b(K)) {
                        bVar.B(this);
                    }
                    bVar.A0(strArr);
                    return true;
                case 11:
                    if (!bVar.Q(K)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.F(K);
                    if (!bVar.b(K)) {
                        bVar.B(this);
                    }
                    bVar.z0(K);
                    return true;
                case '\f':
                    if (!bVar.R("body")) {
                        bVar.B(this);
                        return false;
                    }
                    if (bVar.w0(b.q)) {
                        bVar.B(this);
                    }
                    bVar.X0(HtmlTreeBuilderState.AfterBody);
                    return true;
                case '\r':
                    if (!bVar.t0("template")) {
                        k K2 = bVar.K();
                        bVar.S0((k) null);
                        if (K2 != null && bVar.R(K)) {
                            bVar.E();
                            if (!bVar.b(K)) {
                                bVar.B(this);
                            }
                            bVar.K0(K2);
                        } else {
                            bVar.B(this);
                            return false;
                        }
                    } else {
                        if (!bVar.R(K)) {
                            bVar.B(this);
                            return false;
                        }
                        bVar.E();
                        if (!bVar.b(K)) {
                            bVar.B(this);
                        }
                        bVar.z0(K);
                    }
                    return true;
                case 14:
                    if (!bVar.t0("body")) {
                        bVar.B(this);
                        return false;
                    }
                    if (bVar.w0(b.q)) {
                        bVar.B(this);
                    }
                    bVar.X0(HtmlTreeBuilderState.AfterBody);
                    return bVar.k(token);
                case ShareBoardConfig.CANCEL_BTN_TEXT_SIZE_IN_SP /* 15 */:
                case 16:
                    return anyOtherEndTag(token, bVar);
                default:
                    if (c.d(K, b.r)) {
                        return f(token, bVar);
                    }
                    if (c.d(K, b.p)) {
                        if (!bVar.R(K)) {
                            bVar.B(this);
                            return false;
                        }
                        bVar.E();
                        if (!bVar.b(K)) {
                            bVar.B(this);
                        }
                        bVar.z0(K);
                    } else if (c.d(K, b.l)) {
                        if (!bVar.R("name")) {
                            if (!bVar.R(K)) {
                                bVar.B(this);
                                return false;
                            }
                            bVar.E();
                            if (!bVar.b(K)) {
                                bVar.B(this);
                            }
                            bVar.z0(K);
                            bVar.u();
                        }
                    } else {
                        return anyOtherEndTag(token, bVar);
                    }
                    return true;
            }
        }

        public final boolean f(Token token, q.b.e.b bVar) {
            String K = token.e().K();
            ArrayList O = bVar.O();
            boolean z = false;
            int i = 0;
            while (i < 8) {
                Element H = bVar.H(K);
                if (H == null) {
                    return anyOtherEndTag(token, bVar);
                }
                if (!bVar.v0(H)) {
                    bVar.B(this);
                    bVar.J0(H);
                    return true;
                }
                if (!bVar.R(H.J())) {
                    bVar.B(this);
                    return z;
                }
                if (bVar.a() != H) {
                    bVar.B(this);
                }
                int size = O.size();
                int i2 = -1;
                Element element = null;
                Element element2 = null;
                int i3 = 1;
                boolean z2 = false;
                while (true) {
                    if (i3 >= size || i3 >= 64) {
                        break;
                    }
                    Element element3 = (Element) O.get(i3);
                    if (element3 == H) {
                        element2 = (Element) O.get(i3 - 1);
                        i2 = bVar.C0(element3);
                        z2 = true;
                    } else if (z2 && bVar.p0(element3)) {
                        element = element3;
                        break;
                    }
                    i3++;
                }
                if (element == null) {
                    bVar.z0(H.J());
                    bVar.J0(H);
                    return true;
                }
                Element element4 = element;
                Element element5 = element4;
                for (int i4 = 0; i4 < 3; i4++) {
                    if (bVar.v0(element4)) {
                        element4 = bVar.r(element4);
                    }
                    if (!bVar.n0(element4)) {
                        bVar.K0(element4);
                    } else {
                        if (element4 == H) {
                            break;
                        }
                        Element element6 = new Element(bVar.p(element4.H(), d.d), bVar.I());
                        bVar.M0(element4, element6);
                        bVar.O0(element4, element6);
                        if (element5 == element) {
                            i2 = bVar.C0(element6) + 1;
                        }
                        if (element5.P() != null) {
                            element5.X();
                        }
                        element6.s0(element5);
                        element4 = element6;
                        element5 = element4;
                    }
                }
                if (element2 != null) {
                    if (c.d(element2.J(), b.s)) {
                        if (element5.P() != null) {
                            element5.X();
                        }
                        bVar.g0(element5);
                    } else {
                        if (element5.P() != null) {
                            element5.X();
                        }
                        element2.s0(element5);
                    }
                }
                Element element7 = new Element(H.v1(), bVar.I());
                element7.j().f(H.j());
                element7.t0(element.p());
                element.s0(element7);
                bVar.J0(H);
                bVar.H0(element7, i2);
                bVar.K0(H);
                bVar.j0(element, element7);
                i++;
                z = false;
            }
            return true;
        }

        public final boolean g(Token token, q.b.e.b bVar) {
            Element L;
            k K;
            Token.h f = token.f();
            String K2 = glide.K();
            K2.hashCode();
            char c = 65535;
            switch (K2.hashCode()) {
                case -1644953643:
                    if (K2.equals("frameset")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1377687758:
                    if (K2.equals("button")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1191214428:
                    if (K2.equals("iframe")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1134665583:
                    if (K2.equals("keygen")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1010136971:
                    if (K2.equals("option")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1003243718:
                    if (K2.equals("textarea")) {
                        c = 5;
                        break;
                    }
                    break;
                case -906021636:
                    if (K2.equals("select")) {
                        c = 6;
                        break;
                    }
                    break;
                case -891985998:
                    if (K2.equals("strike")) {
                        c = 7;
                        break;
                    }
                    break;
                case -891980137:
                    if (K2.equals("strong")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -80773204:
                    if (K2.equals("optgroup")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 97:
                    if (K2.equals("a")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 98:
                    if (K2.equals("b")) {
                        c = 11;
                        break;
                    }
                    break;
                case 105:
                    if (K2.equals("i")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 115:
                    if (K2.equals("s")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 117:
                    if (K2.equals("u")) {
                        c = 14;
                        break;
                    }
                    break;
                case 3152:
                    if (K2.equals("br")) {
                        c = 15;
                        break;
                    }
                    break;
                case 3200:
                    if (K2.equals("dd")) {
                        c = 16;
                        break;
                    }
                    break;
                case 3216:
                    if (K2.equals(SocializeProtocolConstants.PROTOCOL_KEY_DT)) {
                        c = 17;
                        break;
                    }
                    break;
                case 3240:
                    if (K2.equals("em")) {
                        c = 18;
                        break;
                    }
                    break;
                case 3273:
                    if (K2.equals("h1")) {
                        c = 19;
                        break;
                    }
                    break;
                case 3274:
                    if (K2.equals("h2")) {
                        c = 20;
                        break;
                    }
                    break;
                case 3275:
                    if (K2.equals("h3")) {
                        c = 21;
                        break;
                    }
                    break;
                case 3276:
                    if (K2.equals("h4")) {
                        c = 22;
                        break;
                    }
                    break;
                case 3277:
                    if (K2.equals("h5")) {
                        c = 23;
                        break;
                    }
                    break;
                case 3278:
                    if (K2.equals("h6")) {
                        c = 24;
                        break;
                    }
                    break;
                case 3338:
                    if (K2.equals("hr")) {
                        c = 25;
                        break;
                    }
                    break;
                case 3453:
                    if (K2.equals("li")) {
                        c = 26;
                        break;
                    }
                    break;
                case 3632:
                    if (K2.equals("rb")) {
                        c = 27;
                        break;
                    }
                    break;
                case 3646:
                    if (K2.equals("rp")) {
                        c = 28;
                        break;
                    }
                    break;
                case 3650:
                    if (K2.equals("rt")) {
                        c = 29;
                        break;
                    }
                    break;
                case 3712:
                    if (K2.equals("tt")) {
                        c = 30;
                        break;
                    }
                    break;
                case 97536:
                    if (K2.equals("big")) {
                        c = 31;
                        break;
                    }
                    break;
                case 104387:
                    if (K2.equals("img")) {
                        c = ' ';
                        break;
                    }
                    break;
                case 111267:
                    if (K2.equals("pre")) {
                        c = '!';
                        break;
                    }
                    break;
                case 113249:
                    if (K2.equals("rtc")) {
                        c = '\"';
                        break;
                    }
                    break;
                case 114276:
                    if (K2.equals("svg")) {
                        c = '#';
                        break;
                    }
                    break;
                case 117511:
                    if (K2.equals("wbr")) {
                        c = '$';
                        break;
                    }
                    break;
                case 118811:
                    if (K2.equals("xmp")) {
                        c = '%';
                        break;
                    }
                    break;
                case 3002509:
                    if (K2.equals("area")) {
                        c = '&';
                        break;
                    }
                    break;
                case 3029410:
                    if (K2.equals("body")) {
                        c = '\'';
                        break;
                    }
                    break;
                case 3059181:
                    if (K2.equals("code")) {
                        c = '(';
                        break;
                    }
                    break;
                case 3148879:
                    if (K2.equals("font")) {
                        c = ')';
                        break;
                    }
                    break;
                case 3148996:
                    if (K2.equals("form")) {
                        c = '*';
                        break;
                    }
                    break;
                case 3213227:
                    if (K2.equals("html")) {
                        c = '+';
                        break;
                    }
                    break;
                case 3344136:
                    if (K2.equals("math")) {
                        c = ',';
                        break;
                    }
                    break;
                case 3386833:
                    if (K2.equals("nobr")) {
                        c = '-';
                        break;
                    }
                    break;
                case 3536714:
                    if (K2.equals("span")) {
                        c = '.';
                        break;
                    }
                    break;
                case 96620249:
                    if (K2.equals("embed")) {
                        c = '/';
                        break;
                    }
                    break;
                case 100313435:
                    if (K2.equals(SocializeProtocolConstants.IMAGE)) {
                        c = '0';
                        break;
                    }
                    break;
                case 100358090:
                    if (K2.equals("input")) {
                        c = '1';
                        break;
                    }
                    break;
                case 109548807:
                    if (K2.equals("small")) {
                        c = '2';
                        break;
                    }
                    break;
                case 110115790:
                    if (K2.equals("table")) {
                        c = '3';
                        break;
                    }
                    break;
                case 181975684:
                    if (K2.equals("listing")) {
                        c = '4';
                        break;
                    }
                    break;
                case 1973234167:
                    if (K2.equals("plaintext")) {
                        c = '5';
                        break;
                    }
                    break;
                case 2091304424:
                    if (K2.equals("isindex")) {
                        c = '6';
                        break;
                    }
                    break;
                case 2115613112:
                    if (K2.equals("noembed")) {
                        c = '7';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    bVar.B(this);
                    ArrayList O = bVar.O();
                    if (O.size() == 1) {
                        return false;
                    }
                    if ((O.size() > 2 && !((Element) O.get(1)).J().equals("body")) || !bVar.D()) {
                        return false;
                    }
                    Element element = (Element) O.get(1);
                    if (element.P() != null) {
                        element.X();
                    }
                    while (O.size() > 1) {
                        O.remove(O.size() - 1);
                    }
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InFrameset);
                    return true;
                case 1:
                    if (bVar.P("button")) {
                        bVar.B(this);
                        bVar.l("button");
                        bVar.k(f);
                    } else {
                        bVar.I0();
                        bVar.Y(f);
                        bVar.C(false);
                    }
                    return true;
                case 2:
                    bVar.C(false);
                    HtmlTreeBuilderState.b(f, bVar);
                    return true;
                case 3:
                case ShareBoardConfig.CANCEL_BTN_TEXT_SIZE_IN_SP /* 15 */:
                case ShareContent.FILE_STYLE /* 32 */:
                case ShareBoardConfig.CENTER_MENU_LEFT_PADDING /* 36 */:
                case '&':
                case '/':
                    bVar.I0();
                    bVar.e0(f);
                    bVar.C(false);
                    return true;
                case 4:
                case '\t':
                    if (bVar.b("option")) {
                        bVar.l("option");
                    }
                    bVar.I0();
                    bVar.Y(f);
                    return true;
                case 5:
                    bVar.Y(f);
                    if (!glide.G()) {
                        ((q.b.e.i) bVar).c.x(TokeniserState.Rcdata);
                        bVar.r0();
                        bVar.C(false);
                        bVar.X0(HtmlTreeBuilderState.Text);
                    }
                    return true;
                case 6:
                    bVar.I0();
                    bVar.Y(f);
                    bVar.C(false);
                    if (!glide.m) {
                        HtmlTreeBuilderState V0 = bVar.V0();
                        if (!V0.equals(HtmlTreeBuilderState.InTable) && !V0.equals(HtmlTreeBuilderState.InCaption) && !V0.equals(HtmlTreeBuilderState.InTableBody) && !V0.equals(HtmlTreeBuilderState.InRow) && !V0.equals(HtmlTreeBuilderState.InCell)) {
                            bVar.X0(HtmlTreeBuilderState.InSelect);
                        } else {
                            bVar.X0(HtmlTreeBuilderState.InSelectInTable);
                        }
                    }
                    return true;
                case 7:
                case '\b':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 18:
                case 30:
                case 31:
                case com.umeng.socialize.b.b.c.b /* 40 */:
                case ')':
                case ShareBoardConfig.CANCEL_BTN_HEIGHT /* 50 */:
                    bVar.I0();
                    bVar.F0(bVar.Y(f));
                    return true;
                case '\n':
                    if (bVar.H("a") != null) {
                        bVar.B(this);
                        bVar.l("a");
                        Element L2 = bVar.L("a");
                        if (L2 != null) {
                            bVar.J0(L2);
                            bVar.K0(L2);
                        }
                    }
                    bVar.I0();
                    bVar.F0(bVar.Y(f));
                    return true;
                case 16:
                case 17:
                    bVar.C(false);
                    ArrayList O2 = bVar.O();
                    int size = O2.size() - 1;
                    int i = size >= 24 ? size - 24 : 0;
                    while (true) {
                        if (size >= i) {
                            Element element2 = (Element) O2.get(size);
                            if (c.d(element2.J(), b.k)) {
                                bVar.l(element2.J());
                            } else if (!bVar.p0(element2) || c.d(element2.J(), b.j)) {
                                size--;
                            }
                        }
                    }
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.Y(f);
                    return true;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    if (c.d(bVar.a().J(), b.i)) {
                        bVar.B(this);
                        bVar.y0();
                    }
                    bVar.Y(f);
                    return true;
                case 25:
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.e0(f);
                    bVar.C(false);
                    return true;
                case 26:
                    bVar.C(false);
                    ArrayList O3 = bVar.O();
                    int size2 = O3.size() - 1;
                    while (true) {
                        if (size2 > 0) {
                            Element element3 = (Element) O3.get(size2);
                            if (element3.J().equals("li")) {
                                bVar.l("li");
                            } else if (!bVar.p0(element3) || c.d(element3.J(), b.j)) {
                                size2--;
                            }
                        }
                    }
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.Y(f);
                    return true;
                case 27:
                case '\"':
                    if (bVar.R("ruby")) {
                        bVar.E();
                        if (!bVar.b("ruby")) {
                            bVar.B(this);
                        }
                    }
                    bVar.Y(f);
                    return true;
                case 28:
                case 29:
                    if (bVar.R("ruby")) {
                        bVar.F("rtc");
                        if (!bVar.b("rtc") && !bVar.b("ruby")) {
                            bVar.B(this);
                        }
                    }
                    bVar.Y(f);
                    return true;
                case '!':
                case '4':
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.Y(f);
                    ((q.b.e.i) bVar).b.E("\n");
                    bVar.C(false);
                    return true;
                case '#':
                    bVar.I0();
                    bVar.Y(f);
                    return true;
                case '%':
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.I0();
                    bVar.C(false);
                    HtmlTreeBuilderState.b(f, bVar);
                    return true;
                case '\'':
                    bVar.B(this);
                    ArrayList O4 = bVar.O();
                    if (O4.size() == 1) {
                        return false;
                    }
                    if ((O4.size() > 2 && !((Element) O4.get(1)).J().equals("body")) || bVar.t0("template")) {
                        return false;
                    }
                    bVar.C(false);
                    if (glide.F() && (L = bVar.L("body")) != null) {
                        Iterator it = glide.n_.iterator();
                        while (it.hasNext()) {
                            q.b.d.d dVar = (q.b.d.d) it.next();
                            if (!L.z(dVar.c())) {
                                L.j().y(dVar);
                            }
                        }
                    }
                    return true;
                case '*':
                    if (bVar.K() != null && !bVar.t0("template")) {
                        bVar.B(this);
                        return false;
                    }
                    if (bVar.P("p")) {
                        bVar.z("p");
                    }
                    bVar.f0(f, true, true);
                    return true;
                case '+':
                    bVar.B(this);
                    if (bVar.t0("template")) {
                        return false;
                    }
                    if (bVar.O().size() > 0) {
                        Element element4 = (Element) bVar.O().get(0);
                        if (glide.F()) {
                            Iterator it2 = glide.n_.iterator();
                            while (it2.hasNext()) {
                                q.b.d.d dVar2 = (q.b.d.d) it2.next();
                                if (!element4.z(dVar2.c())) {
                                    element4.j().y(dVar2);
                                }
                            }
                        }
                    }
                    return true;
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                    bVar.I0();
                    bVar.Y(f);
                    return true;
                case '-':
                    bVar.I0();
                    if (bVar.R("nobr")) {
                        bVar.B(this);
                        bVar.l("nobr");
                        bVar.I0();
                    }
                    bVar.F0(bVar.Y(f));
                    return true;
                case '.':
                    bVar.I0();
                    bVar.Y(f);
                    return true;
                case '0':
                    if (bVar.L("svg") == null) {
                        glide.I("img");
                        return bVar.k(f);
                    }
                    bVar.Y(f);
                    return true;
                case '1':
                    bVar.I0();
                    if (!bVar.e0(f).h("type").equalsIgnoreCase("hidden")) {
                        bVar.C(false);
                    }
                    return true;
                case '3':
                    if (bVar.J().T1() != Document.QuirksMode.quirks && bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.Y(f);
                    bVar.C(false);
                    bVar.X0(HtmlTreeBuilderState.InTable);
                    return true;
                case '5':
                    if (bVar.P("p")) {
                        bVar.l("p");
                    }
                    bVar.Y(f);
                    ((q.b.e.i) bVar).c.x(TokeniserState.PLAINTEXT);
                    return true;
                case '6':
                    bVar.B(this);
                    if (bVar.K() != null) {
                        return false;
                    }
                    bVar.m("form");
                    if (glide.E("action") && (K = bVar.K()) != null && glide.E("action")) {
                        K.j().x("action", glide.n_.m("action"));
                    }
                    bVar.m("hr");
                    bVar.m("label");
                    String m = glide.E("prompt") ? glide.n_.m("prompt") : "This is a searchable index. Enter search keywords: ";
                    Token.c cVar = new Token.c();
                    cVar.v(m);
                    bVar.k(cVar);
                    e eVar = new e();
                    if (glide.F()) {
                        Iterator it3 = glide.n_.iterator();
                        while (it3.hasNext()) {
                            q.b.d.d dVar3 = (q.b.d.d) it3.next();
                            if (!c.d(dVar3.c(), b.n)) {
                                eVar.y(dVar3);
                            }
                        }
                    }
                    eVar.x("name", "isindex");
                    bVar.n("input", eVar);
                    bVar.l("label");
                    bVar.m("hr");
                    bVar.l("form");
                    return true;
                case '7':
                    HtmlTreeBuilderState.b(f, bVar);
                    return true;
                default:
                    if (!glide.j(K2)) {
                        bVar.Y(f);
                    } else if (c.d(K2, b.h)) {
                        if (bVar.P("p")) {
                            bVar.l("p");
                        }
                        bVar.Y(f);
                    } else {
                        if (c.d(K2, b.g)) {
                            return bVar.D0(token, HtmlTreeBuilderState.InHead);
                        }
                        if (c.d(K2, b.l)) {
                            bVar.I0();
                            bVar.Y(f);
                            bVar.h0();
                            bVar.C(false);
                        } else if (c.d(K2, b.m)) {
                            bVar.e0(f);
                        } else {
                            if (c.d(K2, b.o)) {
                                bVar.B(this);
                                return false;
                            }
                            bVar.I0();
                            bVar.Y(f);
                            return true;
                        }
                    }
                    return true;
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                    bVar.d0(token.c());
                    return true;
                case 2:
                    bVar.B(this);
                    return false;
                case 3:
                    return g(token, bVar);
                case 4:
                    return e(token, bVar);
                case 5:
                    Token.c b = token.b();
                    if (b.w().equals(HtmlTreeBuilderState.a)) {
                        bVar.B(this);
                        return false;
                    }
                    if (bVar.D() && HtmlTreeBuilderState.d(b)) {
                        bVar.I0();
                        bVar.b0(b);
                        return true;
                    }
                    bVar.I0();
                    bVar.b0(b);
                    bVar.C(false);
                    return true;
                case 6:
                    if (bVar.W0() > 0) {
                        return bVar.D0(token, HtmlTreeBuilderState.InTemplate);
                    }
                    if (!bVar.w0(b.q)) {
                        return true;
                    }
                    bVar.B(this);
                    return true;
                default:
                    return true;
            }
        }
    },
    Text { // from class: org.jsoup.parser.HtmlTreeBuilderState.8
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.j()) {
                bVar.b0(token.b());
                return true;
            }
            if (token.m()) {
                bVar.B(this);
                bVar.y0();
                bVar.X0(bVar.x0());
                return bVar.k(token);
            }
            if (!token.n()) {
                return true;
            }
            bVar.y0();
            bVar.X0(bVar.x0());
            return true;
        }
    },
    InTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.9
        public boolean anythingElse(Token token, q.b.e.b bVar) {
            bVar.B(this);
            bVar.T0(true);
            bVar.D0(token, HtmlTreeBuilderState.InBody);
            bVar.T0(false);
            return true;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.j() && c.d(bVar.a().J(), b.B)) {
                bVar.R0();
                bVar.r0();
                bVar.X0(HtmlTreeBuilderState.InTableText);
                return bVar.k(token);
            }
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (token.l()) {
                bVar.B(this);
                return false;
            }
            if (token.o()) {
                Token.h f = token.f();
                String K = glide.K();
                if (K.equals("caption")) {
                    bVar.x();
                    bVar.h0();
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InCaption);
                } else if (K.equals("colgroup")) {
                    bVar.x();
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InColumnGroup);
                } else {
                    if (K.equals("col")) {
                        bVar.x();
                        bVar.m("colgroup");
                        return bVar.k(token);
                    }
                    if (c.d(K, b.t)) {
                        bVar.x();
                        bVar.Y(f);
                        bVar.X0(HtmlTreeBuilderState.InTableBody);
                    } else {
                        if (c.d(K, b.u)) {
                            bVar.x();
                            bVar.m("tbody");
                            return bVar.k(token);
                        }
                        if (K.equals("table")) {
                            bVar.B(this);
                            if (!bVar.X(K)) {
                                return false;
                            }
                            bVar.z0(K);
                            if (!bVar.Q0()) {
                                bVar.Y(f);
                                return true;
                            }
                            return bVar.k(token);
                        }
                        if (c.d(K, b.v)) {
                            return bVar.D0(token, HtmlTreeBuilderState.InHead);
                        }
                        if (K.equals("input")) {
                            if (glide.F() && glide.n_.m("type").equalsIgnoreCase("hidden")) {
                                bVar.e0(f);
                            } else {
                                return anythingElse(token, bVar);
                            }
                        } else if (K.equals("form")) {
                            bVar.B(this);
                            if (bVar.K() != null || bVar.t0("template")) {
                                return false;
                            }
                            bVar.f0(f, false, false);
                        } else {
                            return anythingElse(token, bVar);
                        }
                    }
                }
                return true;
            }
            if (token.n()) {
                String K2 = token.e().K();
                if (K2.equals("table")) {
                    if (!bVar.X(K2)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.z0("table");
                    bVar.Q0();
                } else {
                    if (c.d(K2, b.A)) {
                        bVar.B(this);
                        return false;
                    }
                    if (K2.equals("template")) {
                        bVar.D0(token, HtmlTreeBuilderState.InHead);
                    } else {
                        return anythingElse(token, bVar);
                    }
                }
                return true;
            }
            if (token.m()) {
                if (bVar.b("html")) {
                    bVar.B(this);
                }
                return true;
            }
            return anythingElse(token, bVar);
        }
    },
    InTableText { // from class: org.jsoup.parser.HtmlTreeBuilderState.10
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.a == Token.TokenType.Character) {
                Token.c b = token.b();
                if (b.w().equals(HtmlTreeBuilderState.a)) {
                    bVar.B(this);
                    return false;
                }
                bVar.s(b);
                return true;
            }
            if (bVar.N().size() > 0) {
                for (Token.c cVar : bVar.N()) {
                    if (!HtmlTreeBuilderState.d(cVar)) {
                        bVar.B(this);
                        if (c.d(bVar.a().J(), b.B)) {
                            bVar.T0(true);
                            bVar.D0(cVar, HtmlTreeBuilderState.InBody);
                            bVar.T0(false);
                        } else {
                            bVar.D0(cVar, HtmlTreeBuilderState.InBody);
                        }
                    } else {
                        bVar.b0(cVar);
                    }
                }
                bVar.R0();
            }
            bVar.X0(bVar.x0());
            return bVar.k(token);
        }
    },
    InCaption { // from class: org.jsoup.parser.HtmlTreeBuilderState.11
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.n() && token.e().K().equals("caption")) {
                if (!bVar.X(token.e().K())) {
                    bVar.B(this);
                    return false;
                }
                bVar.E();
                if (!bVar.b("caption")) {
                    bVar.B(this);
                }
                bVar.z0("caption");
                bVar.u();
                bVar.X0(HtmlTreeBuilderState.InTable);
                return true;
            }
            if ((token.o() && c.d(token.f().K(), b.z)) || (token.n() && token.e().K().equals("table"))) {
                bVar.B(this);
                if (bVar.l("caption")) {
                    return bVar.k(token);
                }
                return true;
            }
            if (token.n() && c.d(token.e().K(), b.K)) {
                bVar.B(this);
                return false;
            }
            return bVar.D0(token, HtmlTreeBuilderState.InBody);
        }
    },
    InColumnGroup { // from class: org.jsoup.parser.HtmlTreeBuilderState.12
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            if (!bVar.b("colgroup")) {
                bVar.B(this);
                return false;
            }
            bVar.y0();
            bVar.X0(HtmlTreeBuilderState.InTable);
            bVar.k(token);
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x008d, code lost:
        
            if (r3.equals("html") == false) goto L37;
         */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean process(org.jsoup.parser.Token r10, q.b.e.b r11) {
            /*
                r9 = this;
                boolean r0 = org.jsoup.parser.HtmlTreeBuilderState.access$100(r10)
                r1 = 1
                if (r0 == 0) goto Lf
                org.jsoup.parser.Token$c r10 = r10.b()
                r11.b0(r10)
                return r1
            Lf:
                int[] r0 = org.jsoup.parser.HtmlTreeBuilderState.a.a
                org.jsoup.parser.Token$TokenType r2 = r10.a
                int r2 = r2.ordinal()
                r0 = r0[r2]
                if (r0 == r1) goto Lc0
                r2 = 2
                if (r0 == r2) goto Lbc
                r3 = 3
                java.lang.String r4 = "html"
                r5 = 0
                java.lang.String r6 = "template"
                if (r0 == r3) goto L74
                r2 = 4
                if (r0 == r2) goto L3d
                r2 = 6
                if (r0 == r2) goto L31
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L31:
                boolean r0 = r11.b(r4)
                if (r0 == 0) goto L38
                return r1
            L38:
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L3d:
                org.jsoup.parser.Token$g r0 = r10.e()
                java.lang.String r0 = r0.K()
                r0.hashCode()
                boolean r2 = r0.equals(r6)
                if (r2 != 0) goto L6e
                java.lang.String r2 = "colgroup"
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L5b
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            L5b:
                boolean r10 = r11.b(r0)
                if (r10 != 0) goto L65
                r11.B(r9)
                return r5
            L65:
                r11.y0()
                org.jsoup.parser.HtmlTreeBuilderState r10 = org.jsoup.parser.HtmlTreeBuilderState.InTable
                r11.X0(r10)
                goto Lc7
            L6e:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                r11.D0(r10, r0)
                goto Lc7
            L74:
                org.jsoup.parser.Token$h r0 = r10.f()
                java.lang.String r3 = r0.K()
                r3.hashCode()
                r7 = -1
                int r8 = r3.hashCode()
                switch(r8) {
                    case -1321546630: goto L9b;
                    case 98688: goto L90;
                    case 3213227: goto L89;
                    default: goto L87;
                }
            L87:
                r2 = -1
                goto La3
            L89:
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto La3
                goto L87
            L90:
                java.lang.String r2 = "col"
                boolean r2 = r3.equals(r2)
                if (r2 != 0) goto L99
                goto L87
            L99:
                r2 = 1
                goto La3
            L9b:
                boolean r2 = r3.equals(r6)
                if (r2 != 0) goto La2
                goto L87
            La2:
                r2 = 0
            La3:
                switch(r2) {
                    case 0: goto Lb6;
                    case 1: goto Lb2;
                    case 2: goto Lab;
                    default: goto La6;
                }
            La6:
                boolean r10 = r9.anythingElse(r10, r11)
                return r10
            Lab:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InBody
                boolean r10 = r11.D0(r10, r0)
                return r10
            Lb2:
                r11.e0(r0)
                goto Lc7
            Lb6:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                r11.D0(r10, r0)
                goto Lc7
            Lbc:
                r11.B(r9)
                goto Lc7
            Lc0:
                org.jsoup.parser.Token$d r10 = r10.c()
                r11.d0(r10)
            Lc7:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.AnonymousClass12.process(org.jsoup.parser.Token, q.b.e.b):boolean");
        }
    },
    InTableBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.13
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            return bVar.D0(token, HtmlTreeBuilderState.InTable);
        }

        public final boolean e(Token token, q.b.e.b bVar) {
            if (!bVar.X("tbody") && !bVar.X("thead") && !bVar.R("tfoot")) {
                bVar.B(this);
                return false;
            }
            bVar.w();
            bVar.l(bVar.a().J());
            return bVar.k(token);
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            int i = a.a[token.a.ordinal()];
            if (i == 3) {
                Token.h f = token.f();
                String K = glide.K();
                if (K.equals("tr")) {
                    bVar.w();
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InRow);
                    return true;
                }
                if (c.d(K, b.w)) {
                    bVar.B(this);
                    bVar.m("tr");
                    return bVar.k(f);
                }
                if (c.d(K, b.C)) {
                    return e(token, bVar);
                }
                return anythingElse(token, bVar);
            }
            if (i != 4) {
                return anythingElse(token, bVar);
            }
            String K2 = token.e().K();
            if (c.d(K2, b.I)) {
                if (!bVar.X(K2)) {
                    bVar.B(this);
                    return false;
                }
                bVar.w();
                bVar.y0();
                bVar.X0(HtmlTreeBuilderState.InTable);
                return true;
            }
            if (K2.equals("table")) {
                return e(token, bVar);
            }
            if (c.d(K2, b.D)) {
                bVar.B(this);
                return false;
            }
            return anythingElse(token, bVar);
        }
    },
    InRow { // from class: org.jsoup.parser.HtmlTreeBuilderState.14
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            return bVar.D0(token, HtmlTreeBuilderState.InTable);
        }

        public final boolean e(Token token, q.b.e.i iVar) {
            if (iVar.l("tr")) {
                return iVar.k(token);
            }
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.o()) {
                Token.h f = token.f();
                String K = glide.K();
                if (c.d(K, b.w)) {
                    bVar.y();
                    bVar.Y(f);
                    bVar.X0(HtmlTreeBuilderState.InCell);
                    bVar.h0();
                    return true;
                }
                if (c.d(K, b.E)) {
                    return e(token, bVar);
                }
                return anythingElse(token, bVar);
            }
            if (token.n()) {
                String K2 = token.e().K();
                if (K2.equals("tr")) {
                    if (!bVar.X(K2)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.y();
                    bVar.y0();
                    bVar.X0(HtmlTreeBuilderState.InTableBody);
                    return true;
                }
                if (K2.equals("table")) {
                    return e(token, bVar);
                }
                if (c.d(K2, b.t)) {
                    if (bVar.X(K2) && bVar.X("tr")) {
                        bVar.y();
                        bVar.y0();
                        bVar.X0(HtmlTreeBuilderState.InTableBody);
                        return true;
                    }
                    bVar.B(this);
                    return false;
                }
                if (c.d(K2, b.F)) {
                    bVar.B(this);
                    return false;
                }
                return anythingElse(token, bVar);
            }
            return anythingElse(token, bVar);
        }
    },
    InCell { // from class: org.jsoup.parser.HtmlTreeBuilderState.15
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            return bVar.D0(token, HtmlTreeBuilderState.InBody);
        }

        public final void e(q.b.e.b bVar) {
            if (bVar.X("td")) {
                bVar.l("td");
            } else {
                bVar.l("th");
            }
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.n()) {
                String K = token.e().K();
                if (c.d(K, b.w)) {
                    if (!bVar.X(K)) {
                        bVar.B(this);
                        bVar.X0(HtmlTreeBuilderState.InRow);
                        return false;
                    }
                    bVar.E();
                    if (!bVar.b(K)) {
                        bVar.B(this);
                    }
                    bVar.z0(K);
                    bVar.u();
                    bVar.X0(HtmlTreeBuilderState.InRow);
                    return true;
                }
                if (c.d(K, b.x)) {
                    bVar.B(this);
                    return false;
                }
                if (c.d(K, b.y)) {
                    if (!bVar.X(K)) {
                        bVar.B(this);
                        return false;
                    }
                    e(bVar);
                    return bVar.k(token);
                }
                return anythingElse(token, bVar);
            }
            if (token.o() && c.d(token.f().K(), b.z)) {
                if (!bVar.X("td") && !bVar.X("th")) {
                    bVar.B(this);
                    return false;
                }
                e(bVar);
                return bVar.k(token);
            }
            return anythingElse(token, bVar);
        }
    },
    InSelect { // from class: org.jsoup.parser.HtmlTreeBuilderState.16
        public final boolean anythingElse(Token token, q.b.e.b bVar) {
            bVar.B(this);
            return false;
        }

        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                    bVar.d0(token.c());
                    return true;
                case 2:
                    bVar.B(this);
                    return false;
                case 3:
                    Token.h f = token.f();
                    String K = glide.K();
                    if (K.equals("html")) {
                        return bVar.D0(f, HtmlTreeBuilderState.InBody);
                    }
                    if (K.equals("option")) {
                        if (bVar.b("option")) {
                            bVar.l("option");
                        }
                        bVar.Y(f);
                    } else if (K.equals("optgroup")) {
                        if (bVar.b("option")) {
                            bVar.l("option");
                        }
                        if (bVar.b("optgroup")) {
                            bVar.l("optgroup");
                        }
                        bVar.Y(f);
                    } else {
                        if (K.equals("select")) {
                            bVar.B(this);
                            return bVar.l("select");
                        }
                        if (c.d(K, b.G)) {
                            bVar.B(this);
                            if (!bVar.U("select")) {
                                return false;
                            }
                            bVar.l("select");
                            return bVar.k(f);
                        }
                        if (!K.equals("script") && !K.equals("template")) {
                            return anythingElse(token, bVar);
                        }
                        return bVar.D0(token, HtmlTreeBuilderState.InHead);
                    }
                    return true;
                case 4:
                    String K2 = token.e().K();
                    K2.hashCode();
                    char c = 65535;
                    switch (K2.hashCode()) {
                        case -1321546630:
                            if (K2.equals("template")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1010136971:
                            if (K2.equals("option")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -906021636:
                            if (K2.equals("select")) {
                                c = 2;
                                break;
                            }
                            break;
                        case -80773204:
                            if (K2.equals("optgroup")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            return bVar.D0(token, HtmlTreeBuilderState.InHead);
                        case 1:
                            if (bVar.b("option")) {
                                bVar.y0();
                            } else {
                                bVar.B(this);
                            }
                            return true;
                        case 2:
                            if (!bVar.U(K2)) {
                                bVar.B(this);
                                return false;
                            }
                            bVar.z0(K2);
                            bVar.Q0();
                            return true;
                        case 3:
                            if (bVar.b("option") && bVar.r(bVar.a()) != null && bVar.r(bVar.a()).J().equals("optgroup")) {
                                bVar.l("option");
                            }
                            if (bVar.b("optgroup")) {
                                bVar.y0();
                            } else {
                                bVar.B(this);
                            }
                            return true;
                        default:
                            return anythingElse(token, bVar);
                    }
                case 5:
                    Token.c b = token.b();
                    if (b.w().equals(HtmlTreeBuilderState.a)) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.b0(b);
                    return true;
                case 6:
                    if (!bVar.b("html")) {
                        bVar.B(this);
                    }
                    return true;
                default:
                    return anythingElse(token, bVar);
            }
        }
    },
    InSelectInTable { // from class: org.jsoup.parser.HtmlTreeBuilderState.17
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.o() && c.d(token.f().K(), b.H)) {
                bVar.B(this);
                bVar.z0("select");
                bVar.Q0();
                return bVar.k(token);
            }
            if (token.n() && c.d(token.e().K(), b.H)) {
                bVar.B(this);
                if (!bVar.X(token.e().K())) {
                    return false;
                }
                bVar.z0("select");
                bVar.Q0();
                return bVar.k(token);
            }
            return bVar.D0(token, HtmlTreeBuilderState.InSelect);
        }
    },
    InTemplate { // from class: org.jsoup.parser.HtmlTreeBuilderState.18
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            switch (a.a[token.a.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    bVar.D0(token, HtmlTreeBuilderState.InBody);
                    return true;
                case 3:
                    String K = token.f().K();
                    if (c.d(K, b.L)) {
                        bVar.D0(token, HtmlTreeBuilderState.InHead);
                        return true;
                    }
                    if (c.d(K, b.M)) {
                        bVar.B0();
                        HtmlTreeBuilderState htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
                        bVar.G0(htmlTreeBuilderState);
                        bVar.X0(htmlTreeBuilderState);
                        return bVar.k(token);
                    }
                    if (K.equals("col")) {
                        bVar.B0();
                        HtmlTreeBuilderState htmlTreeBuilderState2 = HtmlTreeBuilderState.InColumnGroup;
                        bVar.G0(htmlTreeBuilderState2);
                        bVar.X0(htmlTreeBuilderState2);
                        return bVar.k(token);
                    }
                    if (K.equals("tr")) {
                        bVar.B0();
                        HtmlTreeBuilderState htmlTreeBuilderState3 = HtmlTreeBuilderState.InTableBody;
                        bVar.G0(htmlTreeBuilderState3);
                        bVar.X0(htmlTreeBuilderState3);
                        return bVar.k(token);
                    }
                    if (!K.equals("td") && !K.equals("th")) {
                        bVar.B0();
                        HtmlTreeBuilderState htmlTreeBuilderState4 = HtmlTreeBuilderState.InBody;
                        bVar.G0(htmlTreeBuilderState4);
                        bVar.X0(htmlTreeBuilderState4);
                        return bVar.k(token);
                    }
                    bVar.B0();
                    HtmlTreeBuilderState htmlTreeBuilderState5 = HtmlTreeBuilderState.InRow;
                    bVar.G0(htmlTreeBuilderState5);
                    bVar.X0(htmlTreeBuilderState5);
                    return bVar.k(token);
                case 4:
                    if (token.e().K().equals("template")) {
                        bVar.D0(token, HtmlTreeBuilderState.InHead);
                        return true;
                    }
                    bVar.B(this);
                    return false;
                case 6:
                    if (!bVar.t0("template")) {
                        return true;
                    }
                    bVar.B(this);
                    bVar.z0("template");
                    bVar.u();
                    bVar.B0();
                    bVar.Q0();
                    if (bVar.V0() == HtmlTreeBuilderState.InTemplate || bVar.W0() >= 12) {
                        return true;
                    }
                    return bVar.k(token);
                default:
                    return true;
            }
        }
    },
    AfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.19
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                Element L = bVar.L("html");
                if (L != null) {
                    bVar.c0(token.b(), L);
                    return true;
                }
                bVar.D0(token, HtmlTreeBuilderState.InBody);
                return true;
            }
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (token.l()) {
                bVar.B(this);
                return false;
            }
            if (token.o() && token.f().K().equals("html")) {
                return bVar.D0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.n() && token.e().K().equals("html")) {
                if (bVar.m0()) {
                    bVar.B(this);
                    return false;
                }
                bVar.X0(HtmlTreeBuilderState.AfterAfterBody);
                return true;
            }
            if (token.m()) {
                return true;
            }
            bVar.B(this);
            bVar.P0();
            return bVar.k(token);
        }
    },
    InFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.20
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                bVar.b0(token.b());
            } else if (token.k()) {
                bVar.d0(token.c());
            } else {
                if (token.l()) {
                    bVar.B(this);
                    return false;
                }
                if (token.o()) {
                    Token.h f = token.f();
                    String K = glide.K();
                    K.hashCode();
                    char c = 65535;
                    switch (K.hashCode()) {
                        case -1644953643:
                            if (K.equals("frameset")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 3213227:
                            if (K.equals("html")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 97692013:
                            if (K.equals("frame")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1192721831:
                            if (K.equals("noframes")) {
                                c = 3;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            bVar.Y(f);
                            break;
                        case 1:
                            return bVar.D0(f, HtmlTreeBuilderState.InBody);
                        case 2:
                            bVar.e0(f);
                            break;
                        case 3:
                            return bVar.D0(f, HtmlTreeBuilderState.InHead);
                        default:
                            bVar.B(this);
                            return false;
                    }
                } else if (token.n() && token.e().K().equals("frameset")) {
                    if (bVar.b("html")) {
                        bVar.B(this);
                        return false;
                    }
                    bVar.y0();
                    if (!bVar.m0() && !bVar.b("frameset")) {
                        bVar.X0(HtmlTreeBuilderState.AfterFrameset);
                    }
                } else if (token.m()) {
                    if (!bVar.b("html")) {
                        bVar.B(this);
                    }
                } else {
                    bVar.B(this);
                    return false;
                }
            }
            return true;
        }
    },
    AfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.21
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (HtmlTreeBuilderState.d(token)) {
                bVar.b0(token.b());
                return true;
            }
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (token.l()) {
                bVar.B(this);
                return false;
            }
            if (token.o() && token.f().K().equals("html")) {
                return bVar.D0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.n() && token.e().K().equals("html")) {
                bVar.X0(HtmlTreeBuilderState.AfterAfterFrameset);
                return true;
            }
            if (token.o() && token.f().K().equals("noframes")) {
                return bVar.D0(token, HtmlTreeBuilderState.InHead);
            }
            if (token.m()) {
                return true;
            }
            bVar.B(this);
            return false;
        }
    },
    AfterAfterBody { // from class: org.jsoup.parser.HtmlTreeBuilderState.22
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (!token.l() && (!token.o() || !token.f().K().equals("html"))) {
                if (HtmlTreeBuilderState.d(token)) {
                    bVar.c0(token.b(), bVar.J());
                    return true;
                }
                if (token.m()) {
                    return true;
                }
                bVar.B(this);
                bVar.P0();
                return bVar.k(token);
            }
            return bVar.D0(token, HtmlTreeBuilderState.InBody);
        }
    },
    AfterAfterFrameset { // from class: org.jsoup.parser.HtmlTreeBuilderState.23
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            if (token.k()) {
                bVar.d0(token.c());
                return true;
            }
            if (!token.l() && !HtmlTreeBuilderState.d(token) && (!token.o() || !token.f().K().equals("html"))) {
                if (token.m()) {
                    return true;
                }
                if (token.o() && token.f().K().equals("noframes")) {
                    return bVar.D0(token, HtmlTreeBuilderState.InHead);
                }
                bVar.B(this);
                return false;
            }
            return bVar.D0(token, HtmlTreeBuilderState.InBody);
        }
    },
    ForeignContent { // from class: org.jsoup.parser.HtmlTreeBuilderState.24
        @Override // org.jsoup.parser.HtmlTreeBuilderState
        public boolean process(Token token, q.b.e.b bVar) {
            return true;
        }
    };

    public static final String a = String.valueOf((char) 0);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            a = iArr;
            try {
                iArr[Token.TokenType.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Token.TokenType.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Token.TokenType.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Token.TokenType.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Token.TokenType.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
    public static final class b {
        public static final String[] a = {"base", "basefont", "bgsound", "command", "link"};
        public static final String[] b = {"noframes", "style"};
        public static final String[] c = {"body", "br", "html"};
        public static final String[] d = {"body", "br", "html"};
        public static final String[] e = {"body", "br", "head", "html"};
        public static final String[] f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};
        public static final String[] g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", "title"};
        public static final String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", SocializeProtocolConstants.SUMMARY, "ul"};
        public static final String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
        public static final String[] j = {"address", "div", "p"};
        public static final String[] k = {"dd", SocializeProtocolConstants.PROTOCOL_KEY_DT};
        public static final String[] l = {"applet", "marquee", "object"};
        public static final String[] m = {"param", "source", "track"};
        public static final String[] n = {"action", "name", "prompt"};
        public static final String[] o = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] p = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", SocializeProtocolConstants.SUMMARY, "ul"};
        public static final String[] q = {"body", "dd", SocializeProtocolConstants.PROTOCOL_KEY_DT, "html", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] r = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
        public static final String[] s = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] t = {"tbody", "tfoot", "thead"};
        public static final String[] u = {"td", "th", "tr"};
        public static final String[] v = {"script", "style", "template"};
        public static final String[] w = {"td", "th"};
        public static final String[] x = {"body", "caption", "col", "colgroup", "html"};
        public static final String[] y = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] z = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] A = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] B = {"table", "tbody", "tfoot", "thead", "tr"};
        public static final String[] C = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        public static final String[] D = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        public static final String[] E = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        public static final String[] F = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        public static final String[] G = {"input", "keygen", "textarea"};
        public static final String[] H = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] I = {"tbody", "tfoot", "thead"};
        public static final String[] J = {"head", "noscript"};
        public static final String[] K = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        public static final String[] L = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", "title"};
        public static final String[] M = {"caption", "colgroup", "tbody", "tfoot", "thead"};
    }

    public static void b(Token.h hVar, q.b.e.b bVar) {
        ((q.b.e.i) bVar).c.x(TokeniserState.Rawtext);
        bVar.r0();
        bVar.X0(Text);
        bVar.Y(hVar);
    }

    public static void c(Token.h hVar, q.b.e.b bVar) {
        ((q.b.e.i) bVar).c.x(TokeniserState.Rcdata);
        bVar.r0();
        bVar.X0(Text);
        bVar.Y(hVar);
    }

    public static boolean d(Token token) {
        if (token.j()) {
            return c.f(token.b().w());
        }
        return false;
    }

    public abstract boolean process(Token token, q.b.e.b bVar);
}
