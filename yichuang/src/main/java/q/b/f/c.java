package q.b.f;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import javax.annotation.Nullable;
import org.jsoup.nodes.Element;

/* compiled from: CombiningEvaluator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class c extends d {
    public final ArrayList<d> a;
    public int b;

    /* compiled from: CombiningEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a extends c {
        public a(Collection<d> collection) {
            super(collection);
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            for (int i2 = this.b - 1; i2 >= 0; i2--) {
                if (!this.a.get(i2).a(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return q.b.c.c.j(this.a, "");
        }

        public a(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }
    }

    public c() {
        this.b = 0;
        this.a = new ArrayList<>();
    }

    public void b(d dVar) {
        this.a.set(this.b - 1, dVar);
    }

    @Nullable
    public d c() {
        int i2 = this.b;
        if (i2 > 0) {
            return this.a.get(i2 - 1);
        }
        return null;
    }

    public void d() {
        this.b = this.a.size();
    }

    public c(Collection<d> collection) {
        this();
        this.a.addAll(collection);
        d();
    }

    /* compiled from: CombiningEvaluator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b extends c {
        public b(Collection<d> collection) {
            if (this.b > 1) {
                this.a.add(new a(collection));
            } else {
                this.a.addAll(collection);
            }
            d();
        }

        @Override // q.b.f.d
        public boolean a(Element element, Element element2) {
            for (int i2 = 0; i2 < this.b; i2++) {
                if (this.a.get(i2).a(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        public void e(d dVar) {
            this.a.add(dVar);
            d();
        }

        public String toString() {
            return q.b.c.c.j(this.a, ", ");
        }

        public b(d... dVarArr) {
            this(Arrays.asList(dVarArr));
        }

        public b() {
        }
    }
}
