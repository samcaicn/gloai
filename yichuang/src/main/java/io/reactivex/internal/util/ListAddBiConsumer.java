package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum ListAddBiConsumer implements BiFunction<List, Object, List> {
    INSTANCE;

    public static ListAddBiConsumer valueOf(String str) {
        return (ListAddBiConsumer) ZeusTransformUtils.preCheckCast(Enum.valueOf(ListAddBiConsumer.class, str), ListAddBiConsumer.class, "com.byted.broadcast.lite");
    }

    @Override // io.reactivex.functions.BiFunction
    public /* synthetic */ List apply(List list, Object obj) throws Exception {
        return apply2((List) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"), obj);
    }

    public static <T> BiFunction<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    /* renamed from: apply, reason: avoid collision after fix types in other method */
    public List apply2(List list, Object obj) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        list2.add(obj);
        return list2;
    }
}
