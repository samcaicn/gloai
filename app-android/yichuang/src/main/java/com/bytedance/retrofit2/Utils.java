package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.sdk.open.aweme.core.net.OpenNetMethod;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ab;
import g.d;
import g.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Utils {
    private static final int BUFFER_SIZE = 4096;
    static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

    private Utils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] streamToBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (inputStream != null) {
            byte[] bArr = new byte[BUFFER_SIZE];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class<?> getRawType(Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(type2, "type == null");
        if (ZeusTransformUtils.instanceOf(type2, Class.class)) {
            return (Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
            Type rawType = ((ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRawType();
            if (!ZeusTransformUtils.instanceOf(rawType, Class.class)) {
                throw new IllegalArgumentException();
            }
            return (Class) ZeusTransformUtils.preCheckCast(rawType, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (ZeusTransformUtils.instanceOf(type2, GenericArrayType.class)) {
            return Array.newInstance(getRawType(((GenericArrayType) ZeusTransformUtils.preCheckCast(type2, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGenericComponentType()), 0).getClass();
        }
        if (ZeusTransformUtils.instanceOf(type2, TypeVariable.class)) {
            return Object.class;
        }
        if (ZeusTransformUtils.instanceOf(type2, WildcardType.class)) {
            return getRawType(((WildcardType) ZeusTransformUtils.preCheckCast(type2, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type2 + "> is of type " + type2.getClass().getName());
    }

    static boolean equals(Type type, Type type2) {
        Type type3 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Type type4 = (Type) ZeusTransformUtils.wrapperContextForParams(type2, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (type3 == type4) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(type3, Class.class)) {
            return type3.equals(type4);
        }
        if (ZeusTransformUtils.instanceOf(type3, ParameterizedType.class)) {
            if (!ZeusTransformUtils.instanceOf(type4, ParameterizedType.class)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(type3, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ParameterizedType parameterizedType2 = (ParameterizedType) ZeusTransformUtils.preCheckCast(type4, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return equal(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (ZeusTransformUtils.instanceOf(type3, GenericArrayType.class)) {
            if (ZeusTransformUtils.instanceOf(type4, GenericArrayType.class)) {
                return equals(((GenericArrayType) ZeusTransformUtils.preCheckCast(type3, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGenericComponentType(), ((GenericArrayType) ZeusTransformUtils.preCheckCast(type4, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGenericComponentType());
            }
            return false;
        }
        if (ZeusTransformUtils.instanceOf(type3, WildcardType.class)) {
            if (!ZeusTransformUtils.instanceOf(type4, WildcardType.class)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) ZeusTransformUtils.preCheckCast(type3, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            WildcardType wildcardType2 = (WildcardType) ZeusTransformUtils.preCheckCast(type4, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!ZeusTransformUtils.instanceOf(type3, TypeVariable.class) || !ZeusTransformUtils.instanceOf(type4, TypeVariable.class)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) ZeusTransformUtils.preCheckCast(type3, TypeVariable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TypeVariable typeVariable2 = (TypeVariable) ZeusTransformUtils.preCheckCast(type4, TypeVariable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    static Type getGenericSupertype(Type type, Class<?> cls, Class<?> cls2) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cls2 == cls) {
            return type2;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                if (interfaces[i] == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(interfaces[i])) {
                    return getGenericSupertype(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return getGenericSupertype(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    private static int indexOf(Object[] objArr, Object obj) {
        for (int i = 0; i < objArr.length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    private static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static int hashCodeOrZero(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    static String typeToString(Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return ZeusTransformUtils.instanceOf(type2, Class.class) ? ((Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName() : type2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Type getSupertype(Type type, Class<?> cls, Class<?> cls2) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        return resolve(type2, cls, getGenericSupertype(type2, cls, cls2));
    }

    static Type resolve(Type type, Class<?> cls, Type type2) {
        Type type3 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Type type4 = (Type) ZeusTransformUtils.wrapperContextForParams(type2, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (ZeusTransformUtils.instanceOf(type4, TypeVariable.class)) {
            TypeVariable typeVariable = (TypeVariable) ZeusTransformUtils.preCheckCast(type4, TypeVariable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Type resolveTypeVariable = resolveTypeVariable(type3, cls, typeVariable);
            if (resolveTypeVariable == typeVariable) {
                return resolveTypeVariable;
            }
            type4 = resolveTypeVariable;
        }
        if (ZeusTransformUtils.instanceOf(type4, Class.class) && ((Class) ZeusTransformUtils.preCheckCast(type4, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isArray()) {
            Class cls2 = (Class) ZeusTransformUtils.preCheckCast(type4, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> componentType = cls2.getComponentType();
            Type resolve = resolve(type3, cls, componentType);
            return componentType == resolve ? cls2 : new GenericArrayTypeImpl(resolve);
        }
        if (ZeusTransformUtils.instanceOf(type4, GenericArrayType.class)) {
            GenericArrayType genericArrayType = (GenericArrayType) ZeusTransformUtils.preCheckCast(type4, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type resolve2 = resolve(type3, cls, genericComponentType);
            return genericComponentType == resolve2 ? genericArrayType : new GenericArrayTypeImpl(resolve2);
        }
        if (ZeusTransformUtils.instanceOf(type4, ParameterizedType.class)) {
            ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(type4, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Type ownerType = parameterizedType.getOwnerType();
            Type resolve3 = resolve(type3, cls, ownerType);
            boolean z = resolve3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i = 0; i < length; i++) {
                Type resolve4 = resolve(type3, cls, actualTypeArguments[i]);
                if (resolve4 != actualTypeArguments[i]) {
                    if (!z) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z = true;
                    }
                    actualTypeArguments[i] = resolve4;
                }
            }
            return z ? new ParameterizedTypeImpl(resolve3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean instanceOf = ZeusTransformUtils.instanceOf(type4, WildcardType.class);
        Type type5 = type4;
        if (instanceOf) {
            WildcardType wildcardType = (WildcardType) ZeusTransformUtils.preCheckCast(type4, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type resolve5 = resolve(type3, cls, lowerBounds[0]);
                type5 = wildcardType;
                if (resolve5 != lowerBounds[0]) {
                    return new WildcardTypeImpl(new Type[]{Object.class}, new Type[]{resolve5});
                }
            } else {
                type5 = wildcardType;
                if (upperBounds.length == 1) {
                    Type resolve6 = resolve(type3, cls, upperBounds[0]);
                    type5 = wildcardType;
                    if (resolve6 != upperBounds[0]) {
                        return new WildcardTypeImpl(new Type[]{resolve6}, EMPTY_TYPE_ARRAY);
                    }
                }
            }
        }
        return type5;
    }

    private static Type resolveTypeVariable(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TypeVariable typeVariable2 = (TypeVariable) ZeusTransformUtils.wrapperContextForParams(typeVariable, TypeVariable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Class<?> declaringClassOf = declaringClassOf(typeVariable2);
        if (declaringClassOf == null) {
            return typeVariable2;
        }
        Type genericSupertype = getGenericSupertype(type2, cls, declaringClassOf);
        if (!ZeusTransformUtils.instanceOf(genericSupertype, ParameterizedType.class)) {
            return typeVariable2;
        }
        return ((ParameterizedType) ZeusTransformUtils.preCheckCast(genericSupertype, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActualTypeArguments()[indexOf(declaringClassOf.getTypeParameters(), typeVariable2)];
    }

    private static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = ((TypeVariable) ZeusTransformUtils.wrapperContextForParams(typeVariable, TypeVariable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGenericDeclaration();
        if (ZeusTransformUtils.instanceOf(genericDeclaration, Class.class)) {
            return (Class) ZeusTransformUtils.preCheckCast(genericDeclaration, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    static void checkNotPrimitive(Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(type2, Class.class) && ((Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T checkNotNull(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isAnnotationPresent(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        for (Annotation annotation : annotationArr) {
            if (ZeusTransformUtils.instanceOf(cls, annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void validateServiceInterface(Class<T> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        if (cls.getInterfaces().length > 0) {
            throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
        ParameterizedType parameterizedType2 = (ParameterizedType) ZeusTransformUtils.wrapperContextForParams(parameterizedType, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
        if (i < 0 || i >= actualTypeArguments.length) {
            throw new IllegalArgumentException("Index " + i + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType2);
        }
        Type type = actualTypeArguments[i];
        return ZeusTransformUtils.instanceOf(type, WildcardType.class) ? ((WildcardType) ZeusTransformUtils.preCheckCast(type, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUpperBounds()[0] : type;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasUnresolvableType(Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(type2, Class.class)) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
            for (Type type3 : ((ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActualTypeArguments()) {
                if (hasUnresolvableType(type3)) {
                    return true;
                }
            }
            return false;
        }
        if (ZeusTransformUtils.instanceOf(type2, GenericArrayType.class)) {
            return hasUnresolvableType(((GenericArrayType) ZeusTransformUtils.preCheckCast(type2, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGenericComponentType());
        }
        if (ZeusTransformUtils.instanceOf(type2, TypeVariable.class) || ZeusTransformUtils.instanceOf(type2, WildcardType.class)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type2 + "> is of type " + (type2 == null ? "null" : type2.getClass().getName()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Type getCallResponseType(Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
            throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        }
        return getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals(OpenNetMethod.PROPPATCH) || str.equals(OpenNetMethod.REPORT);
    }

    public static boolean permitsRequestBody(String str) {
        return requiresRequestBody(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals(OpenNetMethod.PROPFIND) || str.equals(OpenNetMethod.MKCOL) || str.equals(OpenNetMethod.LOCK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ParameterizedTypeImpl implements ParameterizedType {
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            Type type3 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Type type4 = (Type) ZeusTransformUtils.wrapperContextForParams(type2, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(type4, Class.class)) {
                if ((type3 == null) != (((Class) ZeusTransformUtils.preCheckCast(type4, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            this.ownerType = type3;
            this.rawType = type4;
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.typeArguments = typeArr2;
            for (Type type5 : typeArr2) {
                Objects.requireNonNull(type5);
                Utils.checkNotPrimitive(type5);
            }
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        public boolean equals(Object obj) {
            return ZeusTransformUtils.instanceOf(obj, ParameterizedType.class) && Utils.equals(this, (ParameterizedType) ZeusTransformUtils.preCheckCast(obj, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ Utils.hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((this.typeArguments.length + 1) * 30);
            sb.append(Utils.typeToString(this.rawType));
            if (this.typeArguments.length == 0) {
                return sb.toString();
            }
            sb.append("<");
            sb.append(Utils.typeToString(this.typeArguments[0]));
            for (int i = 1; i < this.typeArguments.length; i++) {
                sb.append(", ");
                sb.append(Utils.typeToString(this.typeArguments[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class GenericArrayTypeImpl implements GenericArrayType {
        private final Type componentType;

        public GenericArrayTypeImpl(Type type) {
            this.componentType = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public boolean equals(Object obj) {
            return ZeusTransformUtils.instanceOf(obj, GenericArrayType.class) && Utils.equals(this, (GenericArrayType) ZeusTransformUtils.preCheckCast(obj, GenericArrayType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return Utils.typeToString(this.componentType) + "[]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class WildcardTypeImpl implements WildcardType {
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length == 1) {
                Objects.requireNonNull(typeArr2[0]);
                Utils.checkNotPrimitive(typeArr2[0]);
                if (typeArr[0] != Object.class) {
                    throw new IllegalArgumentException();
                }
                this.lowerBound = typeArr2[0];
                this.upperBound = Object.class;
                return;
            }
            Objects.requireNonNull(typeArr[0]);
            Utils.checkNotPrimitive(typeArr[0]);
            this.lowerBound = null;
            this.upperBound = typeArr[0];
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : Utils.EMPTY_TYPE_ARRAY;
        }

        public boolean equals(Object obj) {
            return ZeusTransformUtils.instanceOf(obj, WildcardType.class) && Utils.equals(this, (WildcardType) ZeusTransformUtils.preCheckCast(obj, WildcardType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public int hashCode() {
            Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public String toString() {
            if (this.lowerBound != null) {
                return "? super " + Utils.typeToString(this.lowerBound);
            }
            if (this.upperBound == Object.class) {
                return "?";
            }
            return "? extends " + Utils.typeToString(this.upperBound);
        }
    }

    public static TypedOutput convert(final ab abVar) {
        return new TypedOutput() { // from class: com.bytedance.retrofit2.Utils.1
            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public String fileName() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public String md5Stub() {
                return null;
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public String mimeType() {
                return abVar.contentType() != null ? abVar.contentType().toString() : "";
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public long length() {
                try {
                    return abVar.contentLength();
                } catch (Throwable th) {
                    th.printStackTrace();
                    return -1L;
                }
            }

            @Override // com.bytedance.retrofit2.mime.TypedOutput
            public void writeTo(OutputStream outputStream) throws IOException {
                d a = l.a(l.a(outputStream));
                abVar.writeTo(a);
                a.flush();
                a.close();
            }
        };
    }
}
