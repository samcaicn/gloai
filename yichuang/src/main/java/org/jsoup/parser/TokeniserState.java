package org.jsoup.parser;

import org.jsoup.parser.Token;
import q.b.e.a;
import q.b.e.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public enum TokeniserState {
    Data { // from class: org.jsoup.parser.TokeniserState.1
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                hVar.k(aVar.g());
            } else {
                if (v == '&') {
                    hVar.a(TokeniserState.CharacterReferenceInData);
                    return;
                }
                if (v == '<') {
                    hVar.a(TokeniserState.TagOpen);
                } else if (v != 65535) {
                    hVar.l(aVar.i());
                } else {
                    hVar.n(new Token.f());
                }
            }
        }
    },
    CharacterReferenceInData { // from class: org.jsoup.parser.TokeniserState.2
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.d(hVar, TokeniserState.Data);
        }
    },
    Rcdata { // from class: org.jsoup.parser.TokeniserState.3
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                aVar.a();
                hVar.k((char) 65533);
            } else {
                if (v == '&') {
                    hVar.a(TokeniserState.CharacterReferenceInRcdata);
                    return;
                }
                if (v == '<') {
                    hVar.a(TokeniserState.RcdataLessthanSign);
                } else if (v != 65535) {
                    hVar.l(aVar.i());
                } else {
                    hVar.n(new Token.f());
                }
            }
        }
    },
    CharacterReferenceInRcdata { // from class: org.jsoup.parser.TokeniserState.4
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.d(hVar, TokeniserState.Rcdata);
        }
    },
    Rawtext { // from class: org.jsoup.parser.TokeniserState.5
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.f(hVar, aVar, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData { // from class: org.jsoup.parser.TokeniserState.6
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.f(hVar, aVar, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT { // from class: org.jsoup.parser.TokeniserState.7
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                aVar.a();
                hVar.k((char) 65533);
            } else if (v != 65535) {
                hVar.l(aVar.p((char) 0));
            } else {
                hVar.n(new Token.f());
            }
        }
    },
    TagOpen { // from class: org.jsoup.parser.TokeniserState.8
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == '!') {
                hVar.a(TokeniserState.MarkupDeclarationOpen);
                return;
            }
            if (v == '/') {
                hVar.a(TokeniserState.EndTagOpen);
                return;
            }
            if (v != '?') {
                if (aVar.K()) {
                    hVar.i(true);
                    hVar.x(TokeniserState.TagName);
                    return;
                } else {
                    hVar.u(this);
                    hVar.k('<');
                    hVar.x(TokeniserState.Data);
                    return;
                }
            }
            hVar.f();
            hVar.x(TokeniserState.BogusComment);
        }
    },
    EndTagOpen { // from class: org.jsoup.parser.TokeniserState.9
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.x()) {
                hVar.s(this);
                hVar.l("</");
                hVar.x(TokeniserState.Data);
            } else if (aVar.K()) {
                hVar.i(false);
                hVar.x(TokeniserState.TagName);
            } else if (aVar.G('>')) {
                hVar.u(this);
                hVar.a(TokeniserState.Data);
            } else {
                hVar.u(this);
                hVar.f();
                hVar.n.u('/');
                hVar.x(TokeniserState.BogusComment);
            }
        }
    },
    TagName { // from class: org.jsoup.parser.TokeniserState.10
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            hVar.k.A(aVar.o());
            char g = aVar.g();
            if (g == 0) {
                hVar.k.A(TokeniserState.a);
                return;
            }
            if (g != ' ') {
                if (g != '/') {
                    if (g == '<') {
                        aVar.W();
                        hVar.u(this);
                    } else if (g != '>') {
                        if (g == 65535) {
                            hVar.s(this);
                            hVar.x(TokeniserState.Data);
                            return;
                        } else if (g != '\t' && g != '\n' && g != '\f' && g != '\r') {
                            hVar.k.z(g);
                            return;
                        }
                    }
                    hVar.r();
                    hVar.x(TokeniserState.Data);
                    return;
                }
                hVar.x(TokeniserState.SelfClosingStartTag);
                return;
            }
            hVar.x(TokeniserState.BeforeAttributeName);
        }
    },
    RcdataLessthanSign { // from class: org.jsoup.parser.TokeniserState.11
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.G('/')) {
                hVar.j();
                hVar.a(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (aVar.S() && aVar.K() && hVar.b() != null && !aVar.u(hVar.c())) {
                Token.i i = hVar.i(false);
                i.I(hVar.b());
                hVar.k = i;
                hVar.r();
                hVar.x(TokeniserState.TagOpen);
                return;
            }
            hVar.l("<");
            hVar.x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagOpen { // from class: org.jsoup.parser.TokeniserState.12
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.K()) {
                hVar.i(false);
                hVar.k.z(aVar.v());
                hVar.h.append(aVar.v());
                hVar.a(TokeniserState.RCDATAEndTagName);
                return;
            }
            hVar.l("</");
            hVar.x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName { // from class: org.jsoup.parser.TokeniserState.13
        public final void g(h hVar, a aVar) {
            hVar.l("</");
            hVar.m(hVar.h);
            aVar.W();
            hVar.x(TokeniserState.Rcdata);
        }

        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.K()) {
                String l = aVar.l();
                hVar.k.A(l);
                hVar.h.append(l);
                return;
            }
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                if (hVar.v()) {
                    hVar.x(TokeniserState.BeforeAttributeName);
                    return;
                } else {
                    g(hVar, aVar);
                    return;
                }
            }
            if (g == '/') {
                if (hVar.v()) {
                    hVar.x(TokeniserState.SelfClosingStartTag);
                    return;
                } else {
                    g(hVar, aVar);
                    return;
                }
            }
            if (g != '>') {
                g(hVar, aVar);
            } else if (hVar.v()) {
                hVar.r();
                hVar.x(TokeniserState.Data);
            } else {
                g(hVar, aVar);
            }
        }
    },
    RawtextLessthanSign { // from class: org.jsoup.parser.TokeniserState.14
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.G('/')) {
                hVar.j();
                hVar.a(TokeniserState.RawtextEndTagOpen);
            } else {
                hVar.k('<');
                hVar.x(TokeniserState.Rawtext);
            }
        }
    },
    RawtextEndTagOpen { // from class: org.jsoup.parser.TokeniserState.15
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.e(hVar, aVar, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName { // from class: org.jsoup.parser.TokeniserState.16
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.c(hVar, aVar, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign { // from class: org.jsoup.parser.TokeniserState.17
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '!') {
                hVar.l("<!");
                hVar.x(TokeniserState.ScriptDataEscapeStart);
                return;
            }
            if (g == '/') {
                hVar.j();
                hVar.x(TokeniserState.ScriptDataEndTagOpen);
            } else if (g != 65535) {
                hVar.l("<");
                aVar.W();
                hVar.x(TokeniserState.ScriptData);
            } else {
                hVar.l("<");
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    ScriptDataEndTagOpen { // from class: org.jsoup.parser.TokeniserState.18
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.e(hVar, aVar, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName { // from class: org.jsoup.parser.TokeniserState.19
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.c(hVar, aVar, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart { // from class: org.jsoup.parser.TokeniserState.20
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.G('-')) {
                hVar.k('-');
                hVar.a(TokeniserState.ScriptDataEscapeStartDash);
            } else {
                hVar.x(TokeniserState.ScriptData);
            }
        }
    },
    ScriptDataEscapeStartDash { // from class: org.jsoup.parser.TokeniserState.21
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.G('-')) {
                hVar.k('-');
                hVar.a(TokeniserState.ScriptDataEscapedDashDash);
            } else {
                hVar.x(TokeniserState.ScriptData);
            }
        }
    },
    ScriptDataEscaped { // from class: org.jsoup.parser.TokeniserState.22
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.x()) {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                aVar.a();
                hVar.k((char) 65533);
            } else if (v == '-') {
                hVar.k('-');
                hVar.a(TokeniserState.ScriptDataEscapedDash);
            } else if (v != '<') {
                hVar.l(aVar.r(new char[]{'-', '<', 0}));
            } else {
                hVar.a(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash { // from class: org.jsoup.parser.TokeniserState.23
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.x()) {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k((char) 65533);
                hVar.x(TokeniserState.ScriptDataEscaped);
            } else if (g == '-') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataEscapedDashDash);
            } else if (g != '<') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataEscaped);
            } else {
                hVar.x(TokeniserState.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.24
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.x()) {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k((char) 65533);
                hVar.x(TokeniserState.ScriptDataEscaped);
            } else {
                if (g == '-') {
                    hVar.k(g);
                    return;
                }
                if (g == '<') {
                    hVar.x(TokeniserState.ScriptDataEscapedLessthanSign);
                } else if (g != '>') {
                    hVar.k(g);
                    hVar.x(TokeniserState.ScriptDataEscaped);
                } else {
                    hVar.k(g);
                    hVar.x(TokeniserState.ScriptData);
                }
            }
        }
    },
    ScriptDataEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.25
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.K()) {
                hVar.j();
                hVar.h.append(aVar.v());
                hVar.l("<");
                hVar.k(aVar.v());
                hVar.a(TokeniserState.ScriptDataDoubleEscapeStart);
                return;
            }
            if (aVar.G('/')) {
                hVar.j();
                hVar.a(TokeniserState.ScriptDataEscapedEndTagOpen);
            } else {
                hVar.k('<');
                hVar.x(TokeniserState.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen { // from class: org.jsoup.parser.TokeniserState.26
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.K()) {
                hVar.i(false);
                hVar.k.z(aVar.v());
                hVar.h.append(aVar.v());
                hVar.a(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            hVar.l("</");
            hVar.x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName { // from class: org.jsoup.parser.TokeniserState.27
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.c(hVar, aVar, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart { // from class: org.jsoup.parser.TokeniserState.28
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.b(hVar, aVar, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped { // from class: org.jsoup.parser.TokeniserState.29
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                aVar.a();
                hVar.k((char) 65533);
            } else if (v == '-') {
                hVar.k(v);
                hVar.a(TokeniserState.ScriptDataDoubleEscapedDash);
            } else if (v == '<') {
                hVar.k(v);
                hVar.a(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (v != 65535) {
                hVar.l(aVar.r(new char[]{'-', '<', 0}));
            } else {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDash { // from class: org.jsoup.parser.TokeniserState.30
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k((char) 65533);
                hVar.x(TokeniserState.ScriptDataDoubleEscaped);
            } else if (g == '-') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataDoubleEscapedDashDash);
            } else if (g == '<') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (g != 65535) {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDashDash { // from class: org.jsoup.parser.TokeniserState.31
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k((char) 65533);
                hVar.x(TokeniserState.ScriptDataDoubleEscaped);
                return;
            }
            if (g == '-') {
                hVar.k(g);
                return;
            }
            if (g == '<') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataDoubleEscapedLessthanSign);
            } else if (g == '>') {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptData);
            } else if (g != 65535) {
                hVar.k(g);
                hVar.x(TokeniserState.ScriptDataDoubleEscaped);
            } else {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign { // from class: org.jsoup.parser.TokeniserState.32
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.G('/')) {
                hVar.k('/');
                hVar.j();
                hVar.a(TokeniserState.ScriptDataDoubleEscapeEnd);
                return;
            }
            hVar.x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd { // from class: org.jsoup.parser.TokeniserState.33
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            TokeniserState.b(hVar, aVar, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName { // from class: org.jsoup.parser.TokeniserState.34
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                aVar.W();
                hVar.u(this);
                hVar.k.J();
                hVar.x(TokeniserState.AttributeName);
                return;
            }
            if (g != ' ') {
                if (g != '\"' && g != '\'') {
                    if (g == '/') {
                        hVar.x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (g == 65535) {
                        hVar.s(this);
                        hVar.x(TokeniserState.Data);
                        return;
                    }
                    if (g == '\t' || g == '\n' || g == '\f' || g == '\r') {
                        return;
                    }
                    switch (g) {
                        case '<':
                            aVar.W();
                            hVar.u(this);
                            break;
                        case '=':
                            break;
                        case '>':
                            break;
                        default:
                            hVar.k.J();
                            aVar.W();
                            hVar.x(TokeniserState.AttributeName);
                            return;
                    }
                    hVar.r();
                    hVar.x(TokeniserState.Data);
                    return;
                }
                hVar.u(this);
                hVar.k.J();
                hVar.k.u(g);
                hVar.x(TokeniserState.AttributeName);
            }
        }
    },
    AttributeName { // from class: org.jsoup.parser.TokeniserState.35
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            hVar.k.v(aVar.s(TokeniserState.attributeNameCharsSorted));
            char g = aVar.g();
            if (g != '\t' && g != '\n' && g != '\f' && g != '\r' && g != ' ') {
                if (g != '\"' && g != '\'') {
                    if (g == '/') {
                        hVar.x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (g != 65535) {
                        switch (g) {
                            case '<':
                                break;
                            case '=':
                                hVar.x(TokeniserState.BeforeAttributeValue);
                                return;
                            case '>':
                                hVar.r();
                                hVar.x(TokeniserState.Data);
                                return;
                            default:
                                hVar.k.u(g);
                                return;
                        }
                    } else {
                        hVar.s(this);
                        hVar.x(TokeniserState.Data);
                        return;
                    }
                }
                hVar.u(this);
                hVar.k.u(g);
                return;
            }
            hVar.x(TokeniserState.AfterAttributeName);
        }
    },
    AfterAttributeName { // from class: org.jsoup.parser.TokeniserState.36
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k.u((char) 65533);
                hVar.x(TokeniserState.AttributeName);
                return;
            }
            if (g != ' ') {
                if (g != '\"' && g != '\'') {
                    if (g == '/') {
                        hVar.x(TokeniserState.SelfClosingStartTag);
                        return;
                    }
                    if (g == 65535) {
                        hVar.s(this);
                        hVar.x(TokeniserState.Data);
                        return;
                    }
                    if (g == '\t' || g == '\n' || g == '\f' || g == '\r') {
                        return;
                    }
                    switch (g) {
                        case '<':
                            break;
                        case '=':
                            hVar.x(TokeniserState.BeforeAttributeValue);
                            return;
                        case '>':
                            hVar.r();
                            hVar.x(TokeniserState.Data);
                            return;
                        default:
                            hVar.k.J();
                            aVar.W();
                            hVar.x(TokeniserState.AttributeName);
                            return;
                    }
                }
                hVar.u(this);
                hVar.k.J();
                hVar.k.u(g);
                hVar.x(TokeniserState.AttributeName);
            }
        }
    },
    BeforeAttributeValue { // from class: org.jsoup.parser.TokeniserState.37
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k.w((char) 65533);
                hVar.x(TokeniserState.AttributeValue_unquoted);
                return;
            }
            if (g != ' ') {
                if (g != '\"') {
                    if (g != '`') {
                        if (g == 65535) {
                            hVar.s(this);
                            hVar.r();
                            hVar.x(TokeniserState.Data);
                            return;
                        }
                        if (g == '\t' || g == '\n' || g == '\f' || g == '\r') {
                            return;
                        }
                        if (g == '&') {
                            aVar.W();
                            hVar.x(TokeniserState.AttributeValue_unquoted);
                            return;
                        }
                        if (g != '\'') {
                            switch (g) {
                                case '<':
                                case '=':
                                    break;
                                case '>':
                                    hVar.u(this);
                                    hVar.r();
                                    hVar.x(TokeniserState.Data);
                                    return;
                                default:
                                    aVar.W();
                                    hVar.x(TokeniserState.AttributeValue_unquoted);
                                    return;
                            }
                        } else {
                            hVar.x(TokeniserState.AttributeValue_singleQuoted);
                            return;
                        }
                    }
                    hVar.u(this);
                    hVar.k.w(g);
                    hVar.x(TokeniserState.AttributeValue_unquoted);
                    return;
                }
                hVar.x(TokeniserState.AttributeValue_doubleQuoted);
            }
        }
    },
    AttributeValue_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.38
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            String h = aVar.h(false);
            if (h.length() > 0) {
                hVar.k.x(h);
            } else {
                hVar.k.M();
            }
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k.w((char) 65533);
                return;
            }
            if (g == '\"') {
                hVar.x(TokeniserState.AfterAttributeValue_quoted);
                return;
            }
            if (g != '&') {
                if (g != 65535) {
                    hVar.k.w(g);
                    return;
                } else {
                    hVar.s(this);
                    hVar.x(TokeniserState.Data);
                    return;
                }
            }
            int[] e = hVar.e('\"', true);
            if (e != null) {
                hVar.k.y(e);
            } else {
                hVar.k.w('&');
            }
        }
    },
    AttributeValue_singleQuoted { // from class: org.jsoup.parser.TokeniserState.39
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            String h = aVar.h(true);
            if (h.length() > 0) {
                hVar.k.x(h);
            } else {
                hVar.k.M();
            }
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.k.w((char) 65533);
                return;
            }
            if (g == 65535) {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != '&') {
                if (g != '\'') {
                    hVar.k.w(g);
                    return;
                } else {
                    hVar.x(TokeniserState.AfterAttributeValue_quoted);
                    return;
                }
            }
            int[] e = hVar.e('\'', true);
            if (e != null) {
                hVar.k.y(e);
            } else {
                hVar.k.w('&');
            }
        }
    },
    AttributeValue_unquoted { // from class: org.jsoup.parser.TokeniserState.40
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            String s = aVar.s(TokeniserState.attributeValueUnquoted);
            if (s.length() > 0) {
                hVar.k.x(s);
            }
            char g = aVar.g();
            if (g != 0) {
                if (g != ' ') {
                    if (g != '\"' && g != '`') {
                        if (g == 65535) {
                            hVar.s(this);
                            hVar.x(TokeniserState.Data);
                            return;
                        }
                        if (g != '\t' && g != '\n' && g != '\f' && g != '\r') {
                            if (g == '&') {
                                int[] e = hVar.e('>', true);
                                if (e != null) {
                                    hVar.k.y(e);
                                    return;
                                } else {
                                    hVar.k.w('&');
                                    return;
                                }
                            }
                            if (g != '\'') {
                                switch (g) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        hVar.r();
                                        hVar.x(TokeniserState.Data);
                                        return;
                                    default:
                                        hVar.k.w(g);
                                        return;
                                }
                            }
                        }
                    }
                    hVar.u(this);
                    hVar.k.w(g);
                    return;
                }
                hVar.x(TokeniserState.BeforeAttributeName);
                return;
            }
            hVar.u(this);
            hVar.k.w((char) 65533);
        }
    },
    AfterAttributeValue_quoted { // from class: org.jsoup.parser.TokeniserState.41
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                hVar.x(TokeniserState.BeforeAttributeName);
                return;
            }
            if (g == '/') {
                hVar.x(TokeniserState.SelfClosingStartTag);
                return;
            }
            if (g == '>') {
                hVar.r();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                aVar.W();
                hVar.u(this);
                hVar.x(TokeniserState.BeforeAttributeName);
            } else {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    SelfClosingStartTag { // from class: org.jsoup.parser.TokeniserState.42
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '>') {
                hVar.k.m = true;
                hVar.r();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                aVar.W();
                hVar.u(this);
                hVar.x(TokeniserState.BeforeAttributeName);
            } else {
                hVar.s(this);
                hVar.x(TokeniserState.Data);
            }
        }
    },
    BogusComment { // from class: org.jsoup.parser.TokeniserState.43
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            hVar.n.v(aVar.p('>'));
            char v = aVar.v();
            if (v == '>' || v == 65535) {
                aVar.g();
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    MarkupDeclarationOpen { // from class: org.jsoup.parser.TokeniserState.44
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.E("--")) {
                hVar.g();
                hVar.x(TokeniserState.CommentStart);
            } else {
                if (aVar.F("DOCTYPE")) {
                    hVar.x(TokeniserState.Doctype);
                    return;
                }
                if (aVar.E("[CDATA[")) {
                    hVar.j();
                    hVar.x(TokeniserState.CdataSection);
                } else {
                    hVar.u(this);
                    hVar.f();
                    hVar.x(TokeniserState.BogusComment);
                }
            }
        }
    },
    CommentStart { // from class: org.jsoup.parser.TokeniserState.45
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.n.u((char) 65533);
                hVar.x(TokeniserState.Comment);
                return;
            }
            if (g == '-') {
                hVar.x(TokeniserState.CommentStartDash);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                aVar.W();
                hVar.x(TokeniserState.Comment);
            } else {
                hVar.s(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CommentStartDash { // from class: org.jsoup.parser.TokeniserState.46
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.n.u((char) 65533);
                hVar.x(TokeniserState.Comment);
                return;
            }
            if (g == '-') {
                hVar.x(TokeniserState.CommentEnd);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                hVar.n.u(g);
                hVar.x(TokeniserState.Comment);
            } else {
                hVar.s(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    Comment { // from class: org.jsoup.parser.TokeniserState.47
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char v = aVar.v();
            if (v == 0) {
                hVar.u(this);
                aVar.a();
                hVar.n.u((char) 65533);
            } else if (v == '-') {
                hVar.a(TokeniserState.CommentEndDash);
            } else {
                if (v != 65535) {
                    hVar.n.v(aVar.r(new char[]{'-', 0}));
                    return;
                }
                hVar.s(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CommentEndDash { // from class: org.jsoup.parser.TokeniserState.48
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                Token.d dVar = hVar.n;
                dVar.u('-');
                dVar.u((char) 65533);
                hVar.x(TokeniserState.Comment);
                return;
            }
            if (g == '-') {
                hVar.x(TokeniserState.CommentEnd);
                return;
            }
            if (g != 65535) {
                Token.d dVar2 = hVar.n;
                dVar2.u('-');
                dVar2.u(g);
                hVar.x(TokeniserState.Comment);
                return;
            }
            hVar.s(this);
            hVar.p();
            hVar.x(TokeniserState.Data);
        }
    },
    CommentEnd { // from class: org.jsoup.parser.TokeniserState.49
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                Token.d dVar = hVar.n;
                dVar.v("--");
                dVar.u((char) 65533);
                hVar.x(TokeniserState.Comment);
                return;
            }
            if (g == '!') {
                hVar.x(TokeniserState.CommentEndBang);
                return;
            }
            if (g == '-') {
                hVar.n.u('-');
                return;
            }
            if (g == '>') {
                hVar.p();
                hVar.x(TokeniserState.Data);
            } else {
                if (g != 65535) {
                    Token.d dVar2 = hVar.n;
                    dVar2.v("--");
                    dVar2.u(g);
                    hVar.x(TokeniserState.Comment);
                    return;
                }
                hVar.s(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CommentEndBang { // from class: org.jsoup.parser.TokeniserState.50
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                Token.d dVar = hVar.n;
                dVar.v("--!");
                dVar.u((char) 65533);
                hVar.x(TokeniserState.Comment);
                return;
            }
            if (g == '-') {
                hVar.n.v("--!");
                hVar.x(TokeniserState.CommentEndDash);
                return;
            }
            if (g == '>') {
                hVar.p();
                hVar.x(TokeniserState.Data);
            } else {
                if (g != 65535) {
                    Token.d dVar2 = hVar.n;
                    dVar2.v("--!");
                    dVar2.u(g);
                    hVar.x(TokeniserState.Comment);
                    return;
                }
                hVar.s(this);
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    Doctype { // from class: org.jsoup.parser.TokeniserState.51
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g != '\t' && g != '\n' && g != '\f' && g != '\r' && g != ' ') {
                if (g != '>') {
                    if (g != 65535) {
                        hVar.u(this);
                        hVar.x(TokeniserState.BeforeDoctypeName);
                        return;
                    }
                    hVar.s(this);
                }
                hVar.u(this);
                hVar.h();
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            hVar.x(TokeniserState.BeforeDoctypeName);
        }
    },
    BeforeDoctypeName { // from class: org.jsoup.parser.TokeniserState.52
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.K()) {
                hVar.h();
                hVar.x(TokeniserState.DoctypeName);
                return;
            }
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.h();
                hVar.m.d.append((char) 65533);
                hVar.x(TokeniserState.DoctypeName);
                return;
            }
            if (g != ' ') {
                if (g == 65535) {
                    hVar.s(this);
                    hVar.h();
                    hVar.m.h = true;
                    hVar.q();
                    hVar.x(TokeniserState.Data);
                    return;
                }
                if (g == '\t' || g == '\n' || g == '\f' || g == '\r') {
                    return;
                }
                hVar.h();
                hVar.m.d.append(g);
                hVar.x(TokeniserState.DoctypeName);
            }
        }
    },
    DoctypeName { // from class: org.jsoup.parser.TokeniserState.53
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.N()) {
                hVar.m.d.append(aVar.l());
                return;
            }
            char g = aVar.g();
            if (g != 0) {
                if (g != ' ') {
                    if (g == '>') {
                        hVar.q();
                        hVar.x(TokeniserState.Data);
                        return;
                    }
                    if (g == 65535) {
                        hVar.s(this);
                        hVar.m.h = true;
                        hVar.q();
                        hVar.x(TokeniserState.Data);
                        return;
                    }
                    if (g != '\t' && g != '\n' && g != '\f' && g != '\r') {
                        hVar.m.d.append(g);
                        return;
                    }
                }
                hVar.x(TokeniserState.AfterDoctypeName);
                return;
            }
            hVar.u(this);
            hVar.m.d.append((char) 65533);
        }
    },
    AfterDoctypeName { // from class: org.jsoup.parser.TokeniserState.54
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            if (aVar.x()) {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (aVar.I(new char[]{'\t', '\n', '\r', '\f', ' '})) {
                aVar.a();
                return;
            }
            if (aVar.G('>')) {
                hVar.q();
                hVar.a(TokeniserState.Data);
                return;
            }
            if (aVar.F("PUBLIC")) {
                hVar.m.e = "PUBLIC";
                hVar.x(TokeniserState.AfterDoctypePublicKeyword);
            } else if (aVar.F("SYSTEM")) {
                hVar.m.e = "SYSTEM";
                hVar.x(TokeniserState.AfterDoctypeSystemKeyword);
            } else {
                hVar.u(this);
                hVar.m.h = true;
                hVar.a(TokeniserState.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword { // from class: org.jsoup.parser.TokeniserState.55
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                hVar.x(TokeniserState.BeforeDoctypePublicIdentifier);
                return;
            }
            if (g == '\"') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.56
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                return;
            }
            if (g == '\"') {
                hVar.x(TokeniserState.DoctypePublicIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.x(TokeniserState.DoctypePublicIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.57
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.m.f.append((char) 65533);
                return;
            }
            if (g == '\"') {
                hVar.x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.m.f.append(g);
                return;
            }
            hVar.s(this);
            hVar.m.h = true;
            hVar.q();
            hVar.x(TokeniserState.Data);
        }
    },
    DoctypePublicIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.58
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.m.f.append((char) 65533);
                return;
            }
            if (g == '\'') {
                hVar.x(TokeniserState.AfterDoctypePublicIdentifier);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.m.f.append(g);
                return;
            }
            hVar.s(this);
            hVar.m.h = true;
            hVar.q();
            hVar.x(TokeniserState.Data);
        }
    },
    AfterDoctypePublicIdentifier { // from class: org.jsoup.parser.TokeniserState.59
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                hVar.x(TokeniserState.BetweenDoctypePublicAndSystemIdentifiers);
                return;
            }
            if (g == '\"') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.q();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers { // from class: org.jsoup.parser.TokeniserState.60
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                return;
            }
            if (g == '\"') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.q();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    AfterDoctypeSystemKeyword { // from class: org.jsoup.parser.TokeniserState.61
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                hVar.x(TokeniserState.BeforeDoctypeSystemIdentifier);
                return;
            }
            if (g == '\"') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.u(this);
                hVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    BeforeDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.62
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                return;
            }
            if (g == '\"') {
                hVar.x(TokeniserState.DoctypeSystemIdentifier_doubleQuoted);
                return;
            }
            if (g == '\'') {
                hVar.x(TokeniserState.DoctypeSystemIdentifier_singleQuoted);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.u(this);
                hVar.m.h = true;
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted { // from class: org.jsoup.parser.TokeniserState.63
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.m.g.append((char) 65533);
                return;
            }
            if (g == '\"') {
                hVar.x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.m.g.append(g);
                return;
            }
            hVar.s(this);
            hVar.m.h = true;
            hVar.q();
            hVar.x(TokeniserState.Data);
        }
    },
    DoctypeSystemIdentifier_singleQuoted { // from class: org.jsoup.parser.TokeniserState.64
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == 0) {
                hVar.u(this);
                hVar.m.g.append((char) 65533);
                return;
            }
            if (g == '\'') {
                hVar.x(TokeniserState.AfterDoctypeSystemIdentifier);
                return;
            }
            if (g == '>') {
                hVar.u(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
                return;
            }
            if (g != 65535) {
                hVar.m.g.append(g);
                return;
            }
            hVar.s(this);
            hVar.m.h = true;
            hVar.q();
            hVar.x(TokeniserState.Data);
        }
    },
    AfterDoctypeSystemIdentifier { // from class: org.jsoup.parser.TokeniserState.65
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                return;
            }
            if (g == '>') {
                hVar.q();
                hVar.x(TokeniserState.Data);
            } else if (g != 65535) {
                hVar.u(this);
                hVar.x(TokeniserState.BogusDoctype);
            } else {
                hVar.s(this);
                hVar.m.h = true;
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    BogusDoctype { // from class: org.jsoup.parser.TokeniserState.66
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            char g = aVar.g();
            if (g == '>') {
                hVar.q();
                hVar.x(TokeniserState.Data);
            } else {
                if (g != 65535) {
                    return;
                }
                hVar.q();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CdataSection { // from class: org.jsoup.parser.TokeniserState.67
        @Override // org.jsoup.parser.TokeniserState
        public void read(h hVar, a aVar) {
            hVar.h.append(aVar.q("]]>"));
            if (aVar.E("]]>") || aVar.x()) {
                hVar.n(new Token.b(hVar.h.toString()));
                hVar.x(TokeniserState.Data);
            }
        }
    };

    public static final char nullChar = 0;
    public static final char[] attributeNameCharsSorted = {'\t', '\n', '\f', '\r', ' ', '\"', '\'', '/', '<', '=', '>'};
    public static final char[] attributeValueUnquoted = {0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
    public static final String a = String.valueOf((char) 65533);

    public static void b(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.N()) {
            String l = aVar.l();
            hVar.h.append(l);
            hVar.l(l);
            return;
        }
        char g = aVar.g();
        if (g != '\t' && g != '\n' && g != '\f' && g != '\r' && g != ' ' && g != '/' && g != '>') {
            aVar.W();
            hVar.x(tokeniserState2);
        } else {
            if (hVar.h.toString().equals("script")) {
                hVar.x(tokeniserState);
            } else {
                hVar.x(tokeniserState2);
            }
            hVar.k(g);
        }
    }

    public static void c(h hVar, a aVar, TokeniserState tokeniserState) {
        if (aVar.N()) {
            String l = aVar.l();
            hVar.k.A(l);
            hVar.h.append(l);
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if (hVar.v() && !aVar.x()) {
            char g = aVar.g();
            if (g == '\t' || g == '\n' || g == '\f' || g == '\r' || g == ' ') {
                hVar.x(BeforeAttributeName);
            } else if (g == '/') {
                hVar.x(SelfClosingStartTag);
            } else if (g != '>') {
                hVar.h.append(g);
                z = true;
            } else {
                hVar.r();
                hVar.x(Data);
            }
            z2 = z;
        }
        if (z2) {
            hVar.l("</");
            hVar.m(hVar.h);
            hVar.x(tokeniserState);
        }
    }

    public static void d(h hVar, TokeniserState tokeniserState) {
        int[] e = hVar.e((Character) null, false);
        if (e == null) {
            hVar.k('&');
        } else {
            hVar.o(e);
        }
        hVar.x(tokeniserState);
    }

    public static void e(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.K()) {
            hVar.i(false);
            hVar.x(tokeniserState);
        } else {
            hVar.l("</");
            hVar.x(tokeniserState2);
        }
    }

    public static void f(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char v = aVar.v();
        if (v == 0) {
            hVar.u(tokeniserState);
            aVar.a();
            hVar.k((char) 65533);
        } else if (v == '<') {
            hVar.a(tokeniserState2);
        } else if (v != 65535) {
            hVar.l(aVar.n());
        } else {
            hVar.n(new Token.f());
        }
    }

    public abstract void read(h hVar, a aVar);
}
