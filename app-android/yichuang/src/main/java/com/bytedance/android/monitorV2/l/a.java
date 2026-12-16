package com.bytedance.android.monitorV2.l;

import com.bytedance.android.monitorV2.util.c;
import com.bytedance.android.monitorV2.util.j;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: ALogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a {
    private static final HashMap<String, Method> a = new HashMap<>();
    private static boolean b = false;

    private static Method a(String str) {
        HashMap<String, Method> hashMap = a;
        if (hashMap.containsKey(str)) {
            return (Method) ZeusTransformUtils.preCheckCast(hashMap.get(str), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Method b2 = b(str);
        hashMap.put(str, b2);
        return b2;
    }

    private static Method b(String str) {
        try {
            return j.a((Class<?>) ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (Class<?>[]) new Class[]{String.class, String.class});
        } catch (ClassNotFoundException e) {
            c.a(e);
            return null;
        }
    }

    private static boolean a() {
        if (b) {
            return true;
        }
        try {
            Method a2 = j.a((Class<?>) ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "isInitSuccess", (Class<?>[]) null);
            a2.setAccessible(true);
            b = ((Boolean) ZeusTransformUtils.preCheckCast(a2.invoke(null, null), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (ClassNotFoundException e) {
            c.a(e);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        return b;
    }

    private static boolean a(Method method, String str, String str2) {
        if (a() && method != null) {
            try {
                method.invoke(null, str, str2);
                return true;
            } catch (Throwable th) {
                c.a(th);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str, String str2) {
        return a(a("d"), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(String str, String str2) {
        return a(a("i"), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(String str, String str2) {
        return a(a("e"), str, str2);
    }
}
