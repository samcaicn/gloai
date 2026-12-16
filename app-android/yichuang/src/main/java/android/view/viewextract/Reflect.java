package android.view.viewextract;

import android.text.TextUtils;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
class Reflect {
    private Constructor mConstructor;
    private Field mField;
    private Method mMethod;
    private final Object mObject;
    private final Class<?> mType;

    private Reflect(Class<?> type) {
        this(type, null);
    }

    private Reflect(Class<?> type, Object object) {
        this.mType = type;
        this.mObject = object;
    }

    public Reflect construct(Class<?>... types) throws ReflectException {
        try {
            this.mConstructor = this.mType.getDeclaredConstructor(types);
            accessible(this.mConstructor);
            return this;
        } catch (NoSuchMethodException e) {
            throw new ReflectException(e);
        }
    }

    public <T> T newInstance(Object... objArr) throws ReflectException {
        try {
            return (T) this.mConstructor.newInstance(objArr);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            throw new ReflectException(e);
        }
    }

    public static Reflect on(Object obj) throws ReflectException {
        return new Reflect(obj == null ? Object.class : obj.getClass(), obj);
    }

    public static Reflect on(Class<?> clazz) throws ReflectException {
        return new Reflect(clazz);
    }

    public static Reflect on(String className) throws ReflectException {
        return on(forName(className));
    }

    public static Reflect on(String className, ClassLoader classLoader) throws ReflectException {
        return on(forName(className, classLoader));
    }

    private static Class<?> forName(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    private static Class<?> forName(String name, ClassLoader classLoader) {
        try {
            return Class.forName(name, true, classLoader);
        } catch (ClassNotFoundException e) {
            throw new ReflectException(e);
        }
    }

    public Class<?> getType() {
        return this.mType;
    }

    public Reflect field(String name) throws ReflectException {
        try {
            this.mField = getField(name);
            return this;
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    public void set(Object value) throws ReflectException {
        try {
            this.mField.set(this.mObject, value);
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    public <T> T get() throws ReflectException {
        try {
            return (T) this.mField.get(this.mObject);
        } catch (IllegalAccessException e) {
            throw new ReflectException(e);
        }
    }

    private Field getField(String name) throws IllegalAccessException {
        Field field = getAccessibleField(name);
        if ((field.getModifiers() & 16) == 16) {
            try {
                Field modifiersField = Field.class.getDeclaredField("modifiers");
                modifiersField.setAccessible(true);
                modifiersField.setInt(field, field.getModifiers() & (-17));
            } catch (NoSuchFieldException e) {
                field.setAccessible(true);
            }
        }
        return field;
    }

    private Field getAccessibleField(String name) {
        Class<?> type = this.mType;
        try {
            return (Field) accessible(type.getField(name));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) accessible(type.getDeclaredField(name));
                } catch (NoSuchFieldException e2) {
                    type = type.getSuperclass();
                    if (type == null) {
                        throw new ReflectException(e);
                    }
                }
            } while (type == null);
            throw new ReflectException(e);
        }
    }

    public Reflect setMethod(Method method) {
        this.mMethod = method;
        return this;
    }

    public Method getMethod() {
        return this.mMethod;
    }

    public Reflect methodWithParamCount(String name, int paramCount) throws ReflectException {
        Class<?> type = this.mType;
        Method[] methods = type.getMethods();
        for (Method method : methods) {
            if (TextUtils.equals(name, method.getName()) && paramCount == method.getParameterCount()) {
                this.mMethod = method;
                accessible(this.mMethod);
                return this;
            }
        }
        do {
            Method[] declaredMethods = type.getDeclaredMethods();
            for (Method method2 : declaredMethods) {
                if (TextUtils.equals(name, method2.getName()) && paramCount == method2.getParameterCount()) {
                    this.mMethod = method2;
                    accessible(this.mMethod);
                    return this;
                }
            }
            type = type.getSuperclass();
        } while (type != null);
        throw new ReflectException(new NoSuchMethodException());
    }

    public Reflect method(String name, Class<?>... types) throws ReflectException {
        try {
            this.mMethod = exactMethod(name, types);
            accessible(this.mMethod);
            return this;
        } catch (NoSuchMethodException e) {
            throw new ReflectException(e);
        }
    }

    public <T> T invoke(Object... objArr) throws ReflectException {
        try {
            return (T) this.mMethod.invoke(this.mObject, objArr);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new ReflectException(e);
        }
    }

    private Method exactMethod(String name, Class<?>[] types) throws NoSuchMethodException {
        Class<?> type = this.mType;
        try {
            return type.getMethod(name, types);
        } catch (NoSuchMethodException e) {
            do {
                try {
                    return type.getDeclaredMethod(name, types);
                } catch (NoSuchMethodException e2) {
                    type = type.getSuperclass();
                    if (type == null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (type == null);
            throw new NoSuchMethodException();
        }
    }

    private Class<?>[] getArgsType(Object... args) {
        if (args == null) {
            return new Class[0];
        }
        Class<?>[] result = new Class[args.length];
        for (int i = 0; i < args.length; i++) {
            Object value = args[i];
            result[i] = value == null ? Object.class : value.getClass();
        }
        return result;
    }

    private <T extends AccessibleObject> T accessible(T accessible) {
        if (accessible == null) {
            return null;
        }
        if (accessible instanceof Member) {
            Member member = (Member) accessible;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return accessible;
            }
        }
        if (!accessible.isAccessible()) {
            accessible.setAccessible(true);
        }
        return accessible;
    }
}
