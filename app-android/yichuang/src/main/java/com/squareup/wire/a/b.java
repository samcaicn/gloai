package com.squareup.wire.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;

/* compiled from: Internal.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    public static <T> List<T> a() {
        return new c(Collections.emptyList());
    }

    public static <T> List<T> a(String str, List<T> list) {
        List<T> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            throw new NullPointerException(str + " == null");
        }
        if (ZeusTransformUtils.instanceOf(list2, c.class)) {
            list2 = ((c) ZeusTransformUtils.preCheckCast(list2, c.class, "com.byted.broadcast.lite")).a;
        }
        if (list2 == Collections.emptyList() || ZeusTransformUtils.instanceOf(list2, a.class)) {
            return list2;
        }
        a aVar = new a(list2);
        if (!aVar.contains(null)) {
            return aVar;
        }
        throw new IllegalArgumentException(str + ".contains(null)");
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
