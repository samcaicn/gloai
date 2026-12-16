package com.lynx.tasm.behavior.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: LynxUIMethodsCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    static HashMap<Class, HashMap<String, Method>> a = new HashMap<>();

    public static HashMap<String, Method> a(Class<? extends LynxBaseUI> cls) {
        if (cls == null) {
            return null;
        }
        return b(cls);
    }

    private static HashMap<String, Method> b(Class<?> cls) {
        if (a.containsKey(cls)) {
            return (HashMap) ZeusTransformUtils.preCheckCast(a.get(cls), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        HashMap<String, Method> hashMap = new HashMap<>();
        for (Method method : cls.getDeclaredMethods()) {
            if (((LynxUIMethod) ZeusTransformUtils.preCheckCast(method.getAnnotation(LynxUIMethod.class), LynxUIMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                hashMap.put(method.getName(), method);
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            hashMap.putAll(b(superclass));
        }
        a.put(cls, hashMap);
        return hashMap;
    }
}
