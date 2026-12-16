package com.bytedance.android.annie.param;

import androidx.appcompat.widget.ActivityChooserView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\u001a \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a\u0016\u0010\u0013\u001a\u00020\u0011*\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u001a\u0019\u0010\u0014\u001a\u0002H\u0015\"\b\b\u0000\u0010\u0015*\u00020\u0002*\u0002H\u0015¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0014\u001a\u00020\u0017*\u00020\u0018H\u0002\u001a\f\u0010\u0014\u001a\u00020\u0017*\u00020\u0019H\u0002\u001a \u0010\u001a\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002\u001a\u001e\u0010\u001a\u001a\u00020\u0017*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u001a;\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002H\u00150\u001e\"\u0004\b\u0000\u0010\u0015*\u00020\u00192\u001a\b\u0004\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00150!H\u0086\b\u001a\u000e\u0010\"\u001a\u0004\u0018\u00010#*\u00020\u0002H\u0002\u001a\u0018\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e*\u00020\u0019\u001a\u0018\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e*\u00020\u0011\u001a\u000e\u0010&\u001a\u0004\u0018\u00010#*\u00020#H\u0002\u001a\u000e\u0010'\u001a\u0004\u0018\u00010#*\u00020\u0002H\u0002\u001a\u0019\u0010(\u001a\u00020\u001f\"\b\b\u0000\u0010\u0015*\u00020\u0002*\u0002H\u0015¢\u0006\u0002\u0010)\u001a\u0016\u0010(\u001a\u00020\u001f*\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u001a\u0016\u0010(\u001a\u00020\u001f*\u00020\u00112\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u001a\u0012\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0+*\u00020\u0018\u001a\u0018\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e*\u00020\u0019\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0019\u0010\u0007\u001a\u00020\b*\u00020\t8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006-"}, d2 = {"JS_SAFE_ELEMENT_ADAPTER", "Lcom/google/gson/TypeAdapter;", "Lcom/google/gson/JsonElement;", "getJS_SAFE_ELEMENT_ADAPTER", "()Lcom/google/gson/TypeAdapter;", "JS_SAFE_ELEMENT_ADAPTER$delegate", "Lkotlin/Lazy;", "shouldConvertToString", "", "", "getShouldConvertToString", "(J)Z", "cropJSONArray", "Lorg/json/JSONArray;", "src", "dest", "filterParams", "Lorg/json/JSONObject;", "cropJSONObject", "filterJSONObject", "memberNumbersToString", "T", "(Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonElement;", "", "Lcom/google/gson/JsonArray;", "Lcom/google/gson/JsonObject;", "publicWriteTo", "stringer", "Lorg/json/JSONStringer;", "shallowToMap", "", "", "transformValue", "Lkotlin/Function2;", "toForJsJavaType", "", "toForJsMap", "toImmutableDelegatedMap", "toJSONType", "toJavaType", "toJsSafeString", "(Lcom/google/gson/JsonElement;)Ljava/lang/String;", "toList", "", "toMap", "annie_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private static final g f1493a = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1494a, Function0.class, "com.byted.broadcast.lite"));

    private static final TypeAdapter<JsonElement> a() {
        return (TypeAdapter) ZeusTransformUtils.preCheckCast(f1493a.a(), TypeAdapter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(long j) {
        return j >= ((long) ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED) || j <= ((long) Integer.MIN_VALUE);
    }

    public static final <T extends JsonElement> String a(T t) {
        l.d(t, "$this$toJsSafeString");
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter((Writer) ZeusTransformUtils.preCheckCast(stringWriter, Writer.class, "com.byted.broadcast.lite"));
        jsonWriter.setLenient(true);
        a().write(jsonWriter, t);
        String stringWriter2 = stringWriter.toString();
        l.b(stringWriter2, "stringWriter.toString()");
        return stringWriter2;
    }

    public static final Map<String, Object> a(JsonObject jsonObject) {
        l.d(jsonObject, "$this$toMap");
        return (Map) ZeusTransformUtils.preCheckCast(new GsonMap(jsonObject), Map.class, "com.byted.broadcast.lite");
    }

    public static final Map<String, Object> b(JsonObject jsonObject) {
        l.d(jsonObject, "$this$toForJsMap");
        return (Map) ZeusTransformUtils.preCheckCast(new JsGsonMap(jsonObject), Map.class, "com.byted.broadcast.lite");
    }

    public static final Map<String, Object> a(JSONObject jSONObject) {
        l.d(jSONObject, "$this$toImmutableDelegatedMap");
        return (Map) ZeusTransformUtils.preCheckCast(new ReadonlyJSONObjectMap(jSONObject), Map.class, "com.byted.broadcast.lite");
    }

    public static final List<Object> a(JsonArray jsonArray) {
        l.d(jsonArray, "$this$toList");
        return (List) ZeusTransformUtils.preCheckCast(new GsonList(jsonArray), List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/annie/param/UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2$1", "invoke", "()Lcom/bytedance/android/annie/param/UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2$1;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<AnonymousClass1> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1494a = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.annie.g.r$a$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new TypeAdapter<JsonElement>() { // from class: com.bytedance.android.annie.g.r.a.1
                public /* synthetic */ void write(JsonWriter jsonWriter, Object obj) {
                    a(jsonWriter, (JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
                }

                public void a(JsonWriter jsonWriter, JsonElement jsonElement) {
                    l.d(jsonWriter, "out");
                    if (jsonElement == null || jsonElement.isJsonNull()) {
                        jsonWriter.nullValue();
                        return;
                    }
                    if (jsonElement.isJsonPrimitive()) {
                        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                        l.b(asJsonPrimitive, "value.asJsonPrimitive");
                        if (asJsonPrimitive.isNumber() && r.b(jsonElement.getAsLong())) {
                            jsonWriter.value(jsonElement.getAsString());
                            return;
                        }
                    }
                    if (jsonElement.isJsonArray()) {
                        jsonWriter.beginArray();
                        JsonArray asJsonArray = jsonElement.getAsJsonArray();
                        l.b(asJsonArray, "value.asJsonArray");
                        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(asJsonArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it.hasNext()) {
                            a(jsonWriter, (JsonElement) ZeusTransformUtils.preCheckCast(it.next(), JsonElement.class, "com.byted.broadcast.lite"));
                        }
                        jsonWriter.endArray();
                        return;
                    }
                    if (jsonElement.isJsonObject()) {
                        jsonWriter.beginObject();
                        Set entrySet = jsonElement.getAsJsonObject().entrySet();
                        l.b(entrySet, "value.asJsonObject.entrySet()");
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                            JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
                            jsonWriter.name(str);
                            a(jsonWriter, jsonElement2);
                        }
                        jsonWriter.endObject();
                        return;
                    }
                    TypeAdapters.JSON_ELEMENT.write(jsonWriter, jsonElement);
                }

                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public JsonElement read(JsonReader jsonReader) {
                    Object read = TypeAdapters.JSON_ELEMENT.read(jsonReader);
                    l.b(read, "TypeAdapters.JSON_ELEMENT.read(`in`)");
                    return (JsonElement) ZeusTransformUtils.preCheckCast(read, JsonElement.class, "com.byted.broadcast.lite");
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(JsonElement jsonElement) {
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonNull.class)) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonObject.class)) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(jsonElement, JsonObject.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonArray.class)) {
            return a((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement, JsonArray.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonPrimitive.class)) {
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isNumber()) {
                return (Serializable) ZeusTransformUtils.preCheckCast(((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsNumber(), Serializable.class, "com.byted.broadcast.lite");
            }
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isString()) {
                return (Serializable) ZeusTransformUtils.preCheckCast(((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsString(), Serializable.class, "com.byted.broadcast.lite");
            }
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isBoolean()) {
                return (Serializable) ZeusTransformUtils.preCheckCast(Boolean.valueOf(((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsBoolean()), Serializable.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Unknown JsonPrimitive type: " + jsonElement.getClass().getCanonicalName()), Throwable.class, "com.byted.broadcast.lite"));
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Unknown JsonElement type: " + jsonElement.getClass().getCanonicalName()), Throwable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(JsonElement jsonElement) {
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonNull.class)) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonObject.class)) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(jsonElement, JsonObject.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonArray.class)) {
            return a((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement, JsonArray.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(jsonElement, JsonPrimitive.class)) {
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isNumber()) {
                Number asNumber = ((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsNumber();
                if (ZeusTransformUtils.instanceOf(asNumber, LazilyParsedNumber.class)) {
                    asNumber = (Number) ZeusTransformUtils.preCheckCast(Double.valueOf(asNumber.doubleValue()), Number.class, "com.byted.broadcast.lite");
                }
                return (Serializable) ZeusTransformUtils.preCheckCast(asNumber, Serializable.class, "com.byted.broadcast.lite");
            }
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isString()) {
                return (Serializable) ZeusTransformUtils.preCheckCast(((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsString(), Serializable.class, "com.byted.broadcast.lite");
            }
            if (((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).isBoolean()) {
                return (Serializable) ZeusTransformUtils.preCheckCast(Boolean.valueOf(((JsonPrimitive) ZeusTransformUtils.preCheckCast(jsonElement, JsonPrimitive.class, "com.byted.broadcast.lite")).getAsBoolean()), Serializable.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Unknown JsonPrimitive type: " + jsonElement.getClass().getCanonicalName()), Throwable.class, "com.byted.broadcast.lite"));
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Unknown JsonElement type: " + jsonElement.getClass().getCanonicalName()), Throwable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object b(Object obj) {
        Object readonlyJSONArrayList;
        if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
            readonlyJSONArrayList = new ReadonlyJSONObjectMap((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        } else {
            if (!ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                if (l.a(obj, JSONObject.NULL)) {
                    return null;
                }
                return obj;
            }
            readonlyJSONArrayList = new ReadonlyJSONArrayList((JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, "com.byted.broadcast.lite"));
        }
        return readonlyJSONArrayList;
    }

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        l.d(jSONObject, "$this$filterJSONObject");
        return jSONObject2 == null ? jSONObject : a(jSONObject, new JSONObject(), jSONObject2);
    }

    private static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Iterator<String> keys = jSONObject3.keys();
        l.b(keys, "filterParams.keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object opt = jSONObject.opt(str);
            if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                JSONObject optJSONObject = jSONObject3.optJSONObject(str);
                jSONObject2.put(str, optJSONObject == null ? (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite") : a((JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite"), new JSONObject(), optJSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONObject optJSONObject2 = jSONObject3.optJSONObject(str);
                jSONObject2.put(str, optJSONObject2 == null ? (JSONArray) ZeusTransformUtils.preCheckCast(opt, JSONArray.class, "com.byted.broadcast.lite") : a((JSONArray) ZeusTransformUtils.preCheckCast(opt, JSONArray.class, "com.byted.broadcast.lite"), new JSONArray(), optJSONObject2));
            } else {
                jSONObject2.put(str, opt);
            }
        }
        return jSONObject2;
    }

    private static final JSONArray a(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("_length", -1);
        JSONObject optJSONObject = jSONObject.optJSONObject("_filter_keys");
        int coerceAtMost = optInt > -1 ? RangesKt.coerceAtMost(optInt, jSONArray.length()) : jSONArray.length();
        for (int i = 0; i < coerceAtMost; i++) {
            Object opt = jSONArray.opt(i);
            if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                jSONArray2.put(optJSONObject == null ? (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite") : a((JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite"), new JSONObject(), optJSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                JSONArray jSONArray3 = (JSONArray) ZeusTransformUtils.preCheckCast(opt, JSONArray.class, "com.byted.broadcast.lite");
                if (optJSONObject != null) {
                    jSONArray3 = a(jSONArray3, new JSONArray(), optJSONObject);
                }
                jSONArray2.put(jSONArray3);
            } else {
                jSONArray2.put(opt);
            }
        }
        return jSONArray2;
    }
}
