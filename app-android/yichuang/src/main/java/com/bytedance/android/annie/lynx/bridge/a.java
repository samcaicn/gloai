package com.bytedance.android.annie.lynx.bridge;

import androidx.appcompat.widget.ActivityChooserView;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BridgeUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0001H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0004H\u0000¨\u0006\n"}, d2 = {"toJSONArray", "Lorg/json/JSONArray;", "Lcom/lynx/react/bridge/ReadableArray;", "toJSONObject", "Lorg/json/JSONObject;", "Lcom/lynx/react/bridge/ReadableMap;", "toWritableArray", "Lcom/lynx/react/bridge/WritableArray;", "toWritableMap", "Lcom/lynx/react/bridge/WritableMap;", "annie-lynx_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {
    public static final JSONObject a(ReadableMap readableMap) throws JSONException {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        l.d(readableMap2, "$this$toJSONObject");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            ReadableType type = readableMap2.getType(nextKey);
            if (type != null) {
                switch (b.f1681a[type.ordinal()]) {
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
        }
        return jSONObject;
    }

    public static final JSONArray a(ReadableArray readableArray) throws JSONException {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, "com.byted.broadcast.lite");
        l.d(readableArray2, "$this$toJSONArray");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray2.getType(i);
            if (type != null) {
                switch (b.f1682b[type.ordinal()]) {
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
        }
        return jSONArray;
    }

    public static final WritableMap a(JSONObject jSONObject) throws JSONException {
        l.d(jSONObject, "$this$toWritableMap");
        WritableMap b2 = com.lynx.jsbridge.a.b();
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
                b2.putDouble(str, jSONObject.getDouble(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONObject.getLong(str);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    b2.putInt(str, (int) j);
                } else {
                    b2.putString(str, String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                b2.putInt(str, jSONObject.getInt(str));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                b2.putString(str, jSONObject.getString(str));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                b2.putBoolean(str, jSONObject.getBoolean(str));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                l.b(jSONObject2, "getJSONObject(key)");
                b2.putMap(str, a(jSONObject2));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                l.b(jSONArray, "getJSONArray(key)");
                b2.putArray(str, a(jSONArray));
            } else if (l.a(opt, JSONObject.NULL)) {
                b2.putNull(str);
            }
        }
        l.b(b2, "writableMap");
        return b2;
    }

    public static final WritableArray a(JSONArray jSONArray) throws JSONException {
        l.d(jSONArray, "$this$toWritableArray");
        WritableArray a2 = com.lynx.jsbridge.a.a();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (ZeusTransformUtils.instanceOf(opt, Float.class) || ZeusTransformUtils.instanceOf(opt, Double.class)) {
                a2.pushDouble(jSONArray.getDouble(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                long j = jSONArray.getLong(i);
                if (j <= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED && j >= Integer.MIN_VALUE) {
                    a2.pushInt((int) j);
                } else {
                    a2.pushString(String.valueOf(j));
                }
            } else if (ZeusTransformUtils.instanceOf(opt, Number.class)) {
                a2.pushInt(jSONArray.getInt(i));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                a2.pushString(jSONArray.getString(i));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                a2.pushBoolean(jSONArray.getBoolean(i));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                l.b(jSONObject, "getJSONObject(i)");
                a2.pushMap(a(jSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                l.b(jSONArray2, "getJSONArray(i)");
                a2.pushArray(a(jSONArray2));
            } else if (l.a(opt, JSONObject.NULL)) {
                a2.pushNull();
            }
        }
        l.b(a2, "writableArray");
        return a2;
    }
}
