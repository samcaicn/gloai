package WV;

import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2339zv extends AbstractC0229Iv {
    public final transient EnumSet d;
    public transient int e;

    public C2339zv(EnumSet enumSet) {
        this.d = enumSet;
    }

    public static AbstractC0229Iv m(EnumSet enumSet) {
        int size = enumSet.size();
        if (size != 0) {
            if (size != 1) {
                return new C2339zv(enumSet);
            }
            Iterator it = enumSet.iterator();
            Object next = it.next();
            if (!it.hasNext()) {
                return new HP((Enum) next);
            }
            StringBuilder sb = new StringBuilder("expected one element but was: <");
            sb.append(next);
            for (int i = 0; i < 4 && it.hasNext(); i++) {
                sb.append(", ");
                sb.append(it.next());
            }
            if (it.hasNext()) {
                sb.append(", ...");
            }
            sb.append('>');
            throw new IllegalArgumentException(sb.toString());
        }
        return RK.j;
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.contains(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof C2339zv) {
            collection = ((C2339zv) collection).d;
        }
        return this.d.containsAll(collection);
    }

    @Override // WV.AbstractC0229Iv, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2339zv) {
            obj = ((C2339zv) obj).d;
        }
        return this.d.equals(obj);
    }

    @Override // WV.AbstractC2275yv
    public final boolean g() {
        return false;
    }

    @Override // WV.AbstractC2275yv
    /* renamed from: h */
    public final QW iterator() {
        Iterator it = this.d.iterator();
        if (it instanceof QW) {
            return (QW) it;
        }
        return new C2149wx(it);
    }

    @Override // WV.AbstractC0229Iv, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = this.d.hashCode();
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.d.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return this.d.toString();
    }
}
