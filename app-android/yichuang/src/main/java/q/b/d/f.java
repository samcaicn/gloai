package q.b.d;

import org.jsoup.nodes.Document;

/* compiled from: CDataNode.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f extends q {
    public f(String str) {
        super(str);
    }

    @Override // q.b.d.q, q.b.d.m
    public String H() {
        return "#cdata";
    }

    @Override // q.b.d.q, q.b.d.m
    public void M(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        appendable.append("<![CDATA[").append(q0());
    }

    @Override // q.b.d.q, q.b.d.m
    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        appendable.append("]]>");
    }

    @Override // q.b.d.q, q.b.d.m
    /* renamed from: t0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f r() {
        return (f) super.clone();
    }
}
