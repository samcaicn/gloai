package com.bytedance.android.live.core.setting.v2;

import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.bytedance.android.live.core.setting.v2.cache.CacheManger;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger;
import com.bytedance.android.live.core.setting.v2.helper.SettingGsonHelper;
import com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig;
import com.bytedance.android.live.core.setting.v2.helper.a;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.SettingV2Monitor;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SettingCacheV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\"\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0016J/\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u0002H\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001eJ/\u0010\u001f\u001a\u0004\u0018\u00010\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u0002H\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\"\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\fH\u0016J1\u0010#\u001a\u0004\u0018\u0001H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u0001H\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u001eJ/\u0010$\u001a\u0004\u0018\u0001H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010&J?\u0010'\u001a\u0004\u0018\u0001H\u001d\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0016\u001a\u0002H\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010)J9\u0010'\u001a\u0004\u0018\u00010\u001b\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u0001H\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010*J.\u0010+\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010,\u001a\u00020-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J$\u0010/\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/SettingCacheV2;", "Lcom/bytedance/android/live/core/setting/v2/ISettingV2;", "()V", "BOOLEAN_TYPE", "", "DEFAULT_LONG_VALUE", "", "DEFAULT_TYPE", "JSON_ARRAY_TYPE", "JSON_OBJECT_TYPE", "LONG_TYPE", "PREFIX", "", "STRING_TYPE", "TAG", "containsKey", "", "key", "valueCacheType", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$CacheType;", "containsTestKey", "getBoolean", "defaultValue", "type", "Ljava/lang/reflect/Type;", "getCacheMap", "", "", "getCacheObject", "T", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getNumber", "getOriginValue", "getString", "getTestOriginValue", "getTestUpdateValue", "getTransientValue", "isLocalTest", "(Ljava/lang/String;Ljava/lang/reflect/Type;Z)Ljava/lang/Object;", "getValue", "isSticky", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;ZZ)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$CacheType;)Ljava/lang/Object;", "update", "operation", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$Operation;", "map", "updateTestLocal", "value", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingCacheV2 {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingCacheV2 f3515a = new SettingCacheV2();

    private SettingCacheV2() {
    }

    public <T> T a(String str, Type type, boolean z) {
        Object obj;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        if (z && SettingIncStrategy.f3547a.a().a(str)) {
            T t = (T) ((Void) ZeusTransformUtils.preCheckCast(a(str, (String) null, type2), Void.class, "com.byted.broadcast.lite"));
            SettingReportMonitor.f3543a.a("_TEST", "getValue 从test开始获取值，key=" + str + ", value = " + t);
            return t;
        }
        if (a(str, ICacheManger.a.TRANSIENT)) {
            return (T) SettingGsonHelper.f3529a.a().fromJson(String.valueOf(a(str, null, type2, ICacheManger.a.TRANSIENT)), type2);
        }
        if (!a().containsKey(str) || (obj = a().get(str)) == null) {
            return null;
        }
        SettingCacheV2 settingCacheV2 = f3515a;
        ICacheManger.a aVar = ICacheManger.a.TRANSIENT;
        ICacheManger.b bVar = ICacheManger.b.PLUS;
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put(str, obj);
        settingCacheV2.update(aVar, bVar, map);
        return (T) SettingGsonHelper.f3529a.a().fromJson(obj.toString(), type2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(String str, T t, Type type, boolean z, boolean z2) {
        Object c2;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        if (z2) {
            try {
                if (SettingIncStrategy.f3547a.a().a(str)) {
                    T t2 = (T) a(str, (String) t, type2);
                    SettingReportMonitor.f3543a.a("_TEST", "getValue 从test开始获取值，key=" + str + ", value = " + t2);
                    return t2;
                }
            } catch (Exception e) {
                LiveSettingOldContext.a("SettingCacheV2", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                SettingV2Monitor.f3545a.a(1, str, type2 != null ? type2.toString() : null, t != null ? t.toString() : null, e.getMessage());
                return t;
            }
        }
        if (t == null) {
            if (SettingOptConfig.f3531a.c()) {
                return (T) a(str, type2, z2);
            }
            if (!a().containsKey(str)) {
                return t;
            }
            Object obj = a().get(str);
            if (obj != null) {
                return (T) SettingGsonHelper.f3529a.a().fromJson(obj.toString(), type2);
            }
            return null;
        }
        if (z && a(str, ICacheManger.a.STICKY)) {
            Object a2 = a(str, t, type2, ICacheManger.a.STICKY);
            if (ZeusTransformUtils.instanceOf(a2, Object.class)) {
                r0 = a2;
            }
            return r0 != null ? (T) r0 : t;
        }
        if (l.a(type2, Boolean.class)) {
            c2 = Boolean.valueOf(a(str, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), type2));
        } else if (l.a(type2, String.class)) {
            c2 = b(str, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"), type2);
        } else if (l.a(type2, Integer.class)) {
            c2 = b(str, (String) t, type2);
            Long l = (Long) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(c2, Long.class) ? null : c2, Long.class, "com.byted.broadcast.lite");
            if (l != null) {
                c2 = Integer.valueOf((int) l.longValue());
            }
        } else if (l.a(type2, Float.class)) {
            Object b2 = b(str, (String) t, type2);
            c2 = Float.valueOf(a.a(b2 != null ? b2.toString() : null, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()));
        } else if (l.a(type2, Long.class)) {
            c2 = b(str, (String) t, type2);
        } else {
            c2 = c(str, t, type2);
        }
        if (!ZeusTransformUtils.instanceOf(c2, Object.class)) {
            c2 = null;
        }
        if (z && c2 != null) {
            ICacheManger.a aVar = ICacheManger.a.STICKY;
            ICacheManger.b bVar = ICacheManger.b.PLUS;
            Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(str, c2);
            update(aVar, bVar, map);
        }
        return c2 != null ? (T) c2 : t;
    }

    public Object a(String str) {
        l.d(str, "key");
        return a().get(str);
    }

    public Map<String, Object> a() {
        return SettingIncStrategy.f3547a.a().a();
    }

    public boolean a(String str, String str2, Type type) {
        Object obj;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            CacheManger a2 = SettingIncStrategy.f3547a.a();
            ICacheManger.b bVar = ICacheManger.b.MINUS;
            Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(str, "");
            return a2.a(bVar, map);
        }
        CacheManger a3 = SettingIncStrategy.f3547a.a();
        ICacheManger.b bVar2 = ICacheManger.b.PLUS;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (l.a(type2, Boolean.class)) {
            obj = Boolean.valueOf(Boolean.parseBoolean(str2));
        } else if (l.a(type2, Integer.class)) {
            obj = Integer.valueOf(Integer.parseInt(str2));
        } else if (l.a(type2, Float.class)) {
            obj = Float.valueOf(Float.parseFloat(str2));
        } else {
            obj = str2;
            if (l.a(type2, Long.class)) {
                obj = Long.valueOf(Long.parseLong(str2));
            }
        }
        map2.put(str, obj);
        return a3.a(bVar2, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        try {
            if (SettingIncStrategy.f3547a.a().a(str)) {
                Object a2 = SettingIncStrategy.f3547a.a().a(str, t, type2);
                r1 = ZeusTransformUtils.instanceOf(a2, Object.class) ? a2 : null;
                if (r1 == null) {
                    return t;
                }
            }
            return r1;
        } catch (Exception e) {
            SettingReportMonitor.f3543a.e("key = " + str + e.getLocalizedMessage());
            return t;
        }
    }

    public Object b(String str) {
        l.d(str, "key");
        return SettingIncStrategy.f3547a.a().b(str);
    }

    public boolean c(String str) {
        l.d(str, "key");
        return SettingIncStrategy.f3547a.a().a(str);
    }

    private final boolean a(String str, boolean z, Type type) {
        Object a2 = a(str, Boolean.valueOf(z), (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), ICacheManger.a.LOCAL_CACHE);
        return a2 != null ? a.a(a2, z) : z;
    }

    private final String b(String str, String str2, Type type) {
        Object a2 = a(str, str2, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), ICacheManger.a.LOCAL_CACHE);
        if (ZeusTransformUtils.instanceOf(a2, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(a2, String.class, "com.byted.broadcast.lite");
        }
        if (a2 != null) {
            str2 = SettingGsonHelper.f3529a.a().toJson(a2);
        }
        l.b(str2, "if (value != null) {\n   …ltValue\n                }");
        return str2;
    }

    private final <T> Object b(String str, T t, Type type) {
        Object a2 = a(str, t, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), ICacheManger.a.LOCAL_CACHE);
        return a2 != null ? a2 : t;
    }

    private final <T> T c(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        if (a(str, ICacheManger.a.OBJECT)) {
            T t2 = (T) a(str, t, type2, ICacheManger.a.OBJECT);
            Class<?> cls = (Class) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(type2, Class.class) ? null : type2, Class.class, "com.byted.broadcast.lite");
            if (cls != null && t2 != null && t2.getClass().isAssignableFrom(cls)) {
                return t2 != null ? t2 : t;
            }
        }
        Object a2 = a(str, t, type2, ICacheManger.a.LOCAL_CACHE);
        if (SettingOptConfig.f3531a.a()) {
            if (a2 != null) {
                t = (T) a2;
            }
        } else if (a2 != null) {
            t = (T) SettingGsonHelper.f3529a.a().fromJson(SettingGsonHelper.f3529a.a().toJson(a2), type2);
        }
        if (t == null) {
            ICacheManger.a aVar = ICacheManger.a.OBJECT;
            ICacheManger.b bVar = ICacheManger.b.MINUS;
            Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put(str, "");
            update(aVar, bVar, map);
        } else {
            ICacheManger.a aVar2 = ICacheManger.a.OBJECT;
            ICacheManger.b bVar2 = ICacheManger.b.PLUS;
            Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put(str, t);
            update(aVar2, bVar2, map2);
        }
        return t;
    }

    private final <T> Object a(String str, T t, Type type, ICacheManger.a aVar) {
        return SettingIncStrategy.f3547a.a().a(str, t, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), aVar);
    }

    private final Object update(ICacheManger.a aVar, ICacheManger.b bVar, Map<String, ? extends Object> map) {
        return Boolean.valueOf(SettingIncStrategy.f3547a.a().update(aVar, bVar, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")));
    }

    private final boolean a(String str, ICacheManger.a aVar) {
        return SettingIncStrategy.f3547a.a().a(str, aVar);
    }
}
