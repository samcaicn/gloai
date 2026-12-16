package com.bytedance.android.live.core.setting;

import com.bytedance.android.live.core.setting.v2.vo.SettingCallback;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: SettingUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static SettingCallback f3581a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3582b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f3583c = false;
    private static Gson d = i.a();

    public static <T> T a(String str, String str2, Type type, T t) {
        return (T) j.a(str, str2, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), t, false);
    }

    public static <T> T a(String str, String str2, Type type, T t, T t2, boolean z, boolean z2) {
        return (T) j.a(str, str2, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), t, t2, z, z2);
    }

    public static Object a(String str, String str2) {
        return j.a(str, str2);
    }

    public static boolean a(SettingKey settingKey, String str) {
        return j.a(settingKey, str);
    }

    public static String a(SettingKey settingKey) {
        return j.a("key_ttlive_sdk_setting", settingKey);
    }

    public static String b(SettingKey settingKey) {
        return j.a(settingKey);
    }

    public static String c(SettingKey settingKey) {
        return settingKey.getName();
    }

    public static String d(SettingKey settingKey) {
        return settingKey.getDescription();
    }

    public static Type e(SettingKey settingKey) {
        return settingKey.getType();
    }

    public static String[] f(SettingKey settingKey) {
        return settingKey.getOption();
    }

    public static <T> T g(SettingKey<T> settingKey) {
        return settingKey.getDefaultValue();
    }

    public static <T> T h(SettingKey<T> settingKey) {
        return settingKey.getDebugValue();
    }

    public static void a(boolean z) {
        f3582b = z;
    }

    public static boolean a() {
        return f3582b;
    }

    public static boolean b() {
        return f3583c || LiveSettingOldContext.a();
    }

    public static Gson c() {
        return d;
    }
}
