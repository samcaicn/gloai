package com.ss.android.ugc.aweme.framework.services;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: StaticServiceImplManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private Map<String, Object> c = new ConcurrentHashMap();
    final Set<String> a = Collections.synchronizedSet(new HashSet());

    /* renamed from: d, reason: collision with root package name */
    private Map<String, Set<Object>> f230d = new ConcurrentHashMap();
    final Set<String> b = Collections.synchronizedSet(new HashSet());

    /* compiled from: StaticServiceImplManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a {
        private static final g a = new g();
    }

    public static g a() {
        return a.a;
    }

    public <T> T a(Class<T> cls) {
        String name = cls.getName();
        T t = (T) this.c.get(name);
        return (t != null || this.a.contains(name)) ? t : (T) b(cls);
    }

    private <T> T b(Class<T> cls) {
        this.a.add(cls.getName());
        return null;
    }
}
