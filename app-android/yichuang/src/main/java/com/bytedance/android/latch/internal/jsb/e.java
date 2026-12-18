package com.bytedance.android.latch.internal.jsb;

import androidx.appcompat.widget.ActivityChooserView;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import com.bytedance.vmsdk.jsbridge.utils.WritableArray;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: convertExtensions.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0003H\u0000\u001a \u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0006H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0000\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u000fH\u0002\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\tH\u0000\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\fH\u0000¨\u0006\u0014"}, d2 = {"rConvertToJavaOnlyArray", "Lcom/bytedance/vmsdk/jsbridge/utils/JavaOnlyArray;", "T", "", "rConvertToJavaOnlyMap", "Lcom/bytedance/vmsdk/jsbridge/utils/JavaOnlyMap;", "", "", "toJSONArray", "Lorg/json/JSONArray;", "Lcom/bytedance/vmsdk/jsbridge/utils/ReadableArray;", "toJSONObject", "Lorg/json/JSONObject;", "Lcom/bytedance/vmsdk/jsbridge/utils/ReadableMap;", "toJsType", "", "toWritableArray", "Lcom/bytedance/vmsdk/jsbridge/utils/WritableArray;", "toWritableMap", "Lcom/bytedance/vmsdk/jsbridge/utils/WritableMap;", "lib_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class e {
    public static final JSONObject a(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        l.d(readableMap2, "$this$toJSONObject");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            ReadableType type = readableMap2.getType(nextKey);
            if (type != null) {
                switch (glide.f2119a[type.ordinal()]) {
                    case 1:
                        jSONObject.put(nextKey, readableMap2.getBoolean(nextKey));
                        break;
                    case 2:
                        jSONObject.put(nextKey, readableMap2.getLong(nextKey));
                        break;
                    case 3:
                        jSONObject.put(nextKey, readableMap2.getDouble(nextKey));
                        break;
                    case 4:
                        jSONObject.put(nextKey, readableMap2.getString(nextKey));
                        break;
                    case 5:
                        ReadableMap map = readableMap2.getMap(nextKey);
                        l.b(map, "getMap(key)");
                        jSONObject.put(nextKey, a(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap2.getArray(nextKey);
                        l.b(array, "getArray(key)");
                        jSONObject.put(nextKey, a(array));
                        break;
                    case 7:
                        jSONObject.put(nextKey, JSONObject.NULL);
                        break;
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert type in ReadableMap: " + type).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        return jSONObject;
    }

    public static final JSONArray a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, "com.byted.broadcast.lite");
        l.d(readableArray2, "$this$toJSONArray");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray2.getType(i);
            if (type != null) {
                switch (glide.f2120b[type.ordinal()]) {
                    case 1:
                        jSONArray.put(readableArray2.getBoolean(i));
                        break;
                    case 2:
                        jSONArray.put(readableArray2.getLong(i));
                        break;
                    case 3:
                        jSONArray.put(readableArray2.getDouble(i));
                        break;
                    case 4:
                        jSONArray.put(readableArray2.getString(i));
                        break;
                    case 5:
                        ReadableMap map = readableArray2.getMap(i);
                        l.b(map, "getMap(i)");
                        jSONArray.put(a(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray2.getArray(i);
                        l.b(array, "getArray(i)");
                        jSONArray.put(a(array));
                        break;
                    case 7:
                        jSONArray.put(JSONObject.NULL);
                        break;
                }
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert type in ReadableMap: " + type).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        return jSONArray;
    }

    public static final WritableMap a(JSONObject jSONObject) {
        l.d(jSONObject, "$this$toWritableMap");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        while (keys.hasNext()) {
            String next = keys.next();
            if (next == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            String str = (String) ZeusTransformUtils.preCheckCast(next, String.class, "com.byted.broadcast.lite");
            Object opt = jSONObject.opt(str);
            if (ZeusTransformUtils.instanceOf(opt, Float.class) || ZeusTransformUtils.instanceOf(opt, Double.class)) {
                javaOnlyMap.putDouble(str, jSONObject.getDouble(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONObject.getLong(str);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    javaOnlyMap.putInt(str, (int) j);
                } else {
                    javaOnlyMap.putString(str, String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                javaOnlyMap.putInt(str, jSONObject.getInt(str));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                javaOnlyMap.putString(str, jSONObject.getString(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                javaOnlyMap.putBoolean(str, jSONObject.getBoolean(str));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                l.b(jSONObject2, "getJSONObject(key)");
                javaOnlyMap.putMap(str, a(jSONObject2));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                l.b(jSONArray, "getJSONArray(key)");
                javaOnlyMap.putArray(str, a(jSONArray));
            } else {
                if (!l.a(opt, JSONObject.NULL)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert value " + opt + " of type " + opt.getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                javaOnlyMap.putNull(str);
            }
        }
        return (WritableMap) ZeusTransformUtils.preCheckCast(javaOnlyMap, WritableMap.class, "com.byted.broadcast.lite");
    }

    public static final WritableArray a(JSONArray jSONArray) {
        l.d(jSONArray, "$this$toWritableArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (ZeusTransformUtils.instanceOf(opt, Float.class) || ZeusTransformUtils.instanceOf(opt, Double.class)) {
                javaOnlyArray.pushDouble(jSONArray.getDouble(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONArray.getLong(i);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    javaOnlyArray.pushInt((int) j);
                } else {
                    javaOnlyArray.pushString(String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                javaOnlyArray.pushInt(jSONArray.getInt(i));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                javaOnlyArray.pushString(jSONArray.getString(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                javaOnlyArray.pushBoolean(jSONArray.getBoolean(i));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                l.b(jSONObject, "getJSONObject(i)");
                javaOnlyArray.pushMap(a(jSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                l.b(jSONArray2, "getJSONArray(i)");
                javaOnlyArray.pushArray(a(jSONArray2));
            } else {
                if (!l.a(opt, JSONObject.NULL)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Failed to convert value " + opt + " of type " + opt.getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                javaOnlyArray.pushNull();
            }
        }
        return (WritableArray) ZeusTransformUtils.preCheckCast(javaOnlyArray, WritableArray.class, "com.byted.broadcast.lite");
    }

    public static final <T> JavaOnlyMap a(Map<String, ? extends T> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "$this$rConvertToJavaOnlyMap");
        if (ZeusTransformUtils.instanceOf(map2, JavaOnlyMap.class)) {
            return (JavaOnlyMap) ZeusTransformUtils.preCheckCast(map2, JavaOnlyMap.class, "com.byted.broadcast.lite");
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            ((Map) ZeusTransformUtils.preCheckCast(javaOnlyMap, Map.class, "com.byted.broadcast.lite")).put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), a(entry.getValue()));
        }
        return javaOnlyMap;
    }

    public static final <T> JavaOnlyArray a(List<? extends T> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "$this$rConvertToJavaOnlyArray");
        if (ZeusTransformUtils.instanceOf(list2, JavaOnlyArray.class)) {
            return (JavaOnlyArray) ZeusTransformUtils.preCheckCast(list2, JavaOnlyArray.class, "com.byted.broadcast.lite");
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((Collection) ZeusTransformUtils.preCheckCast(javaOnlyArray, Collection.class, "com.byted.broadcast.lite")).add(a(it.next()));
        }
        return javaOnlyArray;
    }

    private static final Object a(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, Map.class)) {
            return ZeusTransformUtils.instanceOf(obj, List.class) ? a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite")) : obj;
        }
        if (obj != null) {
            return a((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite"));
        }
        throw new u("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
    }
}
