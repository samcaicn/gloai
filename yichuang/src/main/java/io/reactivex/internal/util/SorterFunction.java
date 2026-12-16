package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Function;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SorterFunction<T> implements Function<List<T>, List<T>> {
    final Comparator<? super T> comparator;

    @Override // io.reactivex.functions.Function
    public /* synthetic */ Object apply(Object obj) throws Exception {
        return apply((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
    }

    public SorterFunction(Comparator<? super T> comparator) {
        this.comparator = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
    }

    public List<T> apply(List<T> list) throws Exception {
        List<T> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Collections.sort(list2, this.comparator);
        return list2;
    }
}
