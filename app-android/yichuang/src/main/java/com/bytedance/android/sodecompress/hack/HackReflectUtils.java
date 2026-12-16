package com.bytedance.android.sodecompress.hack;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class HackReflectUtils {
    private static Map<String, Method> sBootMethodCache = new HashMap();
    private static Map<Class<?>, Map<String, Method>> sReflectMethodCache = new HashMap();
    private static Map<Class<?>, Map<String, Field>> sReflectFieldCache = new HashMap();

    public static Method getMethod(Class<?> cls, String str) throws IllegalAccessException, InvocationTargetException {
        Method reflectMethodFromCache = getReflectMethodFromCache(cls, str);
        if (reflectMethodFromCache != null) {
            return reflectMethodFromCache;
        }
        Method bootMethodFromCache = getBootMethodFromCache("getDeclaredMethods");
        if (bootMethodFromCache == null) {
            return null;
        }
        for (Method method : (Method[]) bootMethodFromCache.invoke(cls, new Object[0])) {
            if (method.getName().equals(str)) {
                putMethodToReflectMethodCache(cls, str, method);
                return method;
            }
        }
        return reflectMethodFromCache;
    }

    public static Field getField(Class<?> cls, String str) throws IllegalAccessException, InvocationTargetException {
        Field reflectFieldFromCache = getReflectFieldFromCache(cls, str);
        if (reflectFieldFromCache != null) {
            return reflectFieldFromCache;
        }
        Method bootMethodFromCache = getBootMethodFromCache("getDeclaredFields");
        if (bootMethodFromCache == null) {
            return null;
        }
        for (Field field : (Field[]) bootMethodFromCache.invoke(cls, new Object[0])) {
            if (field.getName().equals(str)) {
                putFieldToReflectMethodCache(cls, str, field);
                return field;
            }
        }
        return reflectFieldFromCache;
    }

    private static Method getBootMethodFromCache(String str) {
        Method method = (Method) ZeusTransformUtils.preCheckCast(sBootMethodCache.get(str), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (method != null) {
            return method;
        }
        try {
            method = Class.class.getDeclaredMethod(str, new Class[0]);
            sBootMethodCache.put(str, method);
            return method;
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return method;
        }
    }

    private static Method getReflectMethodFromCache(Class<?> cls, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(sReflectMethodCache.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            return (Method) ZeusTransformUtils.preCheckCast(map.get(str), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    private static Field getReflectFieldFromCache(Class<?> cls, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(sReflectFieldCache.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            return (Field) ZeusTransformUtils.preCheckCast(map.get(str), Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    private static void putMethodToReflectMethodCache(Class<?> cls, String str, Method method) {
        Map<String, Method> map = (Map) ZeusTransformUtils.preCheckCast(sReflectMethodCache.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new HashMap<>();
            sReflectMethodCache.put(cls, map);
        }
        map.put(str, method);
    }

    private static void putFieldToReflectMethodCache(Class<?> cls, String str, Field field) {
        Map<String, Field> map = (Map) ZeusTransformUtils.preCheckCast(sReflectFieldCache.get(cls), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new HashMap<>();
            sReflectFieldCache.put(cls, map);
        }
        map.put(str, field);
    }
}
