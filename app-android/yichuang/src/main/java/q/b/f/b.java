package q.b.f;

import javax.annotation.Nullable;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import q.b.d.m;

/* compiled from: Collector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {

    /* compiled from: Collector.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a implements NodeFilter {

        @Nullable
        public Element a = null;

        @Nullable
        public Element b = null;
        public final d c;

        public a(d dVar) {
            this.c = dVar;
        }

        public NodeFilter.FilterResult a(m mVar, int i2) {
            if (mVar instanceof Element) {
                Element element = (Element) mVar;
                if (this.c.a(this.a, element)) {
                    this.b = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }

        public NodeFilter.FilterResult b(m mVar, int i2) {
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Nullable
        public Element c(Element element, Element element2) {
            this.a = element;
            this.b = null;
            glide.a(this, element2);
            return this.b;
        }
    }

    public static Elements a(final d dVar, final Element element) {
        final Elements elements = new Elements();
        glide.c(new h() { // from class: q.b.f.a
            @Override // q.b.f.h
            public final void a(m mVar, int i2) {
                b.c(d.this, element, elements, mVar, i2);
            }

            @Override // q.b.f.h
            public /* synthetic */ void b(m mVar, int i2) {
                g.a(this, mVar, i2);
            }
        }, element);
        return elements;
    }

    @Nullable
    public static Element b(d dVar, Element element) {
        return new a(dVar).c(element, element);
    }

    public static /* synthetic */ void c(d dVar, Element element, Elements elements, m mVar, int i2) {
        if (mVar instanceof Element) {
            Element element2 = (Element) mVar;
            if (dVar.a(element, element2)) {
                elements.add(element2);
            }
        }
    }
}
