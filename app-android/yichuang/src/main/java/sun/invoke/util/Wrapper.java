package sun.invoke.util;

import java.lang.reflect.Array;
import java.sql.Types;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public enum Wrapper {
    BOOLEAN(Boolean.class, "Boolean", Boolean.TYPE, "boolean", 'Z', new boolean[0], Format.unsigned(1)),
    BYTE(Byte.class, "Byte", Byte.TYPE, "byte", 'B', new byte[0], Format.signed(8)),
    SHORT(Short.class, "Short", Short.TYPE, "short", 'S', new short[0], Format.signed(16)),
    CHAR(Character.class, "Character", Character.TYPE, "char", 'C', new char[0], Format.unsigned(16)),
    INT(Integer.class, "Integer", Integer.TYPE, "int", 'I', new int[0], Format.signed(32)),
    LONG(Long.class, "Long", Long.TYPE, "long", 'J', new long[0], Format.signed(64)),
    FLOAT(Float.class, "Float", Float.TYPE, "float", 'F', new float[0], Format.floating(32)),
    DOUBLE(Double.class, "Double", Double.TYPE, "double", 'D', new double[0], Format.floating(64)),
    OBJECT(Object.class, "Object", Object.class, "Object", 'L', new Object[0], Format.other(1)),
    VOID(Void.class, "Void", Void.TYPE, "void", 'V', null, Format.other(0));

    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int COUNT = 10;
    private final char basicTypeChar;
    private final String basicTypeString;
    private final Object emptyArray;
    private final int format;
    private final String primitiveSimpleName;
    private final Class<?> primitiveType;
    private final String wrapperSimpleName;
    private final Class<?> wrapperType;
    private static final Object DOUBLE_ZERO = Double.valueOf(0.0d);
    private static final Object FLOAT_ZERO = Float.valueOf(0.0f);
    private static final Wrapper[] FROM_PRIM = new Wrapper[16];
    private static final Wrapper[] FROM_WRAP = new Wrapper[16];
    private static final Wrapper[] FROM_CHAR = new Wrapper[16];

    static {
        for (Wrapper w : values()) {
            int pi = hashPrim(w.primitiveType);
            int wi = hashWrap(w.wrapperType);
            int ci = hashChar(w.basicTypeChar);
            FROM_PRIM[pi] = w;
            FROM_WRAP[wi] = w;
            FROM_CHAR[ci] = w;
        }
    }

    Wrapper(Class cls, String wtypeName, Class cls2, String ptypeName, char tchar, Object emptyArray, int format) {
        this.wrapperType = cls;
        this.primitiveType = cls2;
        this.basicTypeChar = tchar;
        this.basicTypeString = String.valueOf(this.basicTypeChar);
        this.emptyArray = emptyArray;
        this.format = format;
        this.wrapperSimpleName = wtypeName;
        this.primitiveSimpleName = ptypeName;
    }

    public String detailString() {
        return this.wrapperSimpleName + ((Object) Arrays.asList(this.wrapperType, this.primitiveType, Character.valueOf(this.basicTypeChar), zero(), "0x" + Integer.toHexString(this.format)));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static abstract class Format {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final int BOOLEAN = 5;
        static final int CHAR = 65;
        static final int FLOAT = 4225;
        static final int FLOATING = 4096;
        static final int INT = -3967;
        static final int KIND_SHIFT = 12;
        static final int NUM_MASK = -4;
        static final int SHORT = -4031;
        static final int SIGNED = -4096;
        static final int SIZE_MASK = 1023;
        static final int SIZE_SHIFT = 2;
        static final int SLOT_MASK = 3;
        static final int SLOT_SHIFT = 0;
        static final int UNSIGNED = 0;
        static final int VOID = 0;

        private Format() {
        }

        static int format(int kind, int size, int slots) {
            return (size << 2) | kind | (slots << 0);
        }

        static int signed(int size) {
            return format(SIGNED, size, size > 32 ? 2 : 1);
        }

        static int unsigned(int size) {
            return format(0, size, size > 32 ? 2 : 1);
        }

        static int floating(int size) {
            return format(4096, size, size > 32 ? 2 : 1);
        }

        static int other(int slots) {
            return slots << 0;
        }
    }

    public int bitWidth() {
        return (this.format >> 2) & 1023;
    }

    public int stackSlots() {
        return (this.format >> 0) & 3;
    }

    public boolean isSingleWord() {
        if ((this.format & 1) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isDoubleWord() {
        if ((this.format & 2) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isNumeric() {
        if ((this.format & (-4)) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isIntegral() {
        if (!isNumeric() || this.format >= 4225) {
            return $assertionsDisabled;
        }
        return true;
    }

    public boolean isSubwordOrInt() {
        if (isIntegral() && isSingleWord()) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isSigned() {
        if (this.format < 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isUnsigned() {
        if (this.format < 5 || this.format >= 4225) {
            return $assertionsDisabled;
        }
        return true;
    }

    public boolean isFloating() {
        if (this.format >= 4225) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isOther() {
        if ((this.format & (-4)) == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean isConvertibleFrom(Wrapper source) {
        if (this == source) {
            return true;
        }
        if (compareTo(source) < 0) {
            return $assertionsDisabled;
        }
        boolean floatOrSigned = ((this.format & source.format) & (-4096)) != 0;
        if (floatOrSigned || isOther() || source.format == 65) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static boolean checkConvertibleFrom() {
        for (Wrapper w : values()) {
            if (w != VOID) {
            }
            if (w == CHAR || !w.isConvertibleFrom(INT)) {
            }
            if (w == BOOLEAN || w == VOID || w != OBJECT) {
            }
            if (w.isSigned()) {
                for (Wrapper x : values()) {
                    if (w != x && !x.isFloating() && x.isSigned()) {
                        w.compareTo(x);
                    }
                }
            }
            if (w.isFloating()) {
                for (Wrapper x2 : values()) {
                    if (w != x2 && !x2.isSigned() && x2.isFloating()) {
                        w.compareTo(x2);
                    }
                }
            }
        }
        return true;
    }

    public Object zero() {
        switch (this) {
            case BOOLEAN:
                return Boolean.FALSE;
            case BYTE:
                return (byte) 0;
            case SHORT:
                return (short) 0;
            case CHAR:
                return (char) 0;
            case INT:
                return 0;
            case LONG:
                return 0L;
            case FLOAT:
                return FLOAT_ZERO;
            case DOUBLE:
                return DOUBLE_ZERO;
            default:
                return null;
        }
    }

    public <T> T zero(Class<T> cls) {
        return (T) convert(zero(), cls);
    }

    public static Wrapper forPrimitiveType(Class<?> type) {
        Wrapper w = findPrimitiveType(type);
        if (w != null) {
            return w;
        }
        if (type.isPrimitive()) {
            throw new InternalError();
        }
        throw newIllegalArgumentException("not primitive: " + ((Object) type));
    }

    public static Wrapper forPrimitiveType(char basicTypeChar) {
        switch (basicTypeChar) {
            case 'B':
                return BYTE;
            case 'C':
                return CHAR;
            case 'D':
                return DOUBLE;
            case Types.DATALINK /* 70 */:
                return FLOAT;
            case 'I':
                return INT;
            case 'J':
                return LONG;
            case 'S':
                return SHORT;
            case 'V':
                return VOID;
            case 'Z':
                return BOOLEAN;
            default:
                throw newIllegalArgumentException("not primitive: " + basicTypeChar);
        }
    }

    static Wrapper findPrimitiveType(Class<?> type) {
        Wrapper w = FROM_PRIM[hashPrim(type)];
        if (w != null && w.primitiveType == type) {
            return w;
        }
        return null;
    }

    public static Wrapper forWrapperType(Class<?> type) {
        Wrapper w = findWrapperType(type);
        if (w != null) {
            return w;
        }
        for (Wrapper x : values()) {
            if (x.wrapperType == type) {
                throw new InternalError();
            }
        }
        throw newIllegalArgumentException("not wrapper: " + ((Object) type));
    }

    static Wrapper findWrapperType(Class<?> type) {
        Wrapper w = FROM_WRAP[hashWrap(type)];
        if (w != null && w.wrapperType == type) {
            return w;
        }
        return null;
    }

    public static Wrapper forBasicType(char type) {
        Wrapper w = FROM_CHAR[hashChar(type)];
        if (w != null && w.basicTypeChar == type) {
            return w;
        }
        for (Wrapper wrapper : values()) {
            if (w.basicTypeChar == type) {
                throw new InternalError();
            }
        }
        throw newIllegalArgumentException("not basic type char: " + type);
    }

    public static Wrapper forBasicType(Class<?> type) {
        if (type.isPrimitive()) {
            return forPrimitiveType(type);
        }
        return OBJECT;
    }

    private static int hashPrim(Class<?> x) {
        String xn = x.getName();
        if (xn.length() < 3) {
            return 0;
        }
        return (xn.charAt(0) + xn.charAt(2)) % 16;
    }

    private static int hashWrap(Class<?> x) {
        String xn = x.getName();
        if (xn.length() < 13) {
            return 0;
        }
        return ((xn.charAt(11) * 3) + xn.charAt(12)) % 16;
    }

    private static int hashChar(char x) {
        return ((x >> 1) + x) % 16;
    }

    public Class<?> primitiveType() {
        return this.primitiveType;
    }

    public Class<?> wrapperType() {
        return this.wrapperType;
    }

    public <T> Class<T> wrapperType(Class<T> exampleType) {
        if (exampleType == this.wrapperType) {
            return exampleType;
        }
        if (exampleType == this.primitiveType || this.wrapperType == Object.class || exampleType.isInterface()) {
            return forceType(this.wrapperType, exampleType);
        }
        throw newClassCastException(exampleType, this.primitiveType);
    }

    private static ClassCastException newClassCastException(Class<?> actual, Class<?> expected) {
        return new ClassCastException(((Object) actual) + " is not compatible with " + ((Object) expected));
    }

    public static <T> Class<T> asWrapperType(Class<T> type) {
        if (type.isPrimitive()) {
            return forPrimitiveType((Class<?>) type).wrapperType(type);
        }
        return type;
    }

    public static <T> Class<T> asPrimitiveType(Class<T> type) {
        Wrapper w = findWrapperType(type);
        if (w != null) {
            return forceType(w.primitiveType(), type);
        }
        return type;
    }

    public static boolean isWrapperType(Class<?> type) {
        if (findWrapperType(type) != null) {
            return true;
        }
        return $assertionsDisabled;
    }

    public static boolean isPrimitiveType(Class<?> type) {
        return type.isPrimitive();
    }

    public static char basicTypeChar(Class<?> type) {
        if (!type.isPrimitive()) {
            return 'L';
        }
        return forPrimitiveType(type).basicTypeChar();
    }

    public char basicTypeChar() {
        return this.basicTypeChar;
    }

    public String basicTypeString() {
        return this.basicTypeString;
    }

    public String wrapperSimpleName() {
        return this.wrapperSimpleName;
    }

    public String primitiveSimpleName() {
        return this.primitiveSimpleName;
    }

    public <T> T cast(Object obj, Class<T> cls) {
        return (T) convert(obj, cls, true);
    }

    public <T> T convert(Object obj, Class<T> cls) {
        return (T) convert(obj, cls, $assertionsDisabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T convert(Object obj, Class<T> cls, boolean z) {
        if (this == OBJECT) {
            if (!cls.isInterface()) {
                cls.cast(obj);
            }
            return obj;
        }
        Class<T> wrapperType = wrapperType(cls);
        if (wrapperType.isInstance(obj)) {
            return wrapperType.cast(obj);
        }
        if (!z) {
            Class<?> cls2 = obj.getClass();
            Wrapper findWrapperType = findWrapperType(cls2);
            if (findWrapperType == null || !isConvertibleFrom(findWrapperType)) {
                throw newClassCastException(wrapperType, cls2);
            }
        } else if (obj == 0) {
            return (T) zero();
        }
        return (T) wrap(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T> Class<T> forceType(Class<?> cls, Class<T> exampleType) {
        return cls;
    }

    public Object wrap(Object x) {
        switch (this.basicTypeChar) {
            case 'L':
                return x;
            case 'V':
                return null;
            default:
                Number xn = numberValue(x);
                switch (this.basicTypeChar) {
                    case 'B':
                        return Byte.valueOf((byte) xn.intValue());
                    case 'C':
                        return Character.valueOf((char) xn.intValue());
                    case 'D':
                        return Double.valueOf(xn.doubleValue());
                    case Types.DATALINK /* 70 */:
                        return Float.valueOf(xn.floatValue());
                    case 'I':
                        return Integer.valueOf(xn.intValue());
                    case 'J':
                        return Long.valueOf(xn.longValue());
                    case 'S':
                        return Short.valueOf((short) xn.intValue());
                    case 'Z':
                        return Boolean.valueOf(boolValue(xn.byteValue()));
                    default:
                        throw new InternalError("bad wrapper");
                }
        }
    }

    public Object wrap(int x) {
        if (this.basicTypeChar == 'L') {
            return Integer.valueOf(x);
        }
        switch (this.basicTypeChar) {
            case 'B':
                return Byte.valueOf((byte) x);
            case 'C':
                return Character.valueOf((char) x);
            case 'D':
                return Double.valueOf(x);
            case Types.DATALINK /* 70 */:
                return Float.valueOf(x);
            case 'I':
                return Integer.valueOf(x);
            case 'J':
                return Long.valueOf(x);
            case 'L':
                throw newIllegalArgumentException("cannot wrap to object type");
            case 'S':
                return Short.valueOf((short) x);
            case 'V':
                return null;
            case 'Z':
                return Boolean.valueOf(boolValue((byte) x));
            default:
                throw new InternalError("bad wrapper");
        }
    }

    private static Number numberValue(Object obj) {
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof Character) {
            return Integer.valueOf(((Character) obj).charValue());
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        return (Number) obj;
    }

    private static boolean boolValue(byte bits) {
        if (((byte) (bits & 1)) != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    private static RuntimeException newIllegalArgumentException(String message, Object x) {
        return newIllegalArgumentException(message + x);
    }

    private static RuntimeException newIllegalArgumentException(String message) {
        return new IllegalArgumentException(message);
    }

    public Object makeArray(int len) {
        return Array.newInstance(this.primitiveType, len);
    }

    public Class<?> arrayType() {
        return this.emptyArray.getClass();
    }

    public void copyArrayUnboxing(Object[] values, int vpos, Object a, int apos, int length) {
        if (a.getClass() != arrayType()) {
            arrayType().cast(a);
        }
        for (int i = 0; i < length; i++) {
            Object value = values[i + vpos];
            Array.set(a, i + apos, convert(value, this.primitiveType));
        }
    }

    public void copyArrayBoxing(Object a, int apos, Object[] values, int vpos, int length) {
        if (a.getClass() != arrayType()) {
            arrayType().cast(a);
        }
        for (int i = 0; i < length; i++) {
            Object value = Array.get(a, i + apos);
            values[i + vpos] = value;
        }
    }
}
