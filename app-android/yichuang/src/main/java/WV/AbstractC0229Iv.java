package WV;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Iv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0229Iv extends AbstractC2275yv implements Set {
    public static final /* synthetic */ int c = 0;
    public transient AbstractC0125Ev b;

    public static int i(int i) {
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit <<= 1;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        }
        return 1073741824;
    }

    public static AbstractC0229Iv j(int i, Object... objArr) {
        if (i != 0) {
            if (i != 1) {
                int i2 = i(i);
                Object[] objArr2 = new Object[i2];
                int i3 = i2 - 1;
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < i; i6++) {
                    Object obj = objArr[i6];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int a = AbstractC0329Ms.a(hashCode);
                        while (true) {
                            int i7 = a & i3;
                            Object obj2 = objArr2[i7];
                            if (obj2 == null) {
                                objArr[i5] = obj;
                                objArr2[i7] = obj;
                                i4 += hashCode;
                                i5++;
                                break;
                            }
                            if (obj2.equals(obj)) {
                                break;
                            }
                            a++;
                        }
                    } else {
                        throw new NullPointerException(AbstractC0657Zi.a(i6, "at index "));
                    }
                }
                Arrays.fill(objArr, i5, i, (Object) null);
                if (i5 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new HP(obj3);
                }
                if (i(i5) < i2 / 2) {
                    return j(i5, objArr);
                }
                int length = objArr.length;
                if (i5 < (length >> 1) + (length >> 2)) {
                    objArr = Arrays.copyOf(objArr, i5);
                }
                return new RK(i4, i3, i5, objArr, objArr2);
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new HP(obj4);
        }
        return RK.j;
    }

    @Override // WV.AbstractC2275yv
    public AbstractC0125Ev b() {
        AbstractC0125Ev abstractC0125Ev = this.b;
        if (abstractC0125Ev == null) {
            AbstractC0125Ev k = k();
            this.b = k;
            return k;
        }
        return abstractC0125Ev;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof AbstractC0229Iv) || !l() || !((AbstractC0229Iv) obj).l() || hashCode() == obj.hashCode()) {
                if (this != obj) {
                    if (obj instanceof Set) {
                        Set set = (Set) obj;
                        try {
                            if (size() == set.size()) {
                                if (containsAll(set)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        } catch (ClassCastException | NullPointerException unused) {
                            return false;
                        }
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int i;
        int i2 = 0;
        for (Object obj : this) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 = ~(~(i2 + i));
        }
        return i2;
    }

    public AbstractC0125Ev k() {
        Object[] array = toArray(AbstractC2275yv.a);
        C0047Bv c0047Bv = AbstractC0125Ev.b;
        return AbstractC0125Ev.i(array.length, array);
    }

    public boolean l() {
        return this instanceof C2339zv;
    }
}
