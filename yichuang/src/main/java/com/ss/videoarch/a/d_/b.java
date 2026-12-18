package com.ss.videoarch.a.d_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: IPCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static int a = -1;
    private static String b;
    private static b c;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f1298d = new ConcurrentHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, List<String>> f1299e = new ConcurrentHashMap<>();

    /* compiled from: IPCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a {
        public String a;
        public long b;
        public boolean c;
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    private b() {
    }

    public a a(String str) {
        ConcurrentHashMap<String, a> concurrentHashMap = this.f1298d;
        if (concurrentHashMap != null) {
            return (a) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), a.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void a(String str, a aVar) {
        ConcurrentHashMap<String, a> concurrentHashMap = this.f1298d;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, aVar);
        }
    }

    public List<String> b(String str) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = this.f1299e;
        if (concurrentHashMap != null) {
            return (List) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), List.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void a(String str, List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ConcurrentHashMap<String, List<String>> concurrentHashMap = this.f1299e;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, list2);
        }
    }

    public void c(String str) {
        if (str == null) {
            return;
        }
        ConcurrentHashMap<String, a> concurrentHashMap = this.f1298d;
        a aVar = concurrentHashMap != null ? (a) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), a.class, "com.byted.broadcast.lite") : null;
        if (aVar != null) {
            aVar.c = true;
        }
    }

    public void b() {
        ConcurrentHashMap<String, a> concurrentHashMap = this.f1298d;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            this.f1299e.clear();
        }
    }

    public int c() {
        return a;
    }

    public void a(int i) {
        a = i;
    }

    public String d() {
        return b;
    }

    public void d(String str) {
        b = str;
    }
}
