package com.bytedance.android.live.core.setting;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.u;

/* compiled from: HostSettingCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002J'\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u0002H\rH\u0007¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/setting/HostSettingCache;", "", "()V", "NAME", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSp", "getValue", "T", "key", "Lcom/bytedance/android/livesdkapi/setting/HostSettingKey;", "defaultValue", "(Lcom/bytedance/android/livesdkapi/setting/HostSettingKey;Ljava/lang/Object;)Ljava/lang/Object;", "putValue", "", "value", "livefoundation_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.HostSettingCache, reason: from Kotlin metadata */
/* loaded from: /Volumes/HostSettingCache/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HostSettingCache {

    /* renamed from: a, reason: collision with root package name */
    public static final HostSettingCache f3557a = new HostSettingCache();

    /* renamed from: b, reason: collision with root package name */
    private static SharedPreferences f3558b;

    private HostSettingCache() {
    }

    private final SharedPreferences a() {
        if (f3558b == null && ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) != null) {
            f3558b = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_open_sdk_shared_pref_cache_host", 0);
        }
        return f3558b;
    }

    @JvmStatic
    public static final <T> T a(HostSettingKey hostSettingKey, T t) {
        kotlin.jvm.internal.l.HostSettingCache(hostSettingKey, "key");
        kotlin.jvm.internal.l.HostSettingCache(t, "defaultValue");
        SharedPreferences a2 = f3557a.a();
        if (a2 != null) {
            String key = hostSettingKey.getKey();
            try {
                if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
                    return (T) ZeusTransformUtils.preCheckCast(Boolean.valueOf(a2.getBoolean(key, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue())), Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
                    return (T) ZeusTransformUtils.preCheckCast(Integer.valueOf(a2.getInt(key, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(t, Long.class)) {
                    return (T) ZeusTransformUtils.preCheckCast(Long.valueOf(a2.getLong(key, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue())), Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(t, Float.class)) {
                    return (T) ZeusTransformUtils.preCheckCast(Float.valueOf(a2.getFloat(key, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue())), Object.class, "com.byted.broadcast.lite");
                }
                if (ZeusTransformUtils.instanceOf(t, String.class)) {
                    String string = a2.getString(key, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
                    if (string != null) {
                        return (T) ZeusTransformUtils.preCheckCast(string, Object.class, "com.byted.broadcast.lite");
                    }
                    throw new u("null cannot be cast to non-null type T");
                }
            } catch (Exception unused) {
            }
        }
        return t;
    }

    @JvmStatic
    public static final boolean b(HostSettingKey hostSettingKey, Object obj) {
        kotlin.jvm.internal.l.HostSettingCache(hostSettingKey, "key");
        kotlin.jvm.internal.l.HostSettingCache(obj, "value");
        SharedPreferences a2 = f3557a.a();
        if (a2 != null) {
            String key = hostSettingKey.getKey();
            if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
                a2.edit().putBoolean(key, ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue()).apply();
                return true;
            }
            if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                a2.edit().putInt(key, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue()).apply();
                return true;
            }
            if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                a2.edit().putLong(key, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")).longValue()).apply();
                return true;
            }
            if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
                a2.edit().putFloat(key, ((Float) ZeusTransformUtils.preCheckCast(obj, Float.class, "com.byted.broadcast.lite")).floatValue()).apply();
                return true;
            }
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                a2.edit().putString(key, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")).apply();
                return true;
            }
        }
        return false;
    }
}
