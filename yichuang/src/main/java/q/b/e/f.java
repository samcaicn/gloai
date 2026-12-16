package q.b.e;

import io.netty.handler.codec.rtsp.RtspHeaders;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Tag.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f implements Cloneable {

    /* renamed from: j, reason: collision with root package name */
    public static final Map<String, f> f557j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f558k;

    /* renamed from: l, reason: collision with root package name */
    public static final String[] f559l;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f560m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f561n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f562o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f563p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f564q;
    public String a;
    public String b;
    public boolean c = true;
    public boolean d = true;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f565f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f566g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f567h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f568i = false;

    static {
        String[] strArr = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center", "template", "dir", "applet", "marquee", "listing"};
        f558k = strArr;
        f559l = new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", RtspHeaders.Values.TIME, "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr", "rb"};
        f560m = new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f561n = new String[]{"title", "a", "p", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        f562o = new String[]{"pre", "plaintext", "title", "textarea"};
        f563p = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        f564q = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (String str : strArr) {
            n(new f(str));
        }
        for (String str2 : f559l) {
            f fVar = new f(str2);
            fVar.c = false;
            fVar.d = false;
            n(fVar);
        }
        for (String str3 : f560m) {
            f fVar2 = f557j.get(str3);
            q.b.b.e.k(fVar2);
            fVar2.e = true;
        }
        for (String str4 : f561n) {
            f fVar3 = f557j.get(str4);
            q.b.b.e.k(fVar3);
            fVar3.d = false;
        }
        for (String str5 : f562o) {
            f fVar4 = f557j.get(str5);
            q.b.b.e.k(fVar4);
            fVar4.f566g = true;
        }
        for (String str6 : f563p) {
            f fVar5 = f557j.get(str6);
            q.b.b.e.k(fVar5);
            fVar5.f567h = true;
        }
        for (String str7 : f564q) {
            f fVar6 = f557j.get(str7);
            q.b.b.e.k(fVar6);
            fVar6.f568i = true;
        }
    }

    public f(String str) {
        this.a = str;
        this.b = q.b.c.b.a(str);
    }

    public static boolean j(String str) {
        return f557j.containsKey(str);
    }

    public static void n(f fVar) {
        f557j.put(fVar.a, fVar);
    }

    public static f p(String str) {
        return q(str, d.d);
    }

    public static f q(String str, d dVar) {
        q.b.b.e.k(str);
        Map<String, f> map = f557j;
        f fVar = map.get(str);
        if (fVar != null) {
            return fVar;
        }
        String d = dVar.d(str);
        q.b.b.e.h(d);
        String a = q.b.c.b.a(d);
        f fVar2 = map.get(a);
        if (fVar2 == null) {
            f fVar3 = new f(d);
            fVar3.c = false;
            return fVar3;
        }
        if (!dVar.f() || d.equals(a)) {
            return fVar2;
        }
        f clone = fVar2.clone();
        clone.a = d;
        return clone;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f clone() {
        try {
            return (f) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean c() {
        return this.d;
    }

    public String d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.e == fVar.e && this.d == fVar.d && this.c == fVar.c && this.f566g == fVar.f566g && this.f565f == fVar.f565f && this.f567h == fVar.f567h && this.f568i == fVar.f568i;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.f567h;
    }

    public boolean h() {
        return !this.c;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f565f ? 1 : 0)) * 31) + (this.f566g ? 1 : 0)) * 31) + (this.f567h ? 1 : 0)) * 31) + (this.f568i ? 1 : 0);
    }

    public boolean i() {
        return f557j.containsKey(this.a);
    }

    public boolean k() {
        return this.e || this.f565f;
    }

    public String l() {
        return this.b;
    }

    public boolean m() {
        return this.f566g;
    }

    public f o() {
        this.f565f = true;
        return this;
    }

    public String toString() {
        return this.a;
    }
}
