package java.io;

import java.lang.reflect.Field;
import java.sql.Types;
import java.util.Objects;
import jdk.internal.reflect.CallerSensitive;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ObjectStreamField implements Comparable<Object> {
    private final Field field;
    private final String name;
    private int offset;
    private final String signature;
    private final Class<?> type;
    private String typeSignature;
    private final boolean unshared;

    public ObjectStreamField(String name, Class<?> type) {
        this(name, type, false);
    }

    public ObjectStreamField(String name, Class<?> type, boolean unshared) {
        if (name == null) {
            throw new NullPointerException();
        }
        this.name = name;
        this.type = (Class) Objects.requireNonNull(type);
        this.unshared = unshared;
        this.field = null;
        this.signature = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamField(String name, String signature, boolean unshared) {
        Class<?> cls;
        if (name == null) {
            throw new NullPointerException();
        }
        this.name = name;
        this.signature = signature.intern();
        this.unshared = unshared;
        this.field = null;
        switch (signature.charAt(0)) {
            case 'B':
                cls = Byte.TYPE;
                break;
            case 'C':
                cls = Character.TYPE;
                break;
            case 'D':
                cls = Double.TYPE;
                break;
            case Types.DATALINK /* 70 */:
                cls = Float.TYPE;
                break;
            case 'I':
                cls = Integer.TYPE;
                break;
            case 'J':
                cls = Long.TYPE;
                break;
            case 'L':
            case Types.DATE /* 91 */:
                cls = Object.class;
                break;
            case 'S':
                cls = Short.TYPE;
                break;
            case 'Z':
                cls = Boolean.TYPE;
                break;
            default:
                throw new IllegalArgumentException("illegal signature");
        }
        this.type = cls;
    }

    private static String getPrimitiveSignature(Class<?> cl) {
        if (cl == Integer.TYPE) {
            return "I";
        }
        if (cl == Byte.TYPE) {
            return "B";
        }
        if (cl == Long.TYPE) {
            return "J";
        }
        if (cl == Float.TYPE) {
            return "F";
        }
        if (cl == Double.TYPE) {
            return "D";
        }
        if (cl == Short.TYPE) {
            return "S";
        }
        if (cl == Character.TYPE) {
            return "C";
        }
        if (cl == Boolean.TYPE) {
            return "Z";
        }
        if (cl == Void.TYPE) {
            return "V";
        }
        throw new InternalError();
    }

    static String getClassSignature(Class<?> cl) {
        if (cl.isPrimitive()) {
            return getPrimitiveSignature(cl);
        }
        return appendClassSignature(new StringBuilder(), cl).toString();
    }

    static StringBuilder appendClassSignature(StringBuilder sbuf, Class<?> cl) {
        while (cl.isArray()) {
            sbuf.append('[');
            cl = cl.getComponentType();
        }
        if (cl.isPrimitive()) {
            sbuf.append(getPrimitiveSignature(cl));
        } else {
            sbuf.append('L').append(cl.getName().replace('.', '/')).append(';');
        }
        return sbuf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ObjectStreamField(Field field, boolean unshared, boolean showType) {
        this.field = field;
        this.unshared = unshared;
        this.name = field.getName();
        Class<?> ftype = field.getType();
        this.type = (showType || ftype.isPrimitive()) ? ftype : Object.class;
        this.signature = getClassSignature(ftype).intern();
    }

    public String getName() {
        return this.name;
    }

    @CallerSensitive
    public Class<?> getType() {
        return this.type;
    }

    public char getTypeCode() {
        return getSignature().charAt(0);
    }

    public String getTypeString() {
        if (isPrimitive()) {
            return null;
        }
        return getSignature();
    }

    public int getOffset() {
        return this.offset;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setOffset(int offset) {
        this.offset = offset;
    }

    public boolean isPrimitive() {
        char tcode = getTypeCode();
        return (tcode == 'L' || tcode == '[') ? false : true;
    }

    public boolean isUnshared() {
        return this.unshared;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        ObjectStreamField other = (ObjectStreamField) obj;
        boolean isPrim = isPrimitive();
        if (isPrim != other.isPrimitive()) {
            return isPrim ? -1 : 1;
        }
        return this.name.compareTo(other.name);
    }

    public String toString() {
        return getSignature() + ' ' + this.name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Field getField() {
        return this.field;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getSignature() {
        if (this.signature != null) {
            return this.signature;
        }
        String sig = this.typeSignature;
        if (sig == null) {
            String sig2 = getClassSignature(this.type).intern();
            this.typeSignature = sig2;
            return sig2;
        }
        return sig;
    }
}
