package q.b.d;

import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* compiled from: FormElement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class k extends Element {

    /* renamed from: k, reason: collision with root package name */
    public final Elements f540k;

    public k(q.b.e.f fVar, String str, e eVar) {
        super(fVar, str, eVar);
        this.f540k = new Elements();
    }

    public k I1(Element element) {
        this.f540k.add(element);
        return this;
    }

    /* renamed from: J1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k r() {
        return (k) super.H0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z(m mVar) {
        super/*q.b.d.m*/.Z(mVar);
        this.f540k.remove(mVar);
    }
}
