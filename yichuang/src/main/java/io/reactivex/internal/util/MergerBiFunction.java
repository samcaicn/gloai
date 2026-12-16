package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MergerBiFunction<T> implements BiFunction<List<T>, List<T>, List<T>> {
    final Comparator<? super T> comparator;

    @Override // io.reactivex.functions.BiFunction
    public /* synthetic */ Object apply(Object obj, Object obj2) throws Exception {
        return apply((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(obj2, List.class, "com.byted.broadcast.lite"));
    }

    public MergerBiFunction(Comparator<? super T> comparator) {
        this.comparator = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<T> apply(java.util.List<T> r6, java.util.List<T> r7) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.List r7 = (java.util.List) r7
            int r0 = r6.size()
            int r1 = r7.size()
            int r0 = r0 + r1
            if (r0 != 0) goto L23
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            return r6
        L23:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            java.util.Iterator r6 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
            boolean r0 = r6.hasNext()
            r2 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r6.next()
            goto L3d
        L3c:
            r0 = r2
        L3d:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r7.next()
            goto L49
        L48:
            r3 = r2
        L49:
            if (r0 == 0) goto L73
            if (r3 == 0) goto L73
            java.util.Comparator<? super T> r4 = r5.comparator
            int r4 = r4.compare(r0, r3)
            if (r4 >= 0) goto L65
            r1.add(r0)
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r6.next()
            goto L49
        L63:
            r0 = r2
            goto L49
        L65:
            r1.add(r3)
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r7.next()
            goto L49
        L73:
            if (r0 == 0) goto L86
            r1.add(r0)
        L78:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L97
            java.lang.Object r7 = r6.next()
            r1.add(r7)
            goto L78
        L86:
            r1.add(r3)
        L89:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L97
            java.lang.Object r6 = r7.next()
            r1.add(r6)
            goto L89
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.MergerBiFunction.apply(java.util.List, java.util.List):java.util.List");
    }
}
