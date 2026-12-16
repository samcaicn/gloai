package sun.misc;

import dalvik.annotation.optimization.FastNative;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import sun.reflect.Reflection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Unsafe {
    public static final int INVALID_FIELD_OFFSET = -1;
    private static final Unsafe THE_ONE = new Unsafe();
    private static final Unsafe theUnsafe = THE_ONE;

    @FastNative
    private static native int getArrayBaseOffsetForComponentType(Class cls);

    @FastNative
    private static native int getArrayIndexScaleForComponentType(Class cls);

    @FastNative
    public native int addressSize();

    public native Object allocateInstance(Class<?> cls);

    @FastNative
    public native long allocateMemory(long j);

    @FastNative
    public native boolean compareAndSwapInt(Object obj, long j, int i, int i2);

    @FastNative
    public native boolean compareAndSwapLong(Object obj, long j, long j2, long j3);

    @FastNative
    public native boolean compareAndSwapObject(Object obj, long j, Object obj2, Object obj3);

    @FastNative
    public native void copyMemory(long j, long j2, long j3);

    @FastNative
    public native void copyMemoryFromPrimitiveArray(Object obj, long j, long j2, long j3);

    @FastNative
    public native void copyMemoryToPrimitiveArray(long j, Object obj, long j2, long j3);

    @FastNative
    public native void freeMemory(long j);

    @FastNative
    public native void fullFence();

    @FastNative
    public native boolean getBoolean(Object obj, long j);

    @FastNative
    public native byte getByte(long j);

    @FastNative
    public native byte getByte(Object obj, long j);

    @FastNative
    public native char getChar(long j);

    @FastNative
    public native char getChar(Object obj, long j);

    @FastNative
    public native double getDouble(long j);

    @FastNative
    public native double getDouble(Object obj, long j);

    @FastNative
    public native float getFloat(long j);

    @FastNative
    public native float getFloat(Object obj, long j);

    @FastNative
    public native int getInt(long j);

    @FastNative
    public native int getInt(Object obj, long j);

    @FastNative
    public native int getIntVolatile(Object obj, long j);

    @FastNative
    public native long getLong(long j);

    @FastNative
    public native long getLong(Object obj, long j);

    @FastNative
    public native long getLongVolatile(Object obj, long j);

    @FastNative
    public native Object getObject(Object obj, long j);

    @FastNative
    public native Object getObjectVolatile(Object obj, long j);

    @FastNative
    public native short getShort(long j);

    @FastNative
    public native short getShort(Object obj, long j);

    @FastNative
    public native void loadFence();

    @FastNative
    public native int pageSize();

    public native void park(boolean z, long j);

    @FastNative
    public native void putBoolean(Object obj, long j, boolean z);

    @FastNative
    public native void putByte(long j, byte b);

    @FastNative
    public native void putByte(Object obj, long j, byte b);

    @FastNative
    public native void putChar(long j, char c);

    @FastNative
    public native void putChar(Object obj, long j, char c);

    @FastNative
    public native void putDouble(long j, double d);

    @FastNative
    public native void putDouble(Object obj, long j, double d);

    @FastNative
    public native void putFloat(long j, float f);

    @FastNative
    public native void putFloat(Object obj, long j, float f);

    @FastNative
    public native void putInt(long j, int i);

    @FastNative
    public native void putInt(Object obj, long j, int i);

    @FastNative
    public native void putIntVolatile(Object obj, long j, int i);

    @FastNative
    public native void putLong(long j, long j2);

    @FastNative
    public native void putLong(Object obj, long j, long j2);

    @FastNative
    public native void putLongVolatile(Object obj, long j, long j2);

    @FastNative
    public native void putObject(Object obj, long j, Object obj2);

    @FastNative
    public native void putObjectVolatile(Object obj, long j, Object obj2);

    @FastNative
    public native void putOrderedInt(Object obj, long j, int i);

    @FastNative
    public native void putOrderedLong(Object obj, long j, long j2);

    @FastNative
    public native void putOrderedObject(Object obj, long j, Object obj2);

    @FastNative
    public native void putShort(long j, short s);

    @FastNative
    public native void putShort(Object obj, long j, short s);

    @FastNative
    public native void setMemory(long j, long j2, byte b);

    @FastNative
    public native void storeFence();

    @FastNative
    public native void unpark(Object obj);

    private Unsafe() {
    }

    public static Unsafe getUnsafe() {
        Class<?> caller = Reflection.getCallerClass();
        ClassLoader calling = caller == null ? null : caller.getClassLoader();
        if (calling != null && calling != Unsafe.class.getClassLoader()) {
            throw new SecurityException("Unsafe access denied");
        }
        return THE_ONE;
    }

    public long objectFieldOffset(Field field) {
        if (Modifier.isStatic(field.getModifiers())) {
            throw new IllegalArgumentException("valid for instance fields only");
        }
        return field.getOffset();
    }

    public int arrayBaseOffset(Class clazz) {
        Class<?> component = clazz.getComponentType();
        if (component == null) {
            throw new IllegalArgumentException("Valid for array classes only: " + ((Object) clazz));
        }
        return getArrayBaseOffsetForComponentType(component);
    }

    public int arrayIndexScale(Class clazz) {
        Class<?> component = clazz.getComponentType();
        if (component == null) {
            throw new IllegalArgumentException("Valid for array classes only: " + ((Object) clazz));
        }
        return getArrayIndexScaleForComponentType(component);
    }

    public final int getAndAddInt(Object o, long offset, int delta) {
        int v;
        do {
            v = getIntVolatile(o, offset);
        } while (!compareAndSwapInt(o, offset, v, v + delta));
        return v;
    }

    public final long getAndAddLong(Object o, long offset, long delta) {
        long v;
        do {
            v = getLongVolatile(o, offset);
        } while (!compareAndSwapLong(o, offset, v, v + delta));
        return v;
    }

    public final int getAndSetInt(Object o, long offset, int newValue) {
        int v;
        do {
            v = getIntVolatile(o, offset);
        } while (!compareAndSwapInt(o, offset, v, newValue));
        return v;
    }

    public final long getAndSetLong(Object o, long offset, long newValue) {
        long v;
        do {
            v = getLongVolatile(o, offset);
        } while (!compareAndSwapLong(o, offset, v, newValue));
        return v;
    }

    public final Object getAndSetObject(Object o, long offset, Object newValue) {
        Object v;
        do {
            v = getObjectVolatile(o, offset);
        } while (!compareAndSwapObject(o, offset, v, newValue));
        return v;
    }
}
