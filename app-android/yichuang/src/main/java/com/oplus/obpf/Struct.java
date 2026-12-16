package com.oplus.obpf;

import android.net.MacAddress;
import com.android.internal.util.HexDump;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Struct {
    private static final int BYTE_SIZE = 1;
    private static final int EUI48_SIZE = 6;
    private static final int INT_SIZE = 4;
    private static final int IPV4_SIZE = 4;
    private static final int IPV6_SIZE = 16;
    private static final int LONG_SIZE = 8;
    private static final int SHORT_SIZE = 2;
    private static ConcurrentHashMap<Class, FieldInfo[]> sFieldCache = new ConcurrentHashMap<>();

    @Target({ElementType.FIELD})
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface Field {
        int arraysize() default 0;

        int order();

        int padding() default 0;

        Type type();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum Type {
        U8,
        U16,
        U32,
        U63,
        U64,
        S8,
        S16,
        S32,
        S64,
        UBE16,
        UBE32,
        UBE63,
        UBE64,
        ByteArray,
        EUI48,
        Ipv4Address,
        Ipv6Address
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FieldInfo {
        public final Field annotation;
        public final java.lang.reflect.Field field;

        FieldInfo(Field annotation, java.lang.reflect.Field field) {
            this.annotation = annotation;
            this.field = field;
        }
    }

    private static void checkAnnotationType(Field annotation, Class fieldType) {
        boolean rightType = false;
        switch (annotation.type()) {
            case U8:
            case S16:
                rightType = fieldType == Short.TYPE;
                break;
            case U16:
            case S32:
            case UBE16:
                rightType = fieldType == Integer.TYPE;
                break;
            case U32:
            case U63:
            case S64:
            case UBE32:
            case UBE63:
                rightType = fieldType == Long.TYPE;
                break;
            case U64:
            case UBE64:
                rightType = fieldType == BigInteger.class;
                break;
            case S8:
                rightType = fieldType == Byte.TYPE;
                break;
            case ByteArray:
                if (fieldType == byte[].class) {
                    if (annotation.arraysize() <= 0) {
                        throw new IllegalArgumentException("Invalid ByteArray size: " + annotation.arraysize());
                    }
                    return;
                }
                break;
            case EUI48:
                rightType = fieldType == MacAddress.class;
                break;
            case Ipv4Address:
                rightType = fieldType == Inet4Address.class;
                break;
            case Ipv6Address:
                rightType = fieldType == Inet6Address.class;
                break;
            default:
                throw new IllegalArgumentException("Unknown type" + annotation.type());
        }
        if (rightType) {
        } else {
            throw new IllegalArgumentException("Invalid primitive data type: " + fieldType + " for annotation type: " + annotation.type());
        }
    }

    private static int getFieldLength(Field annotation) {
        int length;
        switch (annotation.type()) {
            case U8:
            case S8:
                length = 1;
                break;
            case U16:
            case S16:
            case UBE16:
                length = 2;
                break;
            case U32:
            case S32:
            case UBE32:
                length = 4;
                break;
            case U63:
            case U64:
            case S64:
            case UBE63:
            case UBE64:
                length = 8;
                break;
            case ByteArray:
                length = annotation.arraysize();
                break;
            case EUI48:
                length = 6;
                break;
            case Ipv4Address:
                length = 4;
                break;
            case Ipv6Address:
                length = 16;
                break;
            default:
                throw new IllegalArgumentException("Unknown type" + annotation.type());
        }
        return annotation.padding() + length;
    }

    private static boolean isStructSubclass(Class clazz) {
        return (clazz == null || !Struct.class.isAssignableFrom(clazz) || Struct.class == clazz) ? false : true;
    }

    private static int getAnnotationFieldCount(Class clazz) {
        int count = 0;
        for (java.lang.reflect.Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Field.class)) {
                count++;
            }
        }
        return count;
    }

    private static boolean allFieldsFinal(FieldInfo[] fields, boolean immutable) {
        for (FieldInfo fi : fields) {
            if (Modifier.isFinal(fi.field.getModifiers()) != immutable) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasBothMutableAndImmutableFields(FieldInfo[] fields) {
        return (allFieldsFinal(fields, true) || allFieldsFinal(fields, false)) ? false : true;
    }

    private static boolean matchConstructor(Constructor cons, FieldInfo[] fields) {
        Class[] paramTypes = cons.getParameterTypes();
        if (paramTypes.length != fields.length) {
            return false;
        }
        for (int i = 0; i < paramTypes.length; i++) {
            if (!paramTypes[i].equals(fields[i].field.getType())) {
                return false;
            }
        }
        return true;
    }

    private static BigInteger readBigInteger(ByteBuffer buf, Type type) {
        byte[] input = new byte[8];
        boolean reverseBytes = type == Type.U64 && buf.order() == ByteOrder.LITTLE_ENDIAN;
        for (int i = 0; i < 8; i++) {
            input[reverseBytes ? (input.length - 1) - i : i] = buf.get();
        }
        return new BigInteger(1, input);
    }

    private static byte[] getLast8Bytes(byte[] input) {
        byte[] tmp = new byte[8];
        System.arraycopy(input, Math.max(0, input.length - 8), tmp, Math.max(0, 8 - input.length), Math.min(8, input.length));
        return tmp;
    }

    private static byte[] bigIntegerToU64Bytes(BigInteger bigInteger, ByteOrder order, Type type) {
        byte[] bigIntegerBytes = bigInteger.toByteArray();
        byte[] output = getLast8Bytes(bigIntegerBytes);
        if (type == Type.U64 && order == ByteOrder.LITTLE_ENDIAN) {
            for (int i = 0; i < 4; i++) {
                byte tmp = output[i];
                output[i] = output[7 - i];
                output[7 - i] = tmp;
            }
        }
        return output;
    }

    private static Object getFieldValue(ByteBuffer buf, FieldInfo fieldInfo) throws BufferUnderflowException {
        checkAnnotationType(fieldInfo.annotation, fieldInfo.field.getType());
        Object value = getValueByType(buf, fieldInfo);
        if (fieldInfo.annotation.padding() > 0) {
            buf.position(buf.position() + fieldInfo.annotation.padding());
        }
        return value;
    }

    private static Object getValueByType(ByteBuffer buf, FieldInfo fieldInfo) throws BufferUnderflowException {
        switch (fieldInfo.annotation.type()) {
            case U8:
                Object value = Short.valueOf((short) (buf.get() & 255));
                return value;
            case U16:
                Object value2 = Integer.valueOf(buf.getShort() & 65535);
                return value2;
            case U32:
                Object value3 = Long.valueOf(buf.getInt() & 4294967295L);
                return value3;
            case U63:
            case S64:
                Object value4 = Long.valueOf(buf.getLong());
                return value4;
            case U64:
                Object value5 = readBigInteger(buf, Type.U64);
                return value5;
            case S8:
                Object value6 = Byte.valueOf(buf.get());
                return value6;
            case S16:
                Object value7 = Short.valueOf(buf.getShort());
                return value7;
            case S32:
                Object value8 = Integer.valueOf(buf.getInt());
                return value8;
            case UBE16:
                Object value9 = readUBE16(buf);
                return value9;
            case UBE32:
                Object value10 = readUBE32(buf);
                return value10;
            case UBE63:
                Object value11 = readUBE63(buf);
                return value11;
            case UBE64:
                Object value12 = readBigInteger(buf, Type.UBE64);
                return value12;
            case ByteArray:
                Object value13 = readByteArray(buf, fieldInfo.annotation.arraysize());
                return value13;
            case EUI48:
                Object value14 = readEUI48(buf);
                return value14;
            case Ipv4Address:
            case Ipv6Address:
                boolean isIpv6 = fieldInfo.annotation.type() == Type.Ipv6Address;
                Object value15 = readIpvAddress(buf, isIpv6);
                return value15;
            default:
                throw new IllegalArgumentException("Unknown type:" + fieldInfo.annotation.type());
        }
    }

    private static Object readUBE16(ByteBuffer buf) {
        if (buf.order() == ByteOrder.LITTLE_ENDIAN) {
            Object value = Integer.valueOf(Short.reverseBytes(buf.getShort()) & 65535);
            return value;
        }
        Object value2 = Integer.valueOf(buf.getShort() & 65535);
        return value2;
    }

    private static Object readUBE32(ByteBuffer buf) {
        if (buf.order() == ByteOrder.LITTLE_ENDIAN) {
            Object value = Long.valueOf(Integer.reverseBytes(buf.getInt()) & 4294967295L);
            return value;
        }
        Object value2 = Long.valueOf(buf.getInt() & 4294967295L);
        return value2;
    }

    private static Object readUBE63(ByteBuffer buf) {
        if (buf.order() == ByteOrder.LITTLE_ENDIAN) {
            Object value = Long.valueOf(Long.reverseBytes(buf.getLong()));
            return value;
        }
        Object value2 = Long.valueOf(buf.getLong());
        return value2;
    }

    private static Object readByteArray(ByteBuffer buf, int arraySize) {
        byte[] array = new byte[arraySize];
        buf.get(array);
        return array;
    }

    private static Object readEUI48(ByteBuffer buf) {
        byte[] macAddress = new byte[6];
        buf.get(macAddress);
        return MacAddress.fromBytes(macAddress);
    }

    private static Object readIpvAddress(ByteBuffer buf, boolean isIpv6) {
        byte[] address = new byte[isIpv6 ? 16 : 4];
        buf.get(address);
        try {
            Object value = InetAddress.getByAddress(address);
            return value;
        } catch (UnknownHostException e) {
            throw new IllegalArgumentException("illegal length of IP address", e);
        }
    }

    private Object getFieldValue(java.lang.reflect.Field field) {
        try {
            return field.get(this);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Cannot access field: " + field, e);
        }
    }

    private static void putFieldValue(ByteBuffer output, FieldInfo fieldInfo, Object value) throws BufferUnderflowException {
        switch (fieldInfo.annotation.type()) {
            case U8:
                output.put((byte) (((Short) value).shortValue() & 255));
                break;
            case U16:
                output.putShort((short) (((Integer) value).intValue() & 65535));
                break;
            case U32:
                output.putInt((int) (((Long) value).longValue() & 4294967295L));
                break;
            case U63:
            case S64:
                output.putLong(((Long) value).longValue());
                break;
            case U64:
                output.put(bigIntegerToU64Bytes((BigInteger) value, output.order(), Type.U64));
                break;
            case S8:
                output.put(((Byte) value).byteValue());
                break;
            case S16:
                output.putShort(((Short) value).shortValue());
                break;
            case S32:
                output.putInt(((Integer) value).intValue());
                break;
            case UBE16:
                putUBE16Value(output, value);
                break;
            case UBE32:
                putUBE32Value(output, value);
                break;
            case UBE63:
                putUBE63Value(output, value);
                break;
            case UBE64:
                output.put(bigIntegerToU64Bytes((BigInteger) value, output.order(), Type.UBE64));
                break;
            case ByteArray:
                putByteArrayValue(output, fieldInfo, value);
                break;
            case EUI48:
                putEUI48Value(output, value);
                break;
            case Ipv4Address:
            case Ipv6Address:
                putIpvAddressValue(output, value);
                break;
            default:
                throw new IllegalArgumentException("Unknown type:" + fieldInfo.annotation.type());
        }
        for (int i = 0; i < fieldInfo.annotation.padding(); i++) {
            output.put((byte) 0);
        }
    }

    private static void putUBE16Value(ByteBuffer output, Object value) {
        if (output.order() == ByteOrder.LITTLE_ENDIAN) {
            output.putShort(Short.reverseBytes((short) (((Integer) value).intValue() & 65535)));
        } else {
            output.putShort((short) (((Integer) value).intValue() & 65535));
        }
    }

    private static void putUBE32Value(ByteBuffer output, Object value) {
        if (output.order() == ByteOrder.LITTLE_ENDIAN) {
            output.putInt(Integer.reverseBytes((int) (((Long) value).longValue() & 4294967295L)));
        } else {
            output.putInt((int) (((Long) value).longValue() & 4294967295L));
        }
    }

    private static void putUBE63Value(ByteBuffer output, Object value) {
        if (output.order() == ByteOrder.LITTLE_ENDIAN) {
            output.putLong(Long.reverseBytes(((Long) value).longValue()));
        } else {
            output.putLong(((Long) value).longValue());
        }
    }

    private static void putByteArrayValue(ByteBuffer output, FieldInfo fieldInfo, Object value) {
        checkByteArraySize((byte[]) value, fieldInfo);
        output.put((byte[]) value);
    }

    private static void putEUI48Value(ByteBuffer output, Object value) {
        byte[] macAddress = ((MacAddress) value).toByteArray();
        output.put(macAddress);
    }

    private static void putIpvAddressValue(ByteBuffer output, Object value) {
        byte[] address = ((InetAddress) value).getAddress();
        output.put(address);
    }

    private static FieldInfo[] getClassFieldInfo(Class clazz) {
        if (!isStructSubclass(clazz)) {
            throw new IllegalArgumentException(clazz.getName() + " is not a subclass of " + Struct.class.getName() + ", its superclass is " + clazz.getSuperclass().getName());
        }
        FieldInfo[] cachedAnnotationFields = sFieldCache.get(clazz);
        if (cachedAnnotationFields != null) {
            return cachedAnnotationFields;
        }
        FieldInfo[] annotationFields = new FieldInfo[getAnnotationFieldCount(clazz)];
        for (java.lang.reflect.Field field : clazz.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                Field annotation = (Field) field.getAnnotation(Field.class);
                if (annotation == null) {
                    throw new IllegalArgumentException("Field " + field.getName() + " is missing the " + Field.class.getSimpleName() + " annotation");
                }
                if (annotation.order() < 0 || annotation.order() >= annotationFields.length) {
                    throw new IllegalArgumentException("Annotation order: " + annotation.order() + " is negative or non-consecutive");
                }
                if (annotationFields[annotation.order()] != null) {
                    throw new IllegalArgumentException("Duplicated annotation order: " + annotation.order());
                }
                annotationFields[annotation.order()] = new FieldInfo(annotation, field);
            }
        }
        sFieldCache.putIfAbsent(clazz, annotationFields);
        return annotationFields;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        r4 = new java.lang.Object[r0.length];
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003d, code lost:
    
        if (r5 >= r4.length) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
    
        r4[r5] = getFieldValue(r11, r0[r5]);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004e, code lost:
    
        return (T) r1.newInstance(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T parse(java.lang.Class<T> r10, java.nio.ByteBuffer r11) {
        /*
            com.oplus.obpf.Struct$FieldInfo[] r0 = getClassFieldInfo(r10)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            boolean r1 = hasBothMutableAndImmutableFields(r0)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            if (r1 != 0) goto L67
            r1 = 0
            r2 = 0
            java.lang.reflect.Constructor[] r3 = r10.getDeclaredConstructors()     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            int r4 = r3.length     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            r5 = 0
            r6 = r5
        L13:
            if (r6 >= r4) goto L29
            r7 = r3[r6]     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            boolean r8 = matchConstructor(r7, r0)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            if (r8 == 0) goto L1e
            r1 = r7
        L1e:
            java.lang.Class[] r8 = r7.getParameterTypes()     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            int r8 = r8.length     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            if (r8 != 0) goto L26
            r2 = r7
        L26:
            int r6 = r6 + 1
            goto L13
        L29:
            if (r1 != 0) goto L36
            if (r2 == 0) goto L2e
            goto L36
        L2e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.String r5 = "Fail to find available constructor"
            r4.<init>(r5)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            throw r4     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
        L36:
            if (r1 == 0) goto L4f
            int r4 = r0.length     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            r5 = 0
        L3c:
            int r6 = r4.length     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            if (r5 >= r6) goto L4a
            r6 = r0[r5]     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.Object r6 = getFieldValue(r11, r6)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            r4[r5] = r6     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            int r5 = r5 + 1
            goto L3c
        L4a:
            java.lang.Object r5 = r1.newInstance(r4)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            return r5
        L4f:
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.Object r4 = r2.newInstance(r4)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            int r6 = r0.length     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
        L56:
            if (r5 >= r6) goto L66
            r7 = r0[r5]     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.reflect.Field r8 = r7.field     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.Object r9 = getFieldValue(r11, r7)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            r8.set(r4, r9)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            int r5 = r5 + 1
            goto L56
        L66:
            return r4
        L67:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            java.lang.String r2 = "Class has both final and non-final fields"
            r1.<init>(r2)     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
            throw r1     // Catch: java.nio.BufferUnderflowException -> L6f java.lang.Throwable -> L78
        L6f:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Fail to read raw data from ByteBuffer"
            r1.<init>(r2, r0)
            throw r1
        L78:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Fail to create a instance from constructor"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.obpf.Struct.parse(java.lang.Class, java.nio.ByteBuffer):java.lang.Object");
    }

    private static int getSizeInternal(FieldInfo[] fieldInfos) {
        int size = 0;
        for (FieldInfo fi : fieldInfos) {
            size += getFieldLength(fi.annotation);
        }
        return size;
    }

    private static void checkByteArraySize(byte[] array, FieldInfo fieldInfo) {
        Objects.requireNonNull(array, "null byte array for field " + fieldInfo.field.getName());
        int annotationArraySize = fieldInfo.annotation.arraysize();
        if (array.length == annotationArraySize) {
        } else {
            throw new IllegalStateException("byte array actual length: " + array.length + " doesn't match the declared array size: " + annotationArraySize);
        }
    }

    private void writeToByteBufferInternal(ByteBuffer output, FieldInfo[] fieldInfos) {
        for (FieldInfo fi : fieldInfos) {
            Object value = getFieldValue(fi.field);
            try {
                putFieldValue(output, fi, value);
            } catch (BufferUnderflowException e) {
                throw new IllegalArgumentException("Fail to fill raw data to ByteBuffer", e);
            }
        }
    }

    public static <T extends Struct> int getSize(Class<T> clazz) {
        FieldInfo[] fieldInfos = getClassFieldInfo(clazz);
        return getSizeInternal(fieldInfos);
    }

    public final void writeToByteBuffer(ByteBuffer output) {
        FieldInfo[] fieldInfos = getClassFieldInfo(getClass());
        writeToByteBufferInternal(output, fieldInfos);
    }

    public final byte[] writeToBytes(ByteOrder order) {
        FieldInfo[] fieldInfos = getClassFieldInfo(getClass());
        byte[] output = new byte[getSizeInternal(fieldInfos)];
        ByteBuffer buffer = ByteBuffer.wrap(output);
        buffer.order(order);
        writeToByteBufferInternal(buffer, fieldInfos);
        return output;
    }

    public final byte[] writeToBytes() {
        return writeToBytes(ByteOrder.nativeOrder());
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FieldInfo[] fieldInfos = getClassFieldInfo(getClass());
        for (int i = 0; i < fieldInfos.length; i++) {
            try {
                Object value = fieldInfos[i].field.get(this);
                Object otherValue = fieldInfos[i].field.get(obj);
                if (!Objects.deepEquals(value, otherValue)) {
                    return false;
                }
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Cannot access field: " + fieldInfos[i].field, e);
            }
        }
        return true;
    }

    public int hashCode() {
        FieldInfo[] fieldInfos = getClassFieldInfo(getClass());
        Object[] values = new Object[fieldInfos.length];
        for (int i = 0; i < fieldInfos.length; i++) {
            Object value = getFieldValue(fieldInfos[i].field);
            if (fieldInfos[i].field.getType() == byte[].class) {
                values[i] = Integer.valueOf(Arrays.hashCode((byte[]) value));
            } else {
                values[i] = value;
            }
        }
        int i2 = Objects.hash(values);
        return i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        FieldInfo[] fieldInfos = getClassFieldInfo(getClass());
        for (int i = 0; i < fieldInfos.length; i++) {
            sb.append(fieldInfos[i].field.getName()).append(": ");
            Object value = getFieldValue(fieldInfos[i].field);
            if (value == null) {
                sb.append("null");
            } else if (fieldInfos[i].annotation.type() == Type.ByteArray) {
                sb.append("0x").append(HexDump.toHexString((byte[]) value));
            } else if (fieldInfos[i].annotation.type() == Type.Ipv4Address || fieldInfos[i].annotation.type() == Type.Ipv6Address) {
                sb.append(((InetAddress) value).getHostAddress());
            } else {
                sb.append(value.toString());
            }
            if (i != fieldInfos.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class U8 extends Struct {

        @Field(order = 0, type = Type.U8)
        public final short val;

        public U8(short val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class U16 extends Struct {

        @Field(order = 0, type = Type.U16)
        public final int val;

        public U16(int val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class U32 extends Struct {

        @Field(order = 0, type = Type.U32)
        public final long val;

        public U32(long val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class U64 extends Struct {

        @Field(order = 0, type = Type.U64)
        public final BigInteger val;

        public U64(BigInteger val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class S8 extends Struct {

        @Field(order = 0, type = Type.S8)
        public final byte val;

        public S8(byte val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class S16 extends Struct {

        @Field(order = 0, type = Type.S16)
        public final short val;

        public S16(short val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class S32 extends Struct {

        @Field(order = 0, type = Type.S32)
        public final int val;

        public S32(int val) {
            this.val = val;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class S64 extends Struct {

        @Field(order = 0, type = Type.S64)
        public final long val;

        public S64(long val) {
            this.val = val;
        }
    }
}
