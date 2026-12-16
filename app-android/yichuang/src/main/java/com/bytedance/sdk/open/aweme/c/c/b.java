package com.bytedance.sdk.open.aweme.c.c;

import com.google.gson.Gson;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile b a;
    private final Gson b = com.bytedance.sdk.open.aweme.f.b.a();
    private final HashMap<String, Object> c = new HashMap<>();

    private b() {
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private <T> T b(String str, Class cls) {
        try {
            return (T) this.c.get(str);
        } catch (Exception e) {
            com.bytedance.sdk.open.aweme.f.d.d("OpenSettingsManager", e);
            return null;
        }
    }

    public <T> T a(String str, Class<T> cls) {
        T t;
        try {
            t = (T) b(str, cls);
            if (t != null) {
                return t;
            }
            try {
                T t2 = (T) this.b.fromJson(a.a().a(str).toString(), (Class) cls);
                if (t2 == null) {
                    return t;
                }
                this.c.put(str, t2);
                return t2;
            } catch (Exception unused) {
                return t;
            } catch (Throwable th) {
                th = th;
                com.bytedance.sdk.open.aweme.f.d.d("OpenSettingsManager", th);
                return t;
            }
        } catch (Throwable th2) {
            th = th2;
            t = null;
        }
    }

    public <T> T a(String str, Class<T> cls, T t) {
        T t2 = (T) a(str, cls);
        if (t2 != null) {
            return t2;
        }
        if (t != null) {
            this.c.put(str, t);
        }
        return t;
    }
}
