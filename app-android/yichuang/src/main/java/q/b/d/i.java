package q.b.d;

import io.netty.util.internal.StringUtil;
import org.jsoup.nodes.Document;

/* compiled from: DocumentType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class i extends l {
    public i(String str, String str2, String str3) {
        q.b.b.e.k(str);
        q.b.b.e.k(str2);
        q.b.b.e.k(str3);
        i("name", str);
        i("publicId", str2);
        i("systemId", str3);
        r0();
    }

    @Override // q.b.d.m
    public String H() {
        return "#doctype";
    }

    @Override // q.b.d.m
    public void M(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        if (this.b > 0 && outputSettings.n()) {
            appendable.append('\n');
        }
        if (outputSettings.o() == Document.OutputSettings.Syntax.html && !p0("publicId") && !p0("systemId")) {
            appendable.append("<!doctype");
        } else {
            appendable.append("<!DOCTYPE");
        }
        if (p0("name")) {
            appendable.append(" ").append(h("name"));
        }
        if (p0("pubSysKey")) {
            appendable.append(" ").append(h("pubSysKey"));
        }
        if (p0("publicId")) {
            appendable.append(" \"").append(h("publicId")).append(StringUtil.DOUBLE_QUOTE);
        }
        if (p0("systemId")) {
            appendable.append(" \"").append(h("systemId")).append(StringUtil.DOUBLE_QUOTE);
        }
        appendable.append('>');
    }

    @Override // q.b.d.m
    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
    }

    public final boolean p0(String str) {
        return !q.b.c.c.f(h(str));
    }

    public void q0(String str) {
        if (str != null) {
            i("pubSysKey", str);
        }
    }

    public final void r0() {
        if (p0("publicId")) {
            i("pubSysKey", "PUBLIC");
        } else if (p0("systemId")) {
            i("pubSysKey", "SYSTEM");
        }
    }
}
