package WV;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ev, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0125Ev extends AbstractC2275yv implements List, RandomAccess {
    public static final C0047Bv b = new C0047Bv(LK.e, 0);

    public static LK i(int i, Object[] objArr) {
        if (i == 0) {
            return LK.e;
        }
        return new LK(i, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Av, WV.xv] */
    public static C0021Av j() {
        return new AbstractC2211xv(4);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Av, WV.xv] */
    public static AbstractC0125Ev k(Iterable iterable) {
        if (iterable instanceof Collection) {
            return l((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return LK.e;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return n(next);
        }
        ?? abstractC2211xv = new AbstractC2211xv(4);
        abstractC2211xv.a(next);
        while (it.hasNext()) {
            abstractC2211xv.a(it.next());
        }
        return abstractC2211xv.e();
    }

    public static AbstractC0125Ev l(Collection collection) {
        if (collection instanceof AbstractC2275yv) {
            AbstractC0125Ev b2 = ((AbstractC2275yv) collection).b();
            if (b2.g()) {
                Object[] array = b2.toArray(AbstractC2275yv.a);
                return i(array.length, array);
            }
            return b2;
        }
        Object[] array2 = collection.toArray();
        AbstractC0952eG.a(array2.length, array2);
        return i(array2.length, array2);
    }

    public static LK n(Object obj) {
        Object[] objArr = {obj};
        AbstractC0952eG.a(1, objArr);
        return i(1, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // WV.AbstractC2275yv
    public int c(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (list instanceof RandomAccess) {
                        for (int i = 0; i < size; i++) {
                            if (AbstractC1082gG.a(get(i), list.get(i))) {
                            }
                        }
                    } else {
                        C0047Bv listIterator = listIterator(0);
                        Iterator it = list.iterator();
                        while (listIterator.hasNext()) {
                            if (it.hasNext() && AbstractC1082gG.a(listIterator.next(), it.next())) {
                            }
                        }
                        return !it.hasNext();
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // WV.AbstractC2275yv
    /* renamed from: h */
    public final QW iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // WV.AbstractC2275yv, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C0047Bv listIterator(int i) {
        size();
        if (isEmpty()) {
            return b;
        }
        return new C0047Bv(this, i);
    }

    public AbstractC0125Ev o() {
        if (size() <= 1) {
            return this;
        }
        return new C0073Cv(this);
    }

    @Override // java.util.List
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC0125Ev subList(int i, int i2) {
        size();
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return LK.e;
        }
        return new C0099Dv(this, i, i3);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // WV.AbstractC2275yv
    public final AbstractC0125Ev b() {
        return this;
    }
}
