package com.ss.avframework.livestreamv2.tinyjson;

import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.avframework.livestreamv2.tinyjson.ReflectType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Deserializer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0002J7\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u0001H\b¢\u0006\u0002\u0010\u000eJ0\u0010\u000f\u001a\u0004\u0018\u00010\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\fH\u0002J\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u001e\u0010\u0019\u001a\f\u0012\u0004\u0012\u00020\u001b\u0012\u0002\b\u00030\u001a*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¨\u0006\u001d"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/Deserializer;", "", "()V", "deserializeSubItem", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "Ljava/lang/reflect/Type;", "subItem", "fromJson", "T", "json", "Lorg/json/JSONObject;", "clazz", "Ljava/lang/Class;", "incremental", "(Lorg/json/JSONObject;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "getDataFromJson", "node", "Lcom/ss/avframework/livestreamv2/tinyjson/TreeNode;", "Lcom/ss/avframework/livestreamv2/tinyjson/ReflectProperty;", "jsonObject", "required", "asList", "", "Lorg/json/JSONArray;", "memberType", "asMap", "", "", "valueType", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class Deserializer {
    public static final Deserializer a = new Deserializer();

    private Deserializer() {
    }

    public static /* synthetic */ Object a(Deserializer deserializer, JSONObject jSONObject, Class cls, Object obj, int i, Object obj2) {
        if ((i & 4) != 0) {
            obj = null;
        }
        return deserializer.a(jSONObject, (Class<Class>) cls, (Class) obj);
    }

    public final <T> T a(JSONObject json, Class<T> clazz, T t) {
        Field a2;
        Field a3;
        Field a4;
        Object obj;
        Field a5;
        Field a6;
        l.e(json, "json");
        l.e(clazz, "clazz");
        TreeNode<ReflectProperty> a7 = ClassParser.a.a(clazz);
        Map b = t == null ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite") : ak.b(t.a(a7, t));
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(a7);
        while (!((Collection) ZeusTransformUtils.preCheckCast(arrayDeque, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            int size = arrayDeque.size();
            for (int i = 0; i < size; i++) {
                TreeNode<ReflectProperty> curNode = (TreeNode) ZeusTransformUtils.preCheckCast(arrayDeque.removeFirst(), TreeNode.class, "com.byted.broadcast.lite");
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(curNode.c(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    arrayDeque.addLast((TreeNode) ZeusTransformUtils.preCheckCast(it.next(), TreeNode.class, "com.byted.broadcast.lite"));
                }
                Object obj2 = curNode.b() == null ? null : b.get(curNode.b());
                ReflectType b2 = ((ReflectProperty) ZeusTransformUtils.preCheckCast(curNode.a(), ReflectProperty.class, "com.byted.broadcast.lite")).getB();
                if (ZeusTransformUtils.instanceOf(b2, ReflectType.a.class)) {
                    Deserializer deserializer = a;
                    l.c(curNode, "curNode");
                    Object a8 = deserializer.a(curNode, json, ((ReflectType.a) ZeusTransformUtils.preCheckCast(b2, ReflectType.a.class, "com.byted.broadcast.lite")).getType());
                    if (a8 != null && obj2 != null && (a6 = b2.getA()) != null) {
                        a6.set(obj2, a8);
                    }
                } else if (ZeusTransformUtils.instanceOf(b2, ReflectType.d.class)) {
                    if (curNode.b() == null) {
                        obj = b.get(curNode);
                    } else {
                        obj = (obj2 == null || (a4 = b2.getA()) == null) ? null : a4.get(obj2);
                    }
                    if (obj != null) {
                        r12 = obj;
                    } else if (t == null) {
                        r12 = ((ReflectType.d) ZeusTransformUtils.preCheckCast(b2, ReflectType.d.class, "com.byted.broadcast.lite")).b().newInstance();
                    }
                    if (r12 != null) {
                        l.c(curNode, "curNode");
                        b.put(curNode, r12);
                    }
                    if (obj2 != null && (a5 = b2.getA()) != null) {
                        b.a(a5, obj2, r12);
                    }
                } else if (ZeusTransformUtils.instanceOf(b2, ReflectType.b.class)) {
                    Deserializer deserializer2 = a;
                    l.c(curNode, "curNode");
                    Object a9 = deserializer2.a(curNode, json, List.class);
                    if (!ZeusTransformUtils.instanceOf(a9, JSONArray.class)) {
                        a9 = null;
                    }
                    JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(a9, JSONArray.class, "com.byted.broadcast.lite");
                    r12 = jSONArray != null ? deserializer2.a(jSONArray, ((ReflectType.b) ZeusTransformUtils.preCheckCast(b2, ReflectType.b.class, "com.byted.broadcast.lite")).getA()) : null;
                    if (r12 != null && obj2 != null && (a3 = b2.getA()) != null) {
                        b.a(a3, obj2, r12);
                    }
                } else if (ZeusTransformUtils.instanceOf(b2, ReflectType.c.class)) {
                    Deserializer deserializer3 = a;
                    l.c(curNode, "curNode");
                    Object a10 = deserializer3.a(curNode, json, Map.class);
                    if (!ZeusTransformUtils.instanceOf(a10, JSONObject.class)) {
                        a10 = null;
                    }
                    JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(a10, JSONObject.class, "com.byted.broadcast.lite");
                    r12 = jSONObject != null ? deserializer3.a(jSONObject, ((ReflectType.c) ZeusTransformUtils.preCheckCast(b2, ReflectType.c.class, "com.byted.broadcast.lite")).getA()) : null;
                    if (r12 != null && obj2 != null && (a2 = b2.getA()) != null) {
                        b.a(a2, obj2, r12);
                    }
                }
            }
        }
        T t2 = (T) b.get(a7);
        Objects.requireNonNull(t2, "null cannot be cast to non-null type T");
        return t2;
    }

    private final List<?> a(JSONArray jSONArray, Type type) {
        Object a2;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj != null && (a2 = a(type2, obj)) != null) {
                arrayList.add(a2);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    private final Map<String, ?> a(JSONObject jSONObject, Type type) {
        Object a2;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        l.c(keys, "this.keys()");
        while (keys.hasNext()) {
            String key = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object opt = jSONObject.opt(key);
            if (opt != null && (a2 = a(type2, opt)) != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                l.c(key, "key");
                map.put(key, a2);
            }
        }
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }

    private final Object a(Type type, Object obj) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(type2, Class.class)) {
            return ZeusTransformUtils.instanceOf(obj, Number.class) ? b.a(obj, (Class) ZeusTransformUtils.preCheckCast(type2, Class.class, "com.byted.broadcast.lite")) : ZeusTransformUtils.instanceOf(obj, JSONObject.class) ? a(this, (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), (Class) ZeusTransformUtils.preCheckCast(type2, Class.class, "com.byted.broadcast.lite"), null, 4, null) : obj;
        }
        if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
            Type[] actualTypeArguments = ((ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments();
            l.c(actualTypeArguments, "type.actualTypeArguments");
            Type subType = (Type) ZeusTransformUtils.preCheckCast(j.e(actualTypeArguments), Type.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
                l.c(subType, "subType");
                return a(jSONObject, subType);
            }
            if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, "com.byted.broadcast.lite");
                l.c(subType, "subType");
                return a(jSONArray, subType);
            }
        }
        return null;
    }

    private final Object a(TreeNode<ReflectProperty> treeNode, JSONObject jSONObject, Class<? extends Object> cls) {
        String str;
        String name;
        TreeNode<ReflectProperty> b = treeNode.b();
        if (b == null) {
            return jSONObject;
        }
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        while (true) {
            if ((b != null ? b.b() : null) == null) {
                break;
            }
            Serialized a2 = ((ReflectProperty) ZeusTransformUtils.preCheckCast(b.a(), ReflectProperty.class, "com.byted.broadcast.lite")).getA();
            if (a2 != null && (name = a2.name()) != null) {
                list.add(name);
            }
            b = b.b();
        }
        Iterator it = s.e(list).iterator();
        while (it.hasNext()) {
            jSONObject = jSONObject.optJSONObject((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
            if (jSONObject == null) {
                return null;
            }
        }
        Serialized a3 = ((ReflectProperty) ZeusTransformUtils.preCheckCast(treeNode.a(), ReflectProperty.class, "com.byted.broadcast.lite")).getA();
        if (a3 == null || (str = a3.name()) == null) {
            str = "";
        }
        Object opt = jSONObject.opt(str);
        return (ZeusTransformUtils.instanceOf(opt, Number.class) || ZeusTransformUtils.instanceOf(opt, String.class) || ZeusTransformUtils.instanceOf(opt, Boolean.class) || ZeusTransformUtils.instanceOf(opt, JSONObject.class)) ? b.a(opt, cls) : opt;
    }
}
