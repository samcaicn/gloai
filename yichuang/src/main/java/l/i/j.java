package l.i;

import java.util.Collection;

/* compiled from: Iterables.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class j extends i {
    public static final <T> int h(Iterable<? extends T> iterable, int i2) {
        l.m.b.f.f(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i2;
    }
}
