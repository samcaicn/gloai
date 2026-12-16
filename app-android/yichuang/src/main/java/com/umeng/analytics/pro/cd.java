package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FieldMetaData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class cd implements Serializable {
    private static Map<Class<? extends br>, Map<? extends by, cd>> d = new HashMap();
    public final String a;
    public final byte b;
    public final ce c;

    public cd(String str, byte b, ce ceVar) {
        this.a = str;
        this.b = b;
        this.c = ceVar;
    }

    public static void a(Class<? extends br> cls, Map<? extends by, cd> map) {
        d.put(cls, map);
    }

    public static Map<? extends by, cd> a(Class<? extends br> cls) {
        if (!d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return d.get(cls);
    }
}
