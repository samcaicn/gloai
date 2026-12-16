package java.lang.runtime;

import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.TypeDescriptor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ObjectMethods {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final MethodHandle CLASS_IS_INSTANCE;
    private static final MethodHandle HASH_COMBINER;
    private static final MethodHandle OBJECTS_EQUALS;
    private static final MethodHandle OBJECTS_HASHCODE;
    private static final MethodHandle OBJECTS_TOSTRING;
    private static final MethodHandle OBJECT_EQ;
    private static final MethodHandle OBJECT_EQUALS;
    private static final MethodHandle OBJECT_HASHCODE;
    private static final MethodHandle OBJECT_TO_STRING;
    private static final MethodHandle STRING_FORMAT;
    private static final MethodType DESCRIPTOR_MT = MethodType.methodType(MethodType.class);
    private static final MethodType NAMES_MT = MethodType.methodType(List.class);
    private static final MethodHandle FALSE = MethodHandles.constant(Boolean.TYPE, false);
    private static final MethodHandle TRUE = MethodHandles.constant(Boolean.TYPE, true);
    private static final MethodHandle ZERO = MethodHandles.constant(Integer.TYPE, 0);
    private static final HashMap<Class<?>, MethodHandle> primitiveEquals = new HashMap<>();
    private static final HashMap<Class<?>, MethodHandle> primitiveHashers = new HashMap<>();
    private static final HashMap<Class<?>, MethodHandle> primitiveToString = new HashMap<>();

    static {
        try {
            MethodHandles.Lookup publicLookup = MethodHandles.publicLookup();
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            ClassLoader loader = ObjectMethods.class.getClassLoader();
            CLASS_IS_INSTANCE = publicLookup.findVirtual(Class.class, "isInstance", MethodType.methodType(Boolean.TYPE, (Class<?>) Object.class));
            OBJECT_EQUALS = publicLookup.findVirtual(Object.class, "equals", MethodType.methodType(Boolean.TYPE, (Class<?>) Object.class));
            OBJECT_HASHCODE = publicLookup.findVirtual(Object.class, "hashCode", MethodType.fromMethodDescriptorString("()I", loader));
            OBJECT_TO_STRING = publicLookup.findVirtual(Object.class, "toString", MethodType.methodType(String.class));
            STRING_FORMAT = publicLookup.findStatic(String.class, "format", MethodType.methodType(String.class, String.class, Object[].class));
            OBJECTS_EQUALS = publicLookup.findStatic(Objects.class, "equals", MethodType.methodType(Boolean.TYPE, Object.class, Object.class));
            OBJECTS_HASHCODE = publicLookup.findStatic(Objects.class, "hashCode", MethodType.methodType(Integer.TYPE, (Class<?>) Object.class));
            OBJECTS_TOSTRING = publicLookup.findStatic(Objects.class, "toString", MethodType.methodType((Class<?>) String.class, (Class<?>) Object.class));
            OBJECT_EQ = lookup.findStatic(ObjectMethods.class, "eq", MethodType.methodType(Boolean.TYPE, Object.class, Object.class));
            HASH_COMBINER = lookup.findStatic(ObjectMethods.class, "hashCombiner", MethodType.fromMethodDescriptorString("(II)I", loader));
            primitiveEquals.put(Byte.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(BB)Z", loader)));
            primitiveEquals.put(Short.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(SS)Z", loader)));
            primitiveEquals.put(Character.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(CC)Z", loader)));
            primitiveEquals.put(Integer.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(II)Z", loader)));
            primitiveEquals.put(Long.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(JJ)Z", loader)));
            primitiveEquals.put(Float.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(FF)Z", loader)));
            primitiveEquals.put(Double.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(DD)Z", loader)));
            primitiveEquals.put(Boolean.TYPE, lookup.findStatic(ObjectMethods.class, "eq", MethodType.fromMethodDescriptorString("(ZZ)Z", loader)));
            primitiveHashers.put(Byte.TYPE, lookup.findStatic(Byte.class, "hashCode", MethodType.fromMethodDescriptorString("(B)I", loader)));
            primitiveHashers.put(Short.TYPE, lookup.findStatic(Short.class, "hashCode", MethodType.fromMethodDescriptorString("(S)I", loader)));
            primitiveHashers.put(Character.TYPE, lookup.findStatic(Character.class, "hashCode", MethodType.fromMethodDescriptorString("(C)I", loader)));
            primitiveHashers.put(Integer.TYPE, lookup.findStatic(Integer.class, "hashCode", MethodType.fromMethodDescriptorString("(I)I", loader)));
            primitiveHashers.put(Long.TYPE, lookup.findStatic(Long.class, "hashCode", MethodType.fromMethodDescriptorString("(J)I", loader)));
            primitiveHashers.put(Float.TYPE, lookup.findStatic(Float.class, "hashCode", MethodType.fromMethodDescriptorString("(F)I", loader)));
            primitiveHashers.put(Double.TYPE, lookup.findStatic(Double.class, "hashCode", MethodType.fromMethodDescriptorString("(D)I", loader)));
            primitiveHashers.put(Boolean.TYPE, lookup.findStatic(Boolean.class, "hashCode", MethodType.fromMethodDescriptorString("(Z)I", loader)));
            primitiveToString.put(Byte.TYPE, lookup.findStatic(Byte.class, "toString", MethodType.methodType((Class<?>) String.class, Byte.TYPE)));
            primitiveToString.put(Short.TYPE, lookup.findStatic(Short.class, "toString", MethodType.methodType((Class<?>) String.class, Short.TYPE)));
            primitiveToString.put(Character.TYPE, lookup.findStatic(Character.class, "toString", MethodType.methodType((Class<?>) String.class, Character.TYPE)));
            primitiveToString.put(Integer.TYPE, lookup.findStatic(Integer.class, "toString", MethodType.methodType((Class<?>) String.class, Integer.TYPE)));
            primitiveToString.put(Long.TYPE, lookup.findStatic(Long.class, "toString", MethodType.methodType((Class<?>) String.class, Long.TYPE)));
            primitiveToString.put(Float.TYPE, lookup.findStatic(Float.class, "toString", MethodType.methodType((Class<?>) String.class, Float.TYPE)));
            primitiveToString.put(Double.TYPE, lookup.findStatic(Double.class, "toString", MethodType.methodType((Class<?>) String.class, Double.TYPE)));
            primitiveToString.put(Boolean.TYPE, lookup.findStatic(Boolean.class, "toString", MethodType.methodType((Class<?>) String.class, Boolean.TYPE)));
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    private ObjectMethods() {
    }

    private static int hashCombiner(int x, int y) {
        return (x * 31) + y;
    }

    private static boolean eq(Object a, Object b) {
        return a == b;
    }

    private static boolean eq(byte a, byte b) {
        return a == b;
    }

    private static boolean eq(short a, short b) {
        return a == b;
    }

    private static boolean eq(char a, char b) {
        return a == b;
    }

    private static boolean eq(int a, int b) {
        return a == b;
    }

    private static boolean eq(long a, long b) {
        return a == b;
    }

    private static boolean eq(float a, float b) {
        return Float.compare(a, b) == 0;
    }

    private static boolean eq(double a, double b) {
        return Double.compare(a, b) == 0;
    }

    private static boolean eq(boolean a, boolean b) {
        return a == b;
    }

    private static MethodHandle equalator(Class<?> clazz) {
        return clazz.isPrimitive() ? primitiveEquals.get(clazz) : OBJECTS_EQUALS.asType(MethodType.methodType(Boolean.TYPE, clazz, clazz));
    }

    private static MethodHandle hasher(Class<?> clazz) {
        if (clazz.isPrimitive()) {
            return primitiveHashers.get(clazz);
        }
        return OBJECTS_HASHCODE.asType(MethodType.methodType(Integer.TYPE, clazz));
    }

    private static MethodHandle stringifier(Class<?> clazz) {
        if (clazz.isPrimitive()) {
            return primitiveToString.get(clazz);
        }
        return OBJECTS_TOSTRING.asType(MethodType.methodType((Class<?>) String.class, clazz));
    }

    private static MethodHandle makeEquals(Class<?> receiverClass, List<MethodHandle> getters) {
        MethodType rr = MethodType.methodType(Boolean.TYPE, receiverClass, receiverClass);
        MethodType ro = MethodType.methodType(Boolean.TYPE, receiverClass, Object.class);
        MethodHandle instanceFalse = MethodHandles.dropArguments(FALSE, 0, (Class<?>[]) new Class[]{receiverClass, Object.class});
        MethodHandle instanceTrue = MethodHandles.dropArguments(TRUE, 0, (Class<?>[]) new Class[]{receiverClass, Object.class});
        MethodHandle isSameObject = OBJECT_EQ.asType(ro);
        MethodHandle isInstance = MethodHandles.dropArguments(CLASS_IS_INSTANCE.bindTo(receiverClass), 0, (Class<?>[]) new Class[]{receiverClass});
        MethodHandle accumulator = MethodHandles.dropArguments(TRUE, 0, (Class<?>[]) new Class[]{receiverClass, receiverClass});
        for (MethodHandle getter : getters) {
            MethodHandle equalator = equalator(getter.type().returnType());
            MethodHandle thisFieldEqual = MethodHandles.filterArguments(equalator, 0, getter, getter);
            accumulator = MethodHandles.guardWithTest(thisFieldEqual, accumulator, instanceFalse.asType(rr));
        }
        return MethodHandles.guardWithTest(isSameObject, instanceTrue, MethodHandles.guardWithTest(isInstance, accumulator.asType(ro), instanceFalse));
    }

    private static MethodHandle makeHashCode(Class<?> receiverClass, List<MethodHandle> getters) {
        MethodHandle accumulator = MethodHandles.dropArguments(ZERO, 0, (Class<?>[]) new Class[]{receiverClass});
        for (MethodHandle getter : getters) {
            MethodHandle hasher = hasher(getter.type().returnType());
            MethodHandle hashThisField = MethodHandles.filterArguments(hasher, 0, getter);
            MethodHandle combineHashes = MethodHandles.filterArguments(HASH_COMBINER, 0, accumulator, hashThisField);
            accumulator = MethodHandles.permuteArguments(combineHashes, accumulator.type(), 0, 0);
        }
        return accumulator;
    }

    private static MethodHandle makeToString(Class<?> receiverClass, List<MethodHandle> getters, List<String> names) {
        int[] invArgs = new int[getters.size()];
        Arrays.fill(invArgs, 0);
        MethodHandle[] filters = new MethodHandle[getters.size()];
        StringBuilder sb = new StringBuilder();
        sb.append(receiverClass.getSimpleName()).append("[");
        for (int i = 0; i < getters.size(); i++) {
            MethodHandle getter = getters.get(i);
            MethodHandle stringify = stringifier(getter.type().returnType());
            MethodHandle stringifyThisField = MethodHandles.filterArguments(stringify, 0, getter);
            filters[i] = stringifyThisField;
            sb.append(names.get(i)).append("=%s");
            if (i != getters.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
        String formatString = sb.toString();
        MethodHandle formatter = MethodHandles.insertArguments(STRING_FORMAT, 0, formatString).asCollector(String[].class, getters.size());
        if (getters.size() == 0) {
            return MethodHandles.dropArguments(formatter, 0, (Class<?>[]) new Class[]{receiverClass});
        }
        MethodHandle filtered = MethodHandles.filterArguments(formatter, 0, filters);
        return MethodHandles.permuteArguments(filtered, MethodType.methodType((Class<?>) String.class, receiverClass), invArgs);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Object bootstrap(MethodHandles.Lookup lookup, String methodName, TypeDescriptor type, Class<?> recordClass, String names, MethodHandle... getters) throws Throwable {
        MethodType methodType;
        char c;
        MethodHandle makeEquals;
        if (type instanceof MethodType) {
            methodType = (MethodType) type;
        } else {
            methodType = null;
            if (!MethodHandle.class.equals(type)) {
                throw new IllegalArgumentException(type.toString());
            }
        }
        List<MethodHandle> getterList = List.of((Object[]) getters);
        switch (methodName.hashCode()) {
            case -1776922004:
                if (methodName.equals("toString")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1295482945:
                if (methodName.equals("equals")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 147696667:
                if (methodName.equals("hashCode")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                if (methodType != null && !methodType.equals((Object) MethodType.methodType(Boolean.TYPE, recordClass, Object.class))) {
                    throw new IllegalArgumentException("Bad method type: " + ((Object) methodType));
                }
                makeEquals = makeEquals(recordClass, getterList);
                break;
            case 1:
                if (methodType != null && !methodType.equals((Object) MethodType.methodType(Integer.TYPE, recordClass))) {
                    throw new IllegalArgumentException("Bad method type: " + ((Object) methodType));
                }
                makeEquals = makeHashCode(recordClass, getterList);
                break;
            case 2:
                if (methodType != null && !methodType.equals((Object) MethodType.methodType((Class<?>) String.class, recordClass))) {
                    throw new IllegalArgumentException("Bad method type: " + ((Object) methodType));
                }
                List<String> nameList = String.EMPTY.equals(names) ? List.of() : List.of((Object[]) names.split(";"));
                if (nameList.size() != getterList.size()) {
                    throw new IllegalArgumentException("Name list and accessor list do not match");
                }
                makeEquals = makeToString(recordClass, getterList, nameList);
                break;
                break;
            default:
                throw new IllegalArgumentException(methodName);
        }
        MethodHandle handle = makeEquals;
        return methodType != null ? new ConstantCallSite(handle) : handle;
    }
}
