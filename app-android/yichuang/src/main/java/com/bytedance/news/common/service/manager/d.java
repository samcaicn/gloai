package com.bytedance.news.common.service.manager;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static final ConcurrentHashMap<Class, Object> a = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class, a<?>> b = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<Class, c> c = new ConcurrentHashMap<>();

    public static <T> T a(Class<T> cls) {
        T t = (T) a.get(cls);
        if (t == null) {
            synchronized (d.class) {
                ConcurrentHashMap<Class, a<?>> concurrentHashMap = b;
                a aVar = (a) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(cls), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar != null) {
                    T t2 = (T) aVar.a();
                    concurrentHashMap.remove(cls);
                    if (t2 != null) {
                        a(cls, t2);
                        return t2;
                    }
                }
                T t3 = (T) b.a(cls);
                if (t3 != null) {
                    a(cls, t3);
                    return t3;
                }
                synchronized (cls) {
                    t = (T) b(cls);
                    if (t != null) {
                        a(cls, t);
                        return t;
                    }
                }
            }
        }
        return t;
    }

    private static <T> void a(Class<T> cls, T t) {
        a.put(cls, t);
        ConcurrentHashMap<Class, c> concurrentHashMap = c;
        c cVar = (c) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(cls), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar != null) {
            cVar.a(t);
            concurrentHashMap.remove(cls);
        }
    }

    private static <T> T b(Class<T> cls) {
        try {
            Object newInstance = ZeusTransformUtils.forName(String.format("%s__ServiceProxy", cls.getName()), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance();
            if (ZeusTransformUtils.instanceOf(newInstance, IServiceProxy.class)) {
                return (T) ((IServiceProxy) ZeusTransformUtils.preCheckCast(newInstance, IServiceProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).newInstance();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
