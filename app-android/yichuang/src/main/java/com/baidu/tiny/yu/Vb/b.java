package com.baidu.tiny.yu.Vb;

import android.os.Build;
import com.baidu.tiny.Tiny;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    private static final byte[] a = new byte[0];
    private static volatile Boolean b;

    public static boolean a() {
        if (b != null) {
            return b.booleanValue();
        }
        synchronized (a) {
            if (b != null) {
                return b.booleanValue();
            }
            b = Boolean.valueOf(b());
            return b.booleanValue();
        }
    }

    private static boolean b() {
        Class<?> cls;
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        try {
        } catch (Throwable th) {
            ab.yu.yu.ab.a.d(Tiny.TAG, th.toString());
        }
        if (Build.VERSION.SDK_INT < 21 || (cls = Class.forName("dalvik.system.VMRuntime")) == null || (declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0])) == null || (invoke = declaredMethod.invoke(null, new Object[0])) == null || (declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0])) == null) {
            return false;
        }
        Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
        if (invoke2 instanceof Boolean) {
            return ((Boolean) invoke2).booleanValue();
        }
        return false;
    }
}
