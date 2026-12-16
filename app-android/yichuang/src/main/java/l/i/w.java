package l.i;

import java.util.Set;
import kotlin.collections.EmptySet;

/* compiled from: Sets.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class w extends v {
    public static final <T> Set<T> b() {
        return EmptySet.INSTANCE;
    }

    public static final <T> Set<T> c(T... tArr) {
        l.m.b.f.f(tArr, "elements");
        return tArr.length > 0 ? f.n(tArr) : b();
    }
}
