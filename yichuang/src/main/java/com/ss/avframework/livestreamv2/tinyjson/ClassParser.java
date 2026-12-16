package com.ss.avframework.livestreamv2.tinyjson;

import com.ss.avframework.livestreamv2.tinyjson.ReflectType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;

/* compiled from: ClassParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005J$\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002R(\u0010\u0003\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/ClassParser;", "", "()V", "clazzParseCache", "", "Ljava/lang/Class;", "Lcom/ss/avframework/livestreamv2/tinyjson/TreeNode;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectProperty;", "parseAsTree", "clazz", "parseRecursively", "", "parent", "fields", "", "Ljava/lang/reflect/Field;", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ClassParser {
    public static final ClassParser a = new ClassParser();
    private static final Map<Class<? extends Object>, TreeNode<ReflectProperty>> b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private ClassParser() {
    }

    public final TreeNode<ReflectProperty> a(Class<? extends Object> clazz) {
        l.e(clazz, "clazz");
        TreeNode<ReflectProperty> treeNode = (TreeNode) ZeusTransformUtils.preCheckCast(b.get(clazz), TreeNode.class, "com.byted.broadcast.lite");
        if (treeNode != null) {
            return treeNode;
        }
        Serialized serialized = (Serialized) ZeusTransformUtils.preCheckCast(clazz.getAnnotation(Serialized.class), Serialized.class, "com.byted.broadcast.lite");
        Field[] declaredFields = clazz.getDeclaredFields();
        l.c(declaredFields, "clazz.declaredFields");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(Serialized.class)) {
                collection.add(field);
            }
        }
        List<Field> list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        TreeNode<ReflectProperty> treeNode2 = new TreeNode<>(new ReflectProperty(serialized, (ReflectType) ZeusTransformUtils.preCheckCast(new ReflectType.d(clazz, null), ReflectType.class, "com.byted.broadcast.lite")), null, null, 4, null);
        a(treeNode2, list);
        b.put(clazz, treeNode2);
        return treeNode2;
    }

    private final void a(TreeNode<ReflectProperty> treeNode, List<Field> list) {
        TreeNode<ReflectProperty> treeNode2;
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Field field = (Field) ZeusTransformUtils.preCheckCast(it.next(), Field.class, "com.byted.broadcast.lite");
            field.setAccessible(true);
            Serialized serialized = (Serialized) ZeusTransformUtils.preCheckCast(field.getAnnotation(Serialized.class), Serialized.class, "com.byted.broadcast.lite");
            Class<?> type = field.getType();
            l.c(type, "field.type");
            if (b.a(type)) {
                treeNode2 = new TreeNode<>(new ReflectProperty(serialized, (ReflectType) ZeusTransformUtils.preCheckCast(new ReflectType.a(type, field), ReflectType.class, "com.byted.broadcast.lite")), treeNode, null, 4, null);
            } else if (List.class.isAssignableFrom(type)) {
                Type genericType = field.getGenericType();
                Objects.requireNonNull(genericType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                Type[] actualTypeArguments = ((ParameterizedType) ZeusTransformUtils.preCheckCast(genericType, ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments();
                l.c(actualTypeArguments, "(field.genericType as Pa…Type).actualTypeArguments");
                Type memberType = (Type) ZeusTransformUtils.preCheckCast(j.c(actualTypeArguments), Type.class, "com.byted.broadcast.lite");
                l.c(memberType, "memberType");
                treeNode2 = new TreeNode<>(new ReflectProperty(serialized, (ReflectType) ZeusTransformUtils.preCheckCast(new ReflectType.b(memberType, field), ReflectType.class, "com.byted.broadcast.lite")), treeNode, null, 4, null);
            } else if (Map.class.isAssignableFrom(type)) {
                Type genericType2 = field.getGenericType();
                Objects.requireNonNull(genericType2, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                Type[] actualTypeArguments2 = ((ParameterizedType) ZeusTransformUtils.preCheckCast(genericType2, ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments();
                l.c(actualTypeArguments2, "(field.genericType as Pa…Type).actualTypeArguments");
                Object e2 = j.e(actualTypeArguments2);
                l.c(e2, "typeArgs.last()");
                treeNode2 = new TreeNode<>(new ReflectProperty(serialized, (ReflectType) ZeusTransformUtils.preCheckCast(new ReflectType.c((Type) ZeusTransformUtils.preCheckCast(e2, Type.class, "com.byted.broadcast.lite"), field), ReflectType.class, "com.byted.broadcast.lite")), treeNode, null, 4, null);
            } else {
                if (type.isEnum()) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Enum is to be implemented, use Int instead."), Throwable.class, "com.byted.broadcast.lite"));
                }
                Field[] declaredFields = type.getDeclaredFields();
                l.c(declaredFields, "type.declaredFields");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (Field field2 : declaredFields) {
                    if (field2.isAnnotationPresent(Serialized.class)) {
                        collection.add(field2);
                    }
                }
                List<Field> list2 = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
                treeNode2 = new TreeNode<>(new ReflectProperty(serialized, (ReflectType) ZeusTransformUtils.preCheckCast(new ReflectType.d(type, field), ReflectType.class, "com.byted.broadcast.lite")), treeNode, null, 4, null);
                a(treeNode2, list2);
            }
            ((Collection) ZeusTransformUtils.preCheckCast(treeNode.c(), Collection.class, "com.byted.broadcast.lite")).add(treeNode2);
        }
    }
}
