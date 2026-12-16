package com.facebook.common.g;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.IdentityHashMap;
import java.util.Map;

/* compiled from: SharedReference.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d<T> {
    private static final Map<Object, Integer> a = new IdentityHashMap();
    private T b;
    private int c;
    private final c<T> d;

    public d(T t, c<T> cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (T) h.a(t);
        this.d = (c) ZeusTransformUtils.preCheckCast(h.a(cVar2), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = 1;
        a(t);
    }

    private static void a(Object obj) {
        Map<Object, Integer> map = a;
        synchronized (map) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(map.get(obj), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num == null) {
                map.put(obj, 1);
            } else {
                map.put(obj, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    private static void b(Object obj) {
        Map<Object, Integer> map = a;
        synchronized (map) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(map.get(obj), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num == null) {
                com.facebook.common.d.a.d("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
            } else if (num.intValue() == 1) {
                map.remove(obj);
            } else {
                map.put(obj, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    public synchronized T a() {
        return this.b;
    }

    public synchronized boolean b() {
        return this.c > 0;
    }

    public static boolean a(d<?> dVar) {
        return dVar != null && dVar.b();
    }

    public synchronized void c() {
        f();
        this.c++;
    }

    public void d() {
        T t;
        if (e() == 0) {
            synchronized (this) {
                t = this.b;
                this.b = null;
            }
            this.d.a(t);
            b(t);
        }
    }

    private synchronized int e() {
        int i;
        f();
        h.a(this.c > 0);
        i = this.c - 1;
        this.c = i;
        return i;
    }

    private void f() {
        if (!a((d<?>) this)) {
            throw new a();
        }
    }

    /* compiled from: SharedReference.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RuntimeException {
        public a() {
            super("Null shared reference");
        }
    }
}
