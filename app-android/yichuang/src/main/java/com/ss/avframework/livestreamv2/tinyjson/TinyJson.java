package com.ss.avframework.livestreamv2.tinyjson;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: TinyJson.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u0001H\u0004H\u0007¢\u0006\u0002\u0010\nJ-\u0010\u000b\u001a\u00020\u0006\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\f\u001a\u0002H\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/ss/avframework/livestreamv2/tinyjson/TinyJson;", "", "()V", "fromJson", "T", "json", "Lorg/json/JSONObject;", "clazz", "Ljava/lang/Class;", "incremental", "(Lorg/json/JSONObject;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "toJson", "obj", "(Ljava/lang/Object;Ljava/lang/Class;)Lorg/json/JSONObject;", "velive_release"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.ss.avframework.livestreamv2.tinyjson.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class TinyJson {
    public static final TinyJson a = new TinyJson();

    private TinyJson() {
    }

    @JvmStatic
    public static final <T> T a(JSONObject json, Class<T> clazz, T t) {
        l.e(json, "json");
        l.e(clazz, "clazz");
        return (T) Deserializer.a.a(json, (Class<Class<T>>) clazz, (Class<T>) t);
    }
}
