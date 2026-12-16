package com.bytedance.android.live.base.api.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class Reflector {
    protected Object mCaller;
    protected Constructor mConstructor;
    protected Field mField;
    protected Method mMethod;
    protected HashMap<String, SoftReference<Method>> mMethodCache = new HashMap<>();
    protected Class<?> mType;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class ReflectedException extends Exception {
        public ReflectedException(String str) {
            super(str);
        }

        public ReflectedException(String str, Throwable th) {
            super(str, th);
        }
    }

    public static Reflector on(String str) throws ReflectedException {
        return on(str, true, Reflector.class.getClassLoader());
    }

    public static Reflector on(String str, boolean z) throws ReflectedException {
        return on(str, z, Reflector.class.getClassLoader());
    }

    public static Reflector on(String str, boolean z, ClassLoader classLoader) throws ReflectedException {
        try {
            return on(Class.forName(str, z, classLoader));
        } catch (ClassNotFoundException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public static Reflector on(Class<?> cls) {
        Reflector reflector = new Reflector();
        reflector.mType = cls;
        return reflector;
    }

    public static Reflector with(Object obj) throws ReflectedException {
        return on(obj.getClass()).bind(obj);
    }

    public Reflector constructor(Class<?>... clsArr) throws ReflectedException {
        try {
            Constructor<?> declaredConstructor = this.mType.getDeclaredConstructor(clsArr);
            this.mConstructor = declaredConstructor;
            declaredConstructor.setAccessible(true);
            this.mField = null;
            this.mMethod = null;
            return this;
        } catch (NoSuchMethodException | SecurityException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public <R> R newInstance(Object... objArr) throws ReflectedException {
        Constructor constructor = this.mConstructor;
        if (constructor == null) {
            throw new ReflectedException("Constructor was null!");
        }
        try {
            return (R) constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            e = e;
            throw new ReflectedException("Oops!", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new ReflectedException("Oops!", e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new ReflectedException("Oops!", e);
        } catch (InvocationTargetException e4) {
            throw new ReflectedException("Oops!", e4.getTargetException());
        }
    }

    public Object checked(Object obj) throws ReflectedException {
        if (obj == null || ZeusTransformUtils.instanceOf(this.mType, obj)) {
            return obj;
        }
        throw new ReflectedException("Caller [" + obj + "] is not a instance of type [" + this.mType + "]!");
    }

    public void check(Object obj, Member member, String str) throws ReflectedException {
        Member member2 = (Member) ZeusTransformUtils.wrapperContextForParams(member, Member.class, "com.byted.broadcast.lite");
        if (member2 == null) {
            throw new ReflectedException(str + " was null!");
        }
        if (obj == null && !Modifier.isStatic(member2.getModifiers())) {
            throw new ReflectedException("Need a caller!");
        }
        checked(obj);
    }

    public void checkName(String str, String str2) throws ReflectedException {
        if (str == null || str.isEmpty()) {
            throw new ReflectedException(str2 + " name was null!");
        }
    }

    public Reflector bind(Object obj) throws ReflectedException {
        this.mCaller = checked(obj);
        return this;
    }

    public Reflector unbind() {
        this.mCaller = null;
        return this;
    }

    public Reflector field(String str) throws ReflectedException {
        checkName(str, "Field");
        try {
            Field findField = findField(str);
            this.mField = findField;
            findField.setAccessible(true);
            this.mConstructor = null;
            this.mMethod = null;
            return this;
        } catch (NoSuchFieldException | SecurityException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public Field findField(String str) throws NoSuchFieldException {
        try {
            return this.mType.getField(str);
        } catch (NoSuchFieldException | SecurityException e) {
            for (Class<?> cls = this.mType; cls != null; cls = cls.getSuperclass()) {
                try {
                    return cls.getDeclaredField(str);
                } catch (NoSuchFieldException | SecurityException unused) {
                }
            }
            throw e;
        }
    }

    public <R> R get() throws ReflectedException {
        return (R) get(this.mCaller);
    }

    public <R> R get(Object obj) throws ReflectedException {
        check(obj, this.mField, "Field");
        try {
            return (R) this.mField.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public Reflector set(Object obj) throws ReflectedException {
        return set(this.mCaller, obj);
    }

    public Reflector set(Object obj, Object obj2) throws ReflectedException {
        check(obj, this.mField, "Field");
        try {
            this.mField.set(obj, obj2);
            return this;
        } catch (IllegalAccessException | IllegalArgumentException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public Reflector method(String str, Class<?>... clsArr) throws ReflectedException {
        checkName(str, "Method");
        try {
            Method findMethod = findMethod(str, clsArr);
            this.mMethod = findMethod;
            findMethod.setAccessible(true);
            this.mConstructor = null;
            this.mField = null;
            return this;
        } catch (NoSuchMethodException | SecurityException e) {
            throw new ReflectedException("Oops!", e);
        }
    }

    public Method findMethod(String str, Class<?>... clsArr) throws NoSuchMethodException {
        String concatKey = concatKey(str, clsArr);
        try {
            SoftReference softReference = (SoftReference) ZeusTransformUtils.preCheckCast(this.mMethodCache.get(concatKey), SoftReference.class, "com.byted.broadcast.lite");
            Method method = softReference != null ? (Method) ZeusTransformUtils.preCheckCast(softReference.get(), Method.class, "com.byted.broadcast.lite") : null;
            if (method != null) {
                return method;
            }
            Method method2 = this.mType.getMethod(str, clsArr);
            this.mMethodCache.put(concatKey, new SoftReference<>(method2));
            return method2;
        } catch (NoSuchMethodException | SecurityException e) {
            for (Class<?> cls = this.mType; cls != null; cls = cls.getSuperclass()) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    this.mMethodCache.put(concatKey, new SoftReference<>(declaredMethod));
                    return declaredMethod;
                } catch (NoSuchMethodException | SecurityException unused) {
                }
            }
            throw e;
        }
    }

    public <R> R call(Object... objArr) throws ReflectedException {
        return (R) callByCaller(this.mCaller, objArr);
    }

    public <R> R callByCaller(Object obj, Object... objArr) throws ReflectedException {
        check(obj, this.mMethod, "Method");
        try {
            return (R) this.mMethod.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            e = e;
            throw new ReflectedException("Oops!", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new ReflectedException("Oops!", e);
        } catch (InvocationTargetException e3) {
            throw new ReflectedException("Oops!", e3.getTargetException());
        }
    }

    private String concatKey(String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        if (clsArr != null && clsArr.length != 0) {
            for (Class<?> cls : clsArr) {
                sb.append(cls.getCanonicalName().replace(".", "_"));
                sb.append("_");
            }
        }
        return sb.toString();
    }
}
