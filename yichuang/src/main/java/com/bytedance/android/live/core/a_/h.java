package com.bytedance.android.live.core.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import java.util.List;

/* compiled from: SingleListCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h<V> extends f<String, V> {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(String str, List list) throws Exception {
        return (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(String str, List list, Integer num, List list2) throws Exception {
        return (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
    }

    public static String b() {
        return "single.memory.list.cache.default.key";
    }

    public h() {
        this(new Function() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$RwKrJ-3cQR1rd7rxfxjP98hRrQw
            public final Object apply(Object obj) {
                return Integer.valueOf(((String) obj).hashCode());
            }
        });
    }

    public h(Function<String, Integer> function) {
        this((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), new Function4() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$h$60u-P9NTO84KJHFrNILC0sNGa84
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                List a2;
                a2 = h.a((String) obj, (List) obj2, (Integer) obj3, (List) obj4);
                return a2;
            }
        }, new BiFunction() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$h$5S3EbpOR8rgP0I1r0qzELr3y_qM
            public final Object apply(Object obj, Object obj2) {
                List a2;
                a2 = h.a((String) obj, (List) obj2);
                return a2;
            }
        });
    }

    public h(Function<String, Integer> function, Function4<String, List<V>, Integer, List<V>, List<V>> function4, BiFunction<String, List<V>, List<V>> biFunction) {
        super((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), (Function4) ZeusTransformUtils.wrapperContextForParams(function4, Function4.class, "com.byted.broadcast.lite"), (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite"));
    }
}
