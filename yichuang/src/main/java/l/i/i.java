package l.i;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* compiled from: Collections.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class i extends h {
    public static final <T> ArrayList<T> c(T... tArr) {
        l.m.b.f.f(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new b(tArr, true));
    }

    public static final <T> List<T> d() {
        return EmptyList.INSTANCE;
    }

    public static final <T> int e(List<? extends T> list) {
        l.m.b.f.f(list, "$this$lastIndex");
        return list.size() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> f(List<? extends T> list) {
        l.m.b.f.f(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : h.b(list.get(0));
        }
        return d();
    }

    public static final void g() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
