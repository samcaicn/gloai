package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.api.d.subscribe.GsonUtil;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: FetchTimingSession.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0012\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/bridge/FetchTimingSession;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "()V", "recordJsbEndTiming", "", "json", "Lcom/google/gson/JsonObject;", "Lorg/json/JSONObject;", "recordJsbStartTiming", "recordNetEndTiming", "recordNetStartTiming", "recordTiming", "timingName", "wrapTimingTo", "recordTo", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FetchTimingSession extends ConcurrentHashMap<String, Long> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f995a = new a(null);

    public Long a(String str, Long l) {
        return (Long) ZeusTransformUtils.preCheckCast(super.getOrDefault(str, l), Long.class, "com.byted.broadcast.lite");
    }

    public boolean a(Long l) {
        return super.containsValue(l);
    }

    public boolean b(String str) {
        return super.containsKey(str);
    }

    public boolean b(String str, Long l) {
        return super.remove(str, l);
    }

    public Long c(String str) {
        return (Long) ZeusTransformUtils.preCheckCast(super.get(str), Long.class, "com.byted.broadcast.lite");
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public Long d(String str) {
        return (Long) ZeusTransformUtils.preCheckCast(super.remove(str), Long.class, "com.byted.broadcast.lite");
    }

    public Set d() {
        return super.entrySet();
    }

    public Set e() {
        return super.keySet();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<String, Long>> entrySet() {
        return d();
    }

    public Collection f() {
        return super.values();
    }

    public int g() {
        return super.size();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return c((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object getOrDefault(Object obj, Object obj2) {
        return ZeusTransformUtils.instanceOf(obj, String.class) ? a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (Long) ZeusTransformUtils.preCheckCast(obj2, Long.class, "com.byted.broadcast.lite")) : obj2;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final Set<String> keySet() {
        return e();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return d((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (ZeusTransformUtils.instanceOf(obj, String.class) && ZeusTransformUtils.instanceOf(obj2, Long.class)) {
            return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (Long) ZeusTransformUtils.preCheckCast(obj2, Long.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final int size() {
        return g();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public final Collection<Long> values() {
        return f();
    }

    public final void a() {
        a("native_jsb_start_time");
    }

    public final void b() {
        a("native_net_start_time");
    }

    public final void c() {
        a("native_net_end_time");
    }

    public final void a(JSONObject jSONObject) {
        a("native_jsb_end_time");
        b(jSONObject);
    }

    public final void a(JsonObject jsonObject) {
        a("native_jsb_end_time");
        b(jsonObject);
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "timingName");
        put(str, Long.valueOf(System.currentTimeMillis()));
    }

    private final void b(JSONObject jSONObject) {
        try {
            o.a aVar = o.a;
            o.f(jSONObject != null ? jSONObject.putOpt("perf_timing", new JSONObject((Map) ZeusTransformUtils.preCheckCast(this, Map.class, "com.byted.broadcast.lite"))) : null);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    private final void b(JsonObject jsonObject) {
        ab abVar;
        try {
            o.a aVar = o.a;
            if (jsonObject != null) {
                jsonObject.add("perf_timing", GsonUtil.f962a.a(this));
                abVar = ab.a;
            } else {
                abVar = null;
            }
            o.f(abVar);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    /* compiled from: FetchTimingSession.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/bridge/FetchTimingSession$Companion;", "", "()V", "KEY_PARAM_ENABLE_TIMING", "", "KEY_PERF_TIMING", "TIME_NATIVE_JSB_END", "TIME_NATIVE_JSB_START", "TIME_NATIVE_NET_END", "TIME_NATIVE_NET_START", "create", "Lcom/bytedance/android/annie/bridge/FetchTimingSession;", "enableTiming", "", "createByParams", "params", "Lcom/google/gson/JsonObject;", "Lorg/json/JSONObject;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final FetchTimingSession a(JSONObject jSONObject) {
            kotlin.jvm.internal.l.d(jSONObject, "params");
            return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(jSONObject.optBoolean("enable_timing", false));
        }

        public final FetchTimingSession a(JsonObject jsonObject) {
            kotlin.jvm.internal.l.d(jsonObject, "params");
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive("enable_timing");
            if (asJsonPrimitive != null) {
                if (!asJsonPrimitive.isBoolean()) {
                    asJsonPrimitive = null;
                }
                if (asJsonPrimitive != null) {
                    return FetchTimingSession.f995a.a(asJsonPrimitive.getAsBoolean());
                }
            }
            return null;
        }

        public final FetchTimingSession a(boolean z) {
            try {
                o.a aVar = o.a;
                if (!z) {
                    return null;
                }
                FetchTimingSession fetchTimingSession = new FetchTimingSession();
                fetchTimingSession.a();
                return fetchTimingSession;
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
                return null;
            }
        }
    }
}
