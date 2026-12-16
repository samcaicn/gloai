package com.facebook.cache.a;

import com.facebook.cache.a.a;
import javax.annotation.Nullable;

/* compiled from: NoOpCacheErrorLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements a {
    private static g a;

    @Override // com.facebook.cache.a.a
    public void a(a.EnumC0114a enumC0114a, Class<?> cls, String str, @Nullable Throwable th) {
    }

    private g() {
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (a == null) {
                a = new g();
            }
            gVar = a;
        }
        return gVar;
    }
}
