package com.bytedance.android.live.browser.jsbridge;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GsonTypeAdapters.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/JsFloatTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "", "()V", "read", "reader", "Lcom/google/gson/stream/JsonReader;", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Float;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Float;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class JsFloatTypeAdapter extends TypeAdapter<Float> {
    public /* synthetic */ void write(JsonWriter jsonWriter, Object obj) {
        a(jsonWriter, (Float) ZeusTransformUtils.preCheckCast(obj, Float.class, "com.byted.broadcast.lite"));
    }

    public void a(JsonWriter jsonWriter, Float f) {
        kotlin.jvm.internal.l.d(jsonWriter, "writer");
        if (f == null) {
            jsonWriter.nullValue();
        } else if (kotlin.jvm.internal.l.a(f, 0.0f)) {
            jsonWriter.value((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite"));
        } else {
            jsonWriter.value(String.valueOf(f.floatValue()));
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float read(JsonReader jsonReader) {
        kotlin.jvm.internal.l.d(jsonReader, "reader");
        JsonToken peek = jsonReader.peek();
        if (peek != null) {
            int i = p.f3068a[peek.ordinal()];
            if (i == 1) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
            if (i == 2) {
                jsonReader.nextNull();
                return null;
            }
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new JsonParseException("Expected NUMBER but was " + peek), Throwable.class, "com.byted.broadcast.lite"));
    }
}
