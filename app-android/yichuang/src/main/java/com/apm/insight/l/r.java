package com.apm.insight.l;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private static int f735a;

    public static int a(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Integer.parseInt(String.valueOf(obj));
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    public static Float a(Map<? super String, Float> map) {
        Iterator it = ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).values().iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            Float f2 = (Float) ZeusTransformUtils.preCheckCast(it.next(), Float.class, "com.byted.broadcast.lite");
            if (f2 != null) {
                f += f2.floatValue();
            }
        }
        return Float.valueOf(f);
    }

    public static Long a(Map<? super String, Long> map, String str, Long l) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (str == null || map2 == null) {
            return -1L;
        }
        Long l2 = (Long) ZeusTransformUtils.preCheckCast(map2.get(str), Long.class, "com.byted.broadcast.lite");
        if (l2 != null) {
            l = Long.valueOf(l2.longValue() + l.longValue());
        }
        map2.put(str, l);
        return l;
    }

    public static void a(JSONObject jSONObject) {
    }

    public static boolean a(int i) {
        return false;
    }

    public static int b(int i) {
        if (i == 0) {
            return 4;
        }
        if (i == 1) {
            return 8;
        }
        if (i == 2) {
            return 16;
        }
        if (i == 3) {
            return 32;
        }
        if (i != 4) {
            return i != 5 ? 0 : 128;
        }
        return 64;
    }
}
