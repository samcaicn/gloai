package jdk.internal.misc;

import dalvik.annotation.optimization.FastNative;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import sun.reflect.Reflection;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class Unsafe {
    public static final int INVALID_FIELD_OFFSET = -1;
    private static final Unsafe THE_ONE = new Unsafe();
    private static final Unsafe theUnsafe = THE_ONE;
    public static final int ARRAY_BOOLEAN_BASE_OFFSET = theUnsafe.arrayBaseOffset(boolean[].class);
    public static final int ARRAY_BYTE_BASE_OFFSET = theUnsafe.arrayBaseOffset(byte[].class);
    public static final int ARRAY_SHORT_BASE_OFFSET = theUnsafe.arrayBaseOffset(short[].class);
    public static final int ARRAY_CHAR_BASE_OFFSET = theUnsafe.arrayBaseOffset(char[].class);
    public static final int ARRAY_INT_BASE_OFFSET = theUnsafe.arrayBaseOffset(int[].class);
    public static final int ARRAY_LONG_BASE_OFFSET = theUnsafe.arrayBaseOffset(long[].class);
    public static final int ARRAY_FLOAT_BASE_OFFSET = theUnsafe.arrayBaseOffset(float[].class);
    public static final int ARRAY_DOUBLE_BASE_OFFSET = theUnsafe.arrayBaseOffset(double[].class);
    public static final int ARRAY_OBJECT_BASE_OFFSET = theUnsafe.arrayBaseOffset(Object[].class);
    public static final int ARRAY_BOOLEAN_INDEX_SCALE = theUnsafe.arrayIndexScale(boolean[].class);
    public static final int ARRAY_BYTE_INDEX_SCALE = theUnsafe.arrayIndexScale(byte[].class);
    public static final int ARRAY_SHORT_INDEX_SCALE = theUnsafe.arrayIndexScale(short[].class);
    public static final int ARRAY_CHAR_INDEX_SCALE = theUnsafe.arrayIndexScale(char[].class);
    public static final int ARRAY_INT_INDEX_SCALE = theUnsafe.arrayIndexScale(int[].class);
    public static final int ARRAY_LONG_INDEX_SCALE = theUnsafe.arrayIndexScale(long[].class);
    public static final int ARRAY_FLOAT_INDEX_SCALE = theUnsafe.arrayIndexScale(float[].class);
    public static final int ARRAY_DOUBLE_INDEX_SCALE = theUnsafe.arrayIndexScale(double[].class);
    public static final int ARRAY_OBJECT_INDEX_SCALE = theUnsafe.arrayIndexScale(Object[].class);
    public static final int ADDRESS_SIZE = theUnsafe.addressSize();

    @FastNative
    private native void copyMemory0(Object obj, long j, Object obj2, long j2, long j3);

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
    public final native boolean compareAndSetInt(Object obj, long j, int i, int i2);

    @FastNative
    public final native boolean compareAndSetLong(Object obj, long j, long j2, long j3);

    @FastNative
    public final native boolean compareAndSetReference(Object obj, long j, Object obj2, Object obj3);

    @FastNative
    public native boolean compareAndSwapInt(Object obj, long j, int i, int i2);

    @FastNative
    public native boolean compareAndSwapLong(Object obj, long j, long j2, long j3);

    @FastNative
    public native boolean compareAndSwapObject(Object obj, long j, Object obj2, Object obj3);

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
    public native Object getReference(Object obj, long j);

    @FastNative
    public native Object getReferenceVolatile(Object obj, long j);

    @FastNative
    public native short getShort(long j);

    @FastNative
    public native short getShort(Object obj, long j);

    @FastNative
    public native void loadFence();

    @FastNative
    public native int pageSize();

    public native void park(boolean z, long j);

    public native void park(boolean z, long j, int i);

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
    public native void putOrderedInt(Object obj, long j, int i);

    @FastNative
    public native void putOrderedLong(Object obj, long j, long j2);

    @FastNative
    public native void putOrderedObject(Object obj, long j, Object obj2);

    @FastNative
    public native void putReference(Object obj, long j, Object obj2);

    @FastNative
    public native void putReferenceVolatile(Object obj, long j, Object obj2);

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

    private RuntimeException invalidInput() {
        return new IllegalArgumentException();
    }

    private boolean is32BitClean(long value) {
        return (value >>> 32) == 0;
    }

    private void checkSize(long size) {
        if (ADDRESS_SIZE == 4) {
            if (!is32BitClean(size)) {
                throw invalidInput();
            }
        } else if (size < 0) {
            throw invalidInput();
        }
    }

    private void checkNativeAddress(long address) {
        if (ADDRESS_SIZE == 4 && (((address >> 32) + 1) & (-2)) != 0) {
            throw invalidInput();
        }
    }

    private void checkOffset(Object o, long offset) {
        if (ADDRESS_SIZE == 4) {
            if (!is32BitClean(offset)) {
                throw invalidInput();
            }
        } else if (offset < 0) {
            throw invalidInput();
        }
    }

    private void checkPointer(Object o, long offset) {
        if (o == null) {
            checkNativeAddress(offset);
        } else {
            checkOffset(o, offset);
        }
    }

    private void checkPrimitiveArray(Class<?> c) {
        Class<?> componentType = c.getComponentType();
        if (componentType == null || !componentType.isPrimitive()) {
            throw invalidInput();
        }
    }

    private void checkPrimitivePointer(Object o, long offset) {
        checkPointer(o, offset);
        if (o != null) {
            checkPrimitiveArray(o.getClass());
        }
    }

    public void copyMemory(Object srcBase, long srcOffset, Object destBase, long destOffset, long bytes) {
        copyMemoryChecks(srcBase, srcOffset, destBase, destOffset, bytes);
        if (bytes == 0) {
            return;
        }
        copyMemory0(srcBase, srcOffset, destBase, destOffset, bytes);
    }

    public void copyMemory(long srcAddr, long dstAddr, long bytes) {
        copyMemory(null, srcAddr, null, dstAddr, bytes);
    }

    private void copyMemoryChecks(Object srcBase, long srcOffset, Object destBase, long destOffset, long bytes) {
        checkSize(bytes);
        checkPrimitivePointer(srcBase, srcOffset);
        checkPrimitivePointer(destBase, destOffset);
    }

    public long objectFieldOffset(Field f) {
        if (Modifier.isStatic(f.getModifiers())) {
            throw new IllegalArgumentException("valid for instance fields only");
        }
        return f.getOffset();
    }

    public long objectFieldOffset(Class<?> c, String name) {
        if (c == null || name == null) {
            throw new NullPointerException();
        }
        Field field = null;
        Field[] fields = c.getDeclaredFields();
        int length = fields.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Field f = fields[i];
            if (!f.getName().equals(name)) {
                i++;
            } else {
                field = f;
                break;
            }
        }
        if (field == null) {
            throw new InternalError();
        }
        return objectFieldOffset(field);
    }

    public void ensureClassInitialized(Class<?> c) {
        if (c == null) {
            throw new NullPointerException();
        }
        try {
            Class.forName(c.getName(), true, c.getClassLoader());
        } catch (ClassNotFoundException e) {
        }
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

    public final boolean weakCompareAndSetReference(Object o, long offset, Object expected, Object x) {
        return compareAndSetReference(o, offset, expected, x);
    }

    public final boolean weakCompareAndSetInt(Object o, long offset, int expected, int x) {
        return compareAndSetInt(o, offset, expected, x);
    }

    public final Object getReferenceAcquire(Object o, long offset) {
        return getReferenceVolatile(o, offset);
    }

    public final int getIntAcquire(Object o, long offset) {
        return getIntVolatile(o, offset);
    }

    public final long getLongAcquire(Object o, long offset) {
        return getLongVolatile(o, offset);
    }

    public final void putReferenceRelease(Object o, long offset, Object x) {
        putReferenceVolatile(o, offset, x);
    }

    public final void putIntRelease(Object o, long offset, int x) {
        putIntVolatile(o, offset, x);
    }

    public final void putLongRelease(Object o, long offset, long x) {
        putLongVolatile(o, offset, x);
    }

    public final Object getReferenceOpaque(Object o, long offset) {
        return getReferenceVolatile(o, offset);
    }

    public final int getIntOpaque(Object o, long offset) {
        return getIntVolatile(o, offset);
    }

    public final long getLongOpaque(Object o, long offset) {
        return getLongVolatile(o, offset);
    }

    public final void putReferenceOpaque(Object o, long offset, Object x) {
        putReferenceVolatile(o, offset, x);
    }

    public final void putIntOpaque(Object o, long offset, int x) {
        putIntVolatile(o, offset, x);
    }

    public final void putLongOpaque(Object o, long offset, long x) {
        putLongVolatile(o, offset, x);
    }

    public final int getAndAddInt(Object o, long offset, int delta) {
        int v;
        do {
            v = getIntVolatile(o, offset);
        } while (!weakCompareAndSetInt(o, offset, v, v + delta));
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
        } while (!weakCompareAndSetInt(o, offset, v, newValue));
        return v;
    }

    public final long getAndSetLong(Object o, long offset, long newValue) {
        long v;
        do {
            v = getLongVolatile(o, offset);
        } while (!compareAndSwapLong(o, offset, v, newValue));
        return v;
    }

    public final Object getAndSetReference(Object o, long offset, Object newValue) {
        Object v;
        do {
            v = getReferenceVolatile(o, offset);
        } while (!weakCompareAndSetReference(o, offset, v, newValue));
        return v;
    }

    public final int getAndBitwiseOrInt(Object o, long offset, int mask) {
        int current;
        do {
            current = getIntVolatile(o, offset);
        } while (!weakCompareAndSetInt(o, offset, current, current | mask));
        return current;
    }

    public final int getAndBitwiseAndInt(Object o, long offset, int mask) {
        int current;
        do {
            current = getIntVolatile(o, offset);
        } while (!weakCompareAndSetInt(o, offset, current, current & mask));
        return current;
    }

    public final int getAndBitwiseXorInt(Object o, long offset, int mask) {
        int current;
        do {
            current = getIntVolatile(o, offset);
        } while (!weakCompareAndSetInt(o, offset, current, current ^ mask));
        return current;
    }

    public final void loadLoadFence() {
        loadFence();
    }

    public final void storeStoreFence() {
        storeFence();
    }

    public final long getLongUnaligned(Object o, long offset) {
        if ((offset & 7) == 0) {
            return getLong(o, offset);
        }
        if ((offset & 3) == 0) {
            return makeLong(getInt(o, offset), getInt(o, offset + 4));
        }
        if ((offset & 1) == 0) {
            return makeLong(getShort(o, offset), getShort(o, offset + 2), getShort(o, offset + 4), getShort(o, offset + 6));
        }
        return makeLong(getByte(o, offset), getByte(o, offset + 1), getByte(o, offset + 2), getByte(o, offset + 3), getByte(o, offset + 4), getByte(o, offset + 5), getByte(o, offset + 6), getByte(o, offset + 7));
    }

    public final int getIntUnaligned(Object o, long offset) {
        if ((offset & 3) == 0) {
            return getInt(o, offset);
        }
        if ((offset & 1) == 0) {
            return makeInt(getShort(o, offset), getShort(o, 2 + offset));
        }
        return makeInt(getByte(o, offset), getByte(o, 1 + offset), getByte(o, 2 + offset), getByte(o, 3 + offset));
    }

    private static int pickPos(int top, int pos) {
        return UnsafeConstants.BIG_ENDIAN ? top - pos : pos;
    }

    private static long makeLong(byte i0, byte i1, byte i2, byte i3, byte i4, byte i5, byte i6, byte i7) {
        return (toUnsignedLong(i0) << pickPos(56, 0)) | (toUnsignedLong(i1) << pickPos(56, 8)) | (toUnsignedLong(i2) << pickPos(56, 16)) | (toUnsignedLong(i3) << pickPos(56, 24)) | (toUnsignedLong(i4) << pickPos(56, 32)) | (toUnsignedLong(i5) << pickPos(56, 40)) | (toUnsignedLong(i6) << pickPos(56, 48)) | (toUnsignedLong(i7) << pickPos(56, 56));
    }

    private static long makeLong(short i0, short i1, short i2, short i3) {
        return (toUnsignedLong(i0) << pickPos(48, 0)) | (toUnsignedLong(i1) << pickPos(48, 16)) | (toUnsignedLong(i2) << pickPos(48, 32)) | (toUnsignedLong(i3) << pickPos(48, 48));
    }

    private static long makeLong(int i0, int i1) {
        return (toUnsignedLong(i0) << pickPos(32, 0)) | (toUnsignedLong(i1) << pickPos(32, 32));
    }

    private static int makeInt(short i0, short i1) {
        return (toUnsignedInt(i0) << pickPos(16, 0)) | (toUnsignedInt(i1) << pickPos(16, 16));
    }

    private static int makeInt(byte i0, byte i1, byte i2, byte i3) {
        return (toUnsignedInt(i0) << pickPos(24, 0)) | (toUnsignedInt(i1) << pickPos(24, 8)) | (toUnsignedInt(i2) << pickPos(24, 16)) | (toUnsignedInt(i3) << pickPos(24, 24));
    }

    private static short makeShort(byte i0, byte i1) {
        return (short) ((toUnsignedInt(i0) << pickPos(8, 0)) | (toUnsignedInt(i1) << pickPos(8, 8)));
    }

    private static int toUnsignedInt(byte n) {
        return n & Character.DIRECTIONALITY_UNDEFINED;
    }

    private static int toUnsignedInt(short n) {
        return 65535 & n;
    }

    private static long toUnsignedLong(byte n) {
        return n & 255;
    }

    private static long toUnsignedLong(short n) {
        return n & 65535;
    }

    private static long toUnsignedLong(int n) {
        return n & 4294967295L;
    }

    @Deprecated(forRemoval = true, since = "12")
    public final Object getObject(Object o, long offset) {
        return getReference(o, offset);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final Object getObjectVolatile(Object o, long offset) {
        return getReferenceVolatile(o, offset);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final Object getObjectAcquire(Object o, long offset) {
        return getReferenceAcquire(o, offset);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final void putObject(Object o, long offset, Object x) {
        putReference(o, offset, x);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final void putObjectVolatile(Object o, long offset, Object x) {
        putReferenceVolatile(o, offset, x);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final void putObjectRelease(Object o, long offset, Object x) {
        putReferenceRelease(o, offset, x);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final Object getAndSetObject(Object o, long offset, Object newValue) {
        return getAndSetReference(o, offset, newValue);
    }

    @Deprecated(forRemoval = true, since = "12")
    public final boolean compareAndSetObject(Object o, long offset, Object expected, Object x) {
        return compareAndSetReference(o, offset, expected, x);
    }
}
