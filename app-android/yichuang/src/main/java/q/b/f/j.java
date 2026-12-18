package q.b.f;

import org.jsoup.nodes.Element;
import q.b.f.b_;

/* compiled from: StructuralEvaluator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class j extends q.b.f.d {
    public q.b.f.d a;

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class a extends j {
        public final b.a b;

        public a(q.b.f.d dVar) {
            this.a = dVar;
            this.b = new b.a(dVar);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            for (int i2 = 0; i2 < element2.o(); i2++) {
                Element n2 = element2.n(i2);
                if ((n2 instanceof Element) && this.b.c(element2, n2) != null) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b extends j {
        public b(q.b.f.d dVar) {
            this.a = dVar;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element g1;
            return (element == element2 || (g1 = element2.g1()) == null || !this.a.a(element, g1)) ? false : true;
        }

        public String toString() {
            return String.format("%s > ", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class c extends j {
        public c(q.b.f.d dVar) {
            this.a = dVar;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            Element m1;
            return (element == element2 || (m1 = element2.m1()) == null || !this.a.a(element, m1)) ? false : true;
        }

        public String toString() {
            return String.format("%s + ", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class d extends j {
        public d(q.b.f.d dVar) {
            this.a = dVar;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return !this.a.a(element, element2);
        }

        public String toString() {
            return String.format(":not(%s)", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class e extends j {
        public e(q.b.f.d dVar) {
            this.a = dVar;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element g1 = element2.g1(); g1 != null; g1 = g1.g1()) {
                if (this.a.a(element, g1)) {
                    return true;
                }
                if (g1 == element) {
                    break;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class f extends j {
        public f(q.b.f.d dVar) {
            this.a = dVar;
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            if (element == element2) {
                return false;
            }
            for (Element m1 = element2.m1(); m1 != null; m1 = m1.m1()) {
                if (this.a.a(element, m1)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("%s ~ ", this.a);
        }
    }

    /* compiled from: StructuralEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class g extends q.b.f.d {
        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            return element == element2;
        }
    }
}
