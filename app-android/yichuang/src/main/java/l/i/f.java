package l.i;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: _Arrays.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f extends e {
    public static final boolean e(byte[] bArr, byte b) {
        l.m.b.f.f(bArr, "$this$contains");
        return g(bArr, b) >= 0;
    }

    public static final <T> boolean f(T[] tArr, T t2) {
        l.m.b.f.f(tArr, "$this$contains");
        return h(tArr, t2) >= 0;
    }

    public static final int g(byte[] bArr, byte b) {
        l.m.b.f.f(bArr, "$this$indexOf");
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (b == bArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final <T> int h(T[] tArr, T t2) {
        l.m.b.f.f(tArr, "$this$indexOf");
        int i2 = 0;
        if (t2 == null) {
            int length = tArr.length;
            while (i2 < length) {
                if (tArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i2 < length2) {
            if (l.m.b.f.a(t2, tArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final int i(byte[] bArr, byte b) {
        l.m.b.f.f(bArr, "$this$lastIndexOf");
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (b == bArr[length]) {
                return length;
            }
        }
        return -1;
    }

    public static final char j(char[] cArr) {
        l.m.b.f.f(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final <T> T k(T[] tArr) {
        l.m.b.f.f(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final List<Byte> l(byte[] bArr, l.n.c cVar) {
        l.m.b.f.f(bArr, "$this$slice");
        l.m.b.f.f(cVar, "indices");
        return cVar.isEmpty() ? i.d() : e.b(e.d(bArr, cVar.g().intValue(), cVar.f().intValue() + 1));
    }

    public static final <T, C extends Collection<? super T>> C m(T[] tArr, C c) {
        l.m.b.f.f(tArr, "$this$toCollection");
        l.m.b.f.f(c, RtspHeaders.Values.DESTINATION);
        for (T t2 : tArr) {
            c.add(t2);
        }
        return c;
    }

    public static final <T> Set<T> n(T[] tArr) {
        l.m.b.f.f(tArr, "$this$toSet");
        int length = tArr.length;
        if (length == 0) {
            return w.b();
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(u.a(tArr.length));
            m(tArr, linkedHashSet);
            return linkedHashSet;
        }
        return v.a(tArr[0]);
    }
}
