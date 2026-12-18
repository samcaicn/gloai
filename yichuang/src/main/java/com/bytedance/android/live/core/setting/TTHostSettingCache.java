package com.bytedance.android.live.core.setting;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: TTHostSettingCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0013J1\u0010\u0014\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u00152\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u0002H\u0015¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J1\u0010\u001a\u001a\u0002H\u0015\"\u0004\b\u0000\u0010\u00152\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u0002H\u0015¢\u0006\u0002\u0010\u0018J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/core/setting/TTHostSettingCache;", "", "()V", "allSettings", "", "", "Lorg/json/JSONObject;", "getBoolean", "", "key", "name", "defaultValue", "getDouble", "", "getFloat", "", "getInt", "", "getLong", "", "getObject", "T", "typeOfT", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;", "getString", "getValue", "clazz", "updateSettings", "", "settings", "livefoundation_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TTHostSettingCache {

    /* renamed from: a, reason: collision with root package name */
    public static final TTHostSettingCache f3594a = new TTHostSettingCache();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, JSONObject> f3595b = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    private TTHostSettingCache() {
    }

    public final void a(String str, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(jSONObject, "settings");
        f3595b.put(str, jSONObject);
    }

    public final <T> T a(String str, String str2, Type type, T t) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        kotlin.jvm.internal.l.d(type2, "clazz");
        if (type2 == Boolean.TYPE) {
            if (t != null) {
                return (T) Boolean.valueOf(a(str, str2, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
            }
            throw new u("null cannot be cast to non-null type kotlin.Boolean");
        }
        if (type2 == Integer.TYPE || type2 == Short.TYPE) {
            if (t != null) {
                return (T) Integer.valueOf(a(str, str2, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()));
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
        if (type2 == Float.TYPE) {
            if (t != null) {
                return (T) Float.valueOf(a(str, str2, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()));
            }
            throw new u("null cannot be cast to non-null type kotlin.Float");
        }
        if (type2 == Long.TYPE) {
            if (t != null) {
                return (T) Long.valueOf(a(str, str2, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue()));
            }
            throw new u("null cannot be cast to non-null type kotlin.Long");
        }
        if (type2 == Double.TYPE) {
            if (t != null) {
                return (T) Double.valueOf(a(str, str2, ((Double) ZeusTransformUtils.preCheckCast(t, Double.class, "com.byted.broadcast.lite")).doubleValue()));
            }
            throw new u("null cannot be cast to non-null type kotlin.Double");
        }
        if (type2 == String.class) {
            if (t != null) {
                return (T) a(str, str2, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
            }
            throw new u("null cannot be cast to non-null type kotlin.String");
        }
        if (t != null) {
            return (T) b(str, str2, type2, t);
        }
        throw new u("null cannot be cast to non-null type kotlin.Any");
    }

    public final boolean a(String str, String str2, boolean z) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        return jSONObject == null ? z : jSONObject.optBoolean(str2, z);
    }

    public final int a(String str, String str2, int i) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        return jSONObject == null ? i : jSONObject.optInt(str2, i);
    }

    public final float a(String str, String str2, float f) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        return jSONObject == null ? f : (float) jSONObject.optDouble(str2, f);
    }

    public final long a(String str, String str2, long j) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        return jSONObject == null ? j : jSONObject.optLong(str2, j);
    }

    public final double a(String str, String str2, double d) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        return jSONObject == null ? d : jSONObject.optDouble(str2, d);
    }

    public final String a(String str, String str2, String str3) {
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        kotlin.jvm.internal.l.d(str3, "defaultValue");
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f3595b.get(str), JSONObject.class, "com.byted.broadcast.lite");
        if (jSONObject == null) {
            return str3;
        }
        String optString = jSONObject.optString(str2, str3);
        kotlin.jvm.internal.l.b(optString, "settings!!.optString(name,defaultValue)");
        return optString;
    }

    public final <T> T b(String str, String str2, Type type, T t) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "key");
        kotlin.jvm.internal.l.d(str2, "name");
        kotlin.jvm.internal.l.d(type2, "typeOfT");
        Map<String, JSONObject> map = f3595b;
        if (((JSONObject) ZeusTransformUtils.preCheckCast(map.get(str), JSONObject.class, "com.byted.broadcast.lite")) == null) {
            return t;
        }
        String str3 = "";
        if (map.get(str) != null) {
            JSONObject jSONObject = map.get(str);
            if (jSONObject == null) {
                kotlin.jvm.internal.l.a();
            }
            str3 = ((JSONObject) ZeusTransformUtils.preCheckCast(jSONObject, JSONObject.class, "com.byted.broadcast.lite")).optString(str2, "");
            kotlin.jvm.internal.l.b(str3, "allSettings[key]!!.optSt…     \"\"\n                )");
        }
        try {
            T t2 = (T) n.c().fromJson(str3, type2);
            return t2 == null ? t : t2;
        } catch (Exception e) {
            if (n.a()) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.core.b_.a.e("TTHostSettingCache", "getObj error:key:" + str + ", name:" + str2 + ",type:" + type2 + ", \n error:" + e);
            return t;
        }
    }
}
