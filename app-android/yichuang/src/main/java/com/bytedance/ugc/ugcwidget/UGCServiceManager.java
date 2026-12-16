package com.bytedance.ugc.ugcwidget;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UGCServiceManager {
    private static a callback;
    private static final Map<Class, Object> implMap = new ConcurrentHashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        Map<Class, Class> a();
    }

    private static <T> Constructor<T> checkClass(Class<T> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isAbstract(modifiers)) {
            throw new RuntimeException("UGCServiceManager DO NOT support abstract class with " + cls.getName());
        }
        if (Modifier.isInterface(modifiers)) {
            throw new RuntimeException("UGCServiceManager DO NOT support interface class with " + cls.getName());
        }
        return cls.getConstructor(new Class[0]);
    }

    public static void setCallback(a aVar) {
        callback = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static <T> T getService(Class<T> cls) {
        Map<Class, Object> map = implMap;
        T t = (T) map.get(cls);
        if (t == null) {
            Constructor checkClass = checkClass(cls);
            a aVar = callback;
            Map<Class, Class> a2 = aVar != null ? aVar.a() : null;
            Class<?> cls2 = a2 != null ? (Class) ZeusTransformUtils.preCheckCast(a2.get(cls), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            if (cls2 != null) {
                checkClass = checkClass(cls2);
                if (!cls.isAssignableFrom(cls2)) {
                    throw new RuntimeException("UGCServiceManager " + cls2.getName() + " DO NOT IMPLEMENT " + cls.getName());
                }
            }
            try {
                t = (T) checkClass.newInstance(new Object[0]);
                map.put(cls, t);
            } catch (Throwable th) {
                throw new RuntimeException("UGCServiceManager UNKNOWN exception found with " + cls.getName(), th);
            }
        }
        return t;
    }
}
