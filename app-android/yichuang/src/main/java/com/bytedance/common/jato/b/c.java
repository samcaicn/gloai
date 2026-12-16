package com.bytedance.common.jato.b;

import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: DoubleReflector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static Method a;
    private static Method b;
    private static Method c;
    private static Method d;

    static {
        try {
            a = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            c = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            d = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable unused) {
        }
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) throws Exception {
        Method method;
        Method method2 = (Build.VERSION.SDK_INT < 29 || (method = b) == null) ? null : (Method) ZeusTransformUtils.preCheckCast(method.invoke(cls, str, clsArr), Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return method2 == null ? cls.getDeclaredMethod(str, clsArr) : method2;
    }

    public static Constructor a(Class<?> cls, Class<?>... clsArr) throws Exception {
        Method method;
        Constructor constructor = (Build.VERSION.SDK_INT < 29 || (method = c) == null) ? null : (Constructor) ZeusTransformUtils.preCheckCast(method.invoke(cls, clsArr), Constructor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return constructor == null ? cls.getDeclaredConstructor(clsArr) : constructor;
    }

    public static Class<?> a(String str) throws Exception {
        Method method;
        Class<?> cls = null;
        if (Build.VERSION.SDK_INT >= 29 && (method = d) != null) {
            cls = (Class) ZeusTransformUtils.preCheckCast(method.invoke(null, str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return cls == null ? ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : cls;
    }
}
