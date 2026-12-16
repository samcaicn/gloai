package WV;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class R3 extends AbstractList implements List, InterfaceC1639oy {
    public static final Object[] d = new Object[0];
    public int a;
    public Object[] b = d;
    public int c;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.c;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(S2.a(i, "index: ", i2, ", size: "));
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        h();
        c(this.c + 1);
        int g = g(this.a + i);
        int i3 = this.c;
        if (i < ((i3 + 1) >> 1)) {
            int length = g == 0 ? this.b.length - 1 : g - 1;
            int i4 = this.a;
            int length2 = i4 == 0 ? this.b.length - 1 : i4 - 1;
            if (length >= i4) {
                Object[] objArr = this.b;
                objArr[length2] = objArr[i4];
                AbstractC0811c4.b(i4, i4 + 1, length + 1, objArr, objArr);
            } else {
                Object[] objArr2 = this.b;
                AbstractC0811c4.b(i4 - 1, i4, objArr2.length, objArr2, objArr2);
                Object[] objArr3 = this.b;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC0811c4.b(0, 1, length + 1, objArr3, objArr3);
            }
            this.b[length] = obj;
            this.a = length2;
        } else {
            int g2 = g(this.a + i3);
            if (g < g2) {
                Object[] objArr4 = this.b;
                AbstractC0811c4.b(g + 1, g, g2, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.b;
                AbstractC0811c4.b(1, 0, g2, objArr5, objArr5);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC0811c4.b(g + 1, g, objArr6.length - 1, objArr6, objArr6);
            }
            this.b[g] = obj;
        }
        this.c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.c;
        if (i >= 0 && i <= i2) {
            if (collection.isEmpty()) {
                return false;
            }
            if (i == this.c) {
                return addAll(collection);
            }
            h();
            c(collection.size() + this.c);
            int g = g(this.a + this.c);
            int g2 = g(this.a + i);
            int size = collection.size();
            if (i < ((this.c + 1) >> 1)) {
                int i3 = this.a;
                int i4 = i3 - size;
                if (g2 < i3) {
                    Object[] objArr = this.b;
                    AbstractC0811c4.b(i4, i3, objArr.length, objArr, objArr);
                    if (size >= g2) {
                        Object[] objArr2 = this.b;
                        AbstractC0811c4.b(objArr2.length - size, 0, g2, objArr2, objArr2);
                    } else {
                        Object[] objArr3 = this.b;
                        AbstractC0811c4.b(objArr3.length - size, 0, size, objArr3, objArr3);
                        Object[] objArr4 = this.b;
                        AbstractC0811c4.b(0, size, g2, objArr4, objArr4);
                    }
                } else if (i4 >= 0) {
                    Object[] objArr5 = this.b;
                    AbstractC0811c4.b(i4, i3, g2, objArr5, objArr5);
                } else {
                    Object[] objArr6 = this.b;
                    i4 += objArr6.length;
                    int i5 = g2 - i3;
                    int length = objArr6.length - i4;
                    if (length >= i5) {
                        AbstractC0811c4.b(i4, i3, g2, objArr6, objArr6);
                    } else {
                        AbstractC0811c4.b(i4, i3, i3 + length, objArr6, objArr6);
                        Object[] objArr7 = this.b;
                        AbstractC0811c4.b(0, this.a + length, g2, objArr7, objArr7);
                    }
                }
                this.a = i4;
                b(e(g2 - size), collection);
                return true;
            }
            int i6 = g2 + size;
            if (g2 < g) {
                int i7 = size + g;
                Object[] objArr8 = this.b;
                if (i7 <= objArr8.length) {
                    AbstractC0811c4.b(i6, g2, g, objArr8, objArr8);
                } else if (i6 >= objArr8.length) {
                    AbstractC0811c4.b(i6 - objArr8.length, g2, g, objArr8, objArr8);
                } else {
                    int length2 = g - (i7 - objArr8.length);
                    AbstractC0811c4.b(0, length2, g, objArr8, objArr8);
                    Object[] objArr9 = this.b;
                    AbstractC0811c4.b(i6, g2, length2, objArr9, objArr9);
                }
            } else {
                Object[] objArr10 = this.b;
                AbstractC0811c4.b(size, 0, g, objArr10, objArr10);
                Object[] objArr11 = this.b;
                if (i6 >= objArr11.length) {
                    AbstractC0811c4.b(i6 - objArr11.length, g2, objArr11.length, objArr11, objArr11);
                } else {
                    AbstractC0811c4.b(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                    Object[] objArr12 = this.b;
                    AbstractC0811c4.b(i6, g2, objArr12.length - size, objArr12, objArr12);
                }
            }
            b(g2, collection);
            return true;
        }
        throw new IndexOutOfBoundsException(S2.a(i, "index: ", i2, ", size: "));
    }

    public final void addFirst(Object obj) {
        h();
        c(this.c + 1);
        int i = this.a;
        if (i == 0) {
            i = this.b.length;
        }
        int i2 = i - 1;
        this.a = i2;
        this.b[i2] = obj;
        this.c++;
    }

    public final void addLast(Object obj) {
        h();
        c(this.c + 1);
        this.b[g(this.a + this.c)] = obj;
        this.c++;
    }

    public final void b(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = collection.size() + this.c;
    }

    public final void c(int i) {
        if (i >= 0) {
            Object[] objArr = this.b;
            if (i <= objArr.length) {
                return;
            }
            if (objArr == d) {
                if (i < 10) {
                    i = 10;
                }
                this.b = new Object[i];
                return;
            }
            int length = objArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i < 0) {
                i2 = i;
            }
            if (i2 - 2147483639 > 0) {
                if (i > 2147483639) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    i2 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i2];
            AbstractC0811c4.b(0, this.a, objArr.length, objArr, objArr2);
            Object[] objArr3 = this.b;
            int length2 = objArr3.length;
            int i3 = this.a;
            AbstractC0811c4.b(length2 - i3, 0, i3, objArr3, objArr2);
            this.a = 0;
            this.b = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            h();
            f(this.a, g(this.a + this.c));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final int d(int i) {
        if (i == this.b.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int e(int i) {
        if (i < 0) {
            return i + this.b.length;
        }
        return i;
    }

    public final void f(int i, int i2) {
        if (i < i2) {
            Arrays.fill(this.b, i, i2, (Object) null);
            return;
        }
        Object[] objArr = this.b;
        Arrays.fill(objArr, i, objArr.length, (Object) null);
        Arrays.fill(this.b, 0, i2, (Object) null);
    }

    public final int g(int i) {
        Object[] objArr = this.b;
        if (i >= objArr.length) {
            return i - objArr.length;
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            return this.b[g(this.a + i)];
        }
        throw new IndexOutOfBoundsException(S2.a(i, "index: ", i2, ", size: "));
    }

    public final void h() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int g = g(this.a + this.c);
        int i2 = this.a;
        if (i2 < g) {
            while (i2 < g) {
                if (AbstractC1190hx.a(obj, this.b[i2])) {
                    i = this.a;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 >= g) {
            int length = this.b.length;
            while (true) {
                if (i2 < length) {
                    if (AbstractC1190hx.a(obj, this.b[i2])) {
                        i = this.a;
                        break;
                    }
                    i2++;
                } else {
                    for (int i3 = 0; i3 < g; i3++) {
                        if (AbstractC1190hx.a(obj, this.b[i3])) {
                            i2 = i3 + this.b.length;
                            i = this.a;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int g = g(this.a + this.c);
        int i2 = this.a;
        if (i2 < g) {
            length = g - 1;
            if (i2 <= length) {
                while (!AbstractC1190hx.a(obj, this.b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.a;
                return length - i;
            }
            return -1;
        }
        if (i2 > g) {
            int i3 = g - 1;
            while (true) {
                if (-1 < i3) {
                    if (AbstractC1190hx.a(obj, this.b[i3])) {
                        length = i3 + this.b.length;
                        i = this.a;
                        break;
                    }
                    i3--;
                } else {
                    length = this.b.length - 1;
                    int i4 = this.a;
                    if (i4 <= length) {
                        while (!AbstractC1190hx.a(obj, this.b[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i = this.a;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            if (i == size() - 1) {
                return removeLast();
            }
            if (i == 0) {
                return removeFirst();
            }
            h();
            int g = g(this.a + i);
            Object[] objArr = this.b;
            Object obj = objArr[g];
            if (i < (this.c >> 1)) {
                int i3 = this.a;
                if (g >= i3) {
                    AbstractC0811c4.b(i3 + 1, i3, g, objArr, objArr);
                } else {
                    AbstractC0811c4.b(1, 0, g, objArr, objArr);
                    Object[] objArr2 = this.b;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i4 = this.a;
                    AbstractC0811c4.b(i4 + 1, i4, objArr2.length - 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.b;
                int i5 = this.a;
                objArr3[i5] = null;
                this.a = d(i5);
            } else {
                int g2 = g((size() - 1) + this.a);
                if (g <= g2) {
                    Object[] objArr4 = this.b;
                    AbstractC0811c4.b(g, g + 1, g2 + 1, objArr4, objArr4);
                } else {
                    Object[] objArr5 = this.b;
                    AbstractC0811c4.b(g, g + 1, objArr5.length, objArr5, objArr5);
                    Object[] objArr6 = this.b;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    AbstractC0811c4.b(0, 1, g2 + 1, objArr6, objArr6);
                }
                this.b[g2] = null;
            }
            this.c--;
            return obj;
        }
        throw new IndexOutOfBoundsException(S2.a(i, "index: ", i2, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int g;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int g2 = g(this.a + this.c);
            int i = this.a;
            if (i < g2) {
                g = i;
                while (i < g2) {
                    Object obj = this.b[i];
                    if (!collection.contains(obj)) {
                        this.b[g] = obj;
                        g++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.b, g, g2, (Object) null);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                g = g(i2);
                for (int i3 = 0; i3 < g2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.b[g] = obj3;
                        g = d(g);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                h();
                this.c = e(g - this.a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            h();
            Object[] objArr = this.b;
            int i = this.a;
            Object obj = objArr[i];
            objArr[i] = null;
            this.a = d(i);
            this.c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            h();
            int g = g((size() - 1) + this.a);
            Object[] objArr = this.b;
            Object obj = objArr[g];
            objArr[g] = null;
            this.c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        int i3 = this.c;
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                int i4 = i2 - i;
                if (i4 == 0) {
                    return;
                }
                if (i4 == this.c) {
                    clear();
                    return;
                }
                if (i4 == 1) {
                    remove(i);
                    return;
                }
                h();
                if (i < this.c - i2) {
                    int g = g((i - 1) + this.a);
                    int g2 = g((i2 - 1) + this.a);
                    while (i > 0) {
                        int i5 = g + 1;
                        int min = Math.min(i, Math.min(i5, g2 + 1));
                        Object[] objArr = this.b;
                        int i6 = g2 - min;
                        int i7 = g - min;
                        AbstractC0811c4.b(i6 + 1, i7 + 1, i5, objArr, objArr);
                        g = e(i7);
                        g2 = e(i6);
                        i -= min;
                    }
                    int g3 = g(this.a + i4);
                    f(this.a, g3);
                    this.a = g3;
                } else {
                    int g4 = g(this.a + i2);
                    int g5 = g(this.a + i);
                    int i8 = this.c;
                    while (true) {
                        i8 -= i2;
                        if (i8 <= 0) {
                            break;
                        }
                        Object[] objArr2 = this.b;
                        i2 = Math.min(i8, Math.min(objArr2.length - g4, objArr2.length - g5));
                        Object[] objArr3 = this.b;
                        int i9 = g4 + i2;
                        AbstractC0811c4.b(g5, g4, i9, objArr3, objArr3);
                        g4 = g(i9);
                        g5 = g(g5 + i2);
                    }
                    int g6 = g(this.a + this.c);
                    f(e(g6 - i4), g6);
                }
                this.c -= i4;
                return;
            }
            throw new IllegalArgumentException(S2.a(i, "fromIndex: ", i2, " > toIndex: "));
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int g;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int g2 = g(this.a + this.c);
            int i = this.a;
            if (i < g2) {
                g = i;
                while (i < g2) {
                    Object obj = this.b[i];
                    if (collection.contains(obj)) {
                        this.b[g] = obj;
                        g++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.b, g, g2, (Object) null);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                g = g(i2);
                for (int i3 = 0; i3 < g2; i3++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[g] = obj3;
                        g = d(g);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                h();
                this.c = e(g - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.c;
        if (i >= 0 && i < i2) {
            int g = g(this.a + i);
            Object[] objArr = this.b;
            Object obj2 = objArr[g];
            objArr[g] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(S2.a(i, "index: ", i2, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.c]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.c;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int g = g(this.a + this.c);
        int i2 = this.a;
        if (i2 < g) {
            AbstractC0811c4.c(i2, g, 2, this.b, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            AbstractC0811c4.b(0, this.a, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.b;
            AbstractC0811c4.b(objArr3.length - this.a, 0, g, objArr3, objArr);
        }
        int i3 = this.c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        h();
        c(collection.size() + this.c);
        b(g(this.a + this.c), collection);
        return true;
    }
}
