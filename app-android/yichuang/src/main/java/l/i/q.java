package l.i;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* compiled from: _Collections.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class q extends p {
    public static final <T> T i(List<? extends T> list) {
        l.m.b.f.f(list, "$this$first");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final <T> T j(List<? extends T> list, int i2) {
        l.m.b.f.f(list, "$this$getOrNull");
        if (i2 < 0 || i2 > i.e(list)) {
            return null;
        }
        return list.get(i2);
    }

    public static final <T, A extends Appendable> A k(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        l.m.b.f.f(iterable, "$this$joinTo");
        l.m.b.f.f(a, "buffer");
        l.m.b.f.f(charSequence, "separator");
        l.m.b.f.f(charSequence2, "prefix");
        l.m.b.f.f(charSequence3, "postfix");
        l.m.b.f.f(charSequence4, "truncated");
        a.append(charSequence2);
        int i3 = 0;
        for (T t2 : iterable) {
            i3++;
            if (i3 > 1) {
                a.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            l.p.d.a(a, t2, function1);
        }
        if (i2 >= 0 && i3 > i2) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <T> String l(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        l.m.b.f.f(iterable, "$this$joinToString");
        l.m.b.f.f(charSequence, "separator");
        l.m.b.f.f(charSequence2, "prefix");
        l.m.b.f.f(charSequence3, "postfix");
        l.m.b.f.f(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        k(iterable, sb, charSequence, charSequence2, charSequence3, i2, charSequence4, function1);
        String sb2 = sb.toString();
        l.m.b.f.b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static /* synthetic */ String m(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        int i4 = (i3 & 8) != 0 ? -1 : i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            function1 = null;
        }
        return l(iterable, charSequence, charSequence5, charSequence6, i4, charSequence7, function1);
    }

    public static final <T> T n(List<? extends T> list) {
        l.m.b.f.f(list, "$this$last");
        if (!list.isEmpty()) {
            return list.get(i.e(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final <T> T o(Iterable<? extends T> iterable) {
        l.m.b.f.f(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) p((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            if (it.hasNext()) {
                throw new IllegalArgumentException("Collection has more than one element.");
            }
            return next;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T p(List<? extends T> list) {
        l.m.b.f.f(list, "$this$single");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static final <T, C extends Collection<? super T>> C q(Iterable<? extends T> iterable, C c) {
        l.m.b.f.f(iterable, "$this$toCollection");
        l.m.b.f.f(c, RtspHeaders.Values.DESTINATION);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> List<T> r(Iterable<? extends T> iterable) {
        l.m.b.f.f(iterable, "$this$toList");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return i.d();
            }
            if (size != 1) {
                return t(collection);
            }
            return h.b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        return i.f(s(iterable));
    }

    public static final <T> List<T> s(Iterable<? extends T> iterable) {
        l.m.b.f.f(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            return t((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        q(iterable, arrayList);
        return arrayList;
    }

    public static final <T> List<T> t(Collection<? extends T> collection) {
        l.m.b.f.f(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }
}
