package com.bytedance.android.livesdk.livebuild;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DiffManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static Map<Class, b<?>> a;

    static {
        c.a();
    }

    public static void a(Class cls, b bVar) {
        b<?> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (a == null) {
            a = new HashMap();
        }
        a.put(cls, bVar2);
    }

    public static <T> T a(Class<T> cls) {
        b bVar;
        Map<Class, b<?>> map = a;
        if (map == null || !map.containsKey(cls) || (bVar = (b) ZeusTransformUtils.preCheckCast(a.get(cls), b.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return (T) bVar.a();
    }
}
