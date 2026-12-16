package com.ss.android.ugc.aweme.framework.services;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DowngradeImplManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    private Map<String, f> f227d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private Map<String, Object> f228e = new ConcurrentHashMap();
    final Map<String, String> a = new ConcurrentHashMap();
    final Set<String> b = Collections.synchronizedSet(new HashSet());
    final Set<String> c = Collections.synchronizedSet(new HashSet());

    /* compiled from: DowngradeImplManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class a {
        private static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    public <T> T a(Class<T> cls) {
        String name = cls.getName();
        f fVar = (f) ZeusTransformUtils.preCheckCast(this.f227d.get(name), f.class, "com.byted.broadcast.lite");
        if (fVar != null) {
            return (T) fVar.a();
        }
        T t = (T) this.f228e.get(name);
        return (t != null || this.c.contains(name)) ? t : (T) c(cls);
    }

    private <T> T c(Class<T> cls) {
        this.c.add(cls.getName());
        return null;
    }

    public boolean b(Class cls) {
        String str = (String) ZeusTransformUtils.preCheckCast(this.a.get(cls.getName()), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.b.contains(str);
    }
}
