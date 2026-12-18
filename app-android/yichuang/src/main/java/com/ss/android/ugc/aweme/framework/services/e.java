package com.ss.android.ugc.aweme.framework.services;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {
    final ConcurrentHashMap<Class<?>, Set<f<?>>> a;
    final Map<Class<?>, Map<String, f<?>>> b;
    public volatile boolean c;

    /* renamed from: d, reason: collision with root package name */
    final Set<Class<?>> f229d;

    public <T> T a(Class<T> cls, boolean z) {
        return (T) a(cls, z, this.c);
    }

    public <T> T a(Class<T> cls) {
        return (T) a(cls, false);
    }

    public <T> T a(Class<T> cls, boolean z, boolean z2) {
        return (T) a(cls, z, z2, false);
    }

    public <T> T b(Class<T> cls) {
        return (T) a(cls, false, this.c, true);
    }

    public <T> T a(Class<T> cls, boolean z, boolean z2, boolean z3) {
        T t;
        boolean z4;
        if (z3 || !c.a().b(cls)) {
            t = null;
            z4 = false;
        } else {
            t = (T) c.a().a(cls);
            if (t != null) {
                return t;
            }
            z4 = true;
        }
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.a.get(cls), Set.class, "com.byted.broadcast.lite");
        if (set != null && !set.isEmpty() && !z) {
            t = (T) ((f) ZeusTransformUtils.preCheckCast(set.toArray()[0], glide.class, "com.byted.broadcast.lite")).a();
        }
        if (t != null) {
            c(cls);
            return t;
        }
        T t2 = (T) g.a().a(cls);
        if (t2 != null) {
            c(cls);
            return t2;
        }
        if (z3) {
            return null;
        }
        T t3 = (T) d(cls);
        if (t3 != null) {
            c(cls);
            return t3;
        }
        if (!z4) {
            t3 = (T) c.a().a(cls);
        }
        if (t3 != null || !z2) {
            return t3;
        }
        new d();
        return (T) d.a(cls);
    }

    private void c(Class cls) {
        this.f229d.add(cls);
    }

    private <T> T d(Class<T> cls) {
        Iterator a2 = com.ss.android.ugc.aweme.framework.services.a.a(cls);
        if (a2.hasNext()) {
            return (T) a2.next();
        }
        return null;
    }

    public static e a() {
        return a.a;
    }

    private e() {
        this.a = new ConcurrentHashMap<>();
        this.b = Collections.synchronizedMap(new HashMap());
        this.c = true;
        this.f229d = Collections.synchronizedSet(new HashSet());
    }

    /* compiled from: ServiceManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class a {
        private static final e a = new e();
    }
}
