package com.bytedance.applog.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ReflectUtils {
    public static Class<?> getClassByName(String str) {
        try {
            return ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static boolean hasClass(String str) {
        return getClassByName(str) != null;
    }

    public static boolean isInstance(Object obj, String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                Class<?> classByName = getClassByName(str);
                if (classByName != null && ZeusTransformUtils.instanceOf(classByName, obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Class<?> getCurrentClass(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                Class<?> classByName = getClassByName(str);
                if (classByName != null) {
                    return classByName;
                }
            }
        }
        return null;
    }

    public static Object getFieldValue(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }
}
