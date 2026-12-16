package com.bytedance.android.brick.runtime;

import java.lang.reflect.Method;

/* compiled from: PrimitiveDefaults.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Double f1927a = Double.valueOf(0.0d);

    /* renamed from: b, reason: collision with root package name */
    private static final Float f1928b = Float.valueOf(0.0f);

    public static <T> T a(Method method) {
        Class<?> returnType = method.getReturnType();
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            return (T) Boolean.FALSE;
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            return (T) (char) 0;
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            return (T) (byte) 0;
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            return (T) (short) 0;
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            return (T) 0;
        }
        if (returnType == Long.TYPE || returnType == Long.class) {
            return (T) 0L;
        }
        if (returnType == Float.TYPE || returnType == Float.class) {
            return (T) f1928b;
        }
        if (returnType == Double.TYPE || returnType == Double.class) {
            return (T) f1927a;
        }
        return null;
    }
}
