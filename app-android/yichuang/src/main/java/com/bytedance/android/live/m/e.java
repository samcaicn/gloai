package com.bytedance.android.live.m;

import android.util.Log;
import com.bytedance.android.live.base.IService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    private static final ConcurrentHashMap<Class, Object> a = new ConcurrentHashMap<>();

    public static <T extends IService> T a(Class<T> cls) {
        IService iService;
        T t = (T) ZeusTransformUtils.preCheckCast(a.get(cls), IService.class, "com.byted.broadcast.lite");
        if (t == null) {
            try {
                if (com.bytedance.android.live.m.a_.a.b(cls)) {
                    iService = (IService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.a_.a.a(cls), IService.class, "com.byted.broadcast.lite");
                    if (iService != null) {
                        try {
                            a(cls, iService);
                        } catch (Exception unused) {
                        }
                    }
                    t = (T) iService;
                }
            } catch (Exception unused2) {
                return t;
            }
        }
        if (t != null) {
            return t;
        }
        iService = (IService) ZeusTransformUtils.preCheckCast(a(cls, "$$Impl"), IService.class, "com.byted.broadcast.lite");
        a(cls, iService);
        return (T) iService;
    }

    public static <T extends IService> void a(Class<T> cls, T t) {
        IService iService = (IService) ZeusTransformUtils.wrapperContextForParams(t, IService.class, "com.byted.broadcast.lite");
        if (iService == null) {
            Log.w("TTLiveSDK", "crashing, if you're intend to cancel register, call #unregisterService");
        } else {
            a.put(cls, iService);
        }
    }

    static <T, C> T a(Class<C> cls, String str) {
        String str2;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String str3 = canonicalName.replace('.', '_') + str;
        try {
            ClassLoader classLoader = e.class.getClassLoader();
            if (name.isEmpty()) {
                str2 = str3;
            } else {
                str2 = name + "." + str3;
            }
            return (T) classLoader.loadClass(str2).newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor" + cls.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
        }
    }
}
