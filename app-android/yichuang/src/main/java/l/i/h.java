package l.i;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: CollectionsJVM.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class h {
    public static final <T> Object[] a(T[] tArr, boolean z) {
        l.m.b.f.f(tArr, "$this$copyToArrayOfAny");
        if (z && l.m.b.f.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        l.m.b.f.b(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
        return copyOf;
    }

    public static final <T> List<T> b(T t2) {
        List<T> singletonList = Collections.singletonList(t2);
        l.m.b.f.b(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
