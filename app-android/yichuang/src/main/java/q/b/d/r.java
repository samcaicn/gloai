package q.b.d;

import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Entities;

/* compiled from: XmlDeclaration.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class r extends l {
    public final boolean e;

    public r(String str, boolean z) {
        q.b.b.e.k(str);
        this.d = str;
        this.e = z;
    }

    @Override // q.b.d.m
    public String H() {
        return "#declaration";
    }

    @Override // q.b.d.m
    public void M(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        appendable.append("<").append(this.e ? "!" : "?").append(m0());
        q0(appendable, outputSettings);
        appendable.append(this.e ? "!" : "?").append(">");
    }

    @Override // q.b.d.m
    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
    }

    @Override // q.b.d.m
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public r r() {
        return (r) super.r();
    }

    public final void q0(Appendable appendable, Document.OutputSettings outputSettings) {
        Iterator<d> it = j().iterator();
        while (it.hasNext()) {
            d next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            if (!key.equals(H())) {
                appendable.append(' ');
                appendable.append(key);
                if (!value.isEmpty()) {
                    appendable.append("=\"");
                    Entities.e(appendable, value, outputSettings, true, false, false, false);
                    appendable.append(StringUtil.DOUBLE_QUOTE);
                }
            }
        }
    }

    public String r0() {
        return m0();
    }

    @Override // q.b.d.m
    public String toString() {
        return K();
    }
}
