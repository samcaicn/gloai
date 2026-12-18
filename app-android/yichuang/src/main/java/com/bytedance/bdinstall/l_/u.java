package com.bytedance.bdinstall.l_;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: SystemPropertiesWithCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class u {
    private static final t a = new t();
    private static final Map<String, Object> b = new ConcurrentHashMap();

    public static Object a(String str) throws IllegalArgumentException {
        Map<String, Object> map = b;
        Object obj = map.get(str);
        if (obj != null) {
            return obj;
        }
        String a2 = a.a(str);
        if (a2 != null) {
            map.put(str, a2);
        }
        return a2;
    }
}
