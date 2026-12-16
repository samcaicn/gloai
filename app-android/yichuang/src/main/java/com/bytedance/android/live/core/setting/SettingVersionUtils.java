package com.bytedance.android.live.core.setting;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: SettingVersionUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0014H\u0007J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007J\b\u0010 \u001a\u00020\u0011H\u0007J\u0012\u0010 \u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/core/setting/SettingVersionUtils;", "", "()V", "KEY_DOLPHIN_EXTRA", "", "KEY_SETTING_SDK_VERSION", "LOCAL_SETTING_EXTRAS", "Landroid/content/SharedPreferences;", "SETTING_UPDATE_MODE_FULL", "SETTING_UPDATE_MODE_INCR", "SP_NAME", "VERSION_V1", "VERSION_V2", "mCurrentVersion", "previousColdSettingUpdateTime", "", "canRequestLite", "", "getLocalSettingExtrasSharedPreferences", "getSettingExtraParams", "", "isFullUpdate", "settingElement", "Lcom/google/gson/JsonElement;", "isIncrUpdate", "removeSettingExtras", "", "setSettingSdkVersion", CJOuterPayManager.KEY_VERSION, "updateSettingExtras", "extras", "Lcom/google/gson/JsonObject;", "useV2", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingVersionUtils {

    /* renamed from: b, reason: collision with root package name */
    private static SharedPreferences f3585b;

    /* renamed from: c, reason: collision with root package name */
    private static long f3586c;

    /* renamed from: a, reason: collision with root package name */
    public static final SettingVersionUtils f3584a = new SettingVersionUtils();
    private static String d = "";

    private SettingVersionUtils() {
    }

    private final SharedPreferences b() {
        if (f3585b == null) {
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(j.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                l.b("getLocalSettingExtrasSharedPreferences - context is null", (Throwable) ZeusTransformUtils.preCheckCast(new Exception("getLocalSettingExtrasSharedPreferences - context is null"), Throwable.class, "com.byted.broadcast.lite"));
                return null;
            }
            f3585b = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(j.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_setting_extra", 0);
        }
        return f3585b;
    }

    @JvmStatic
    public static final void a(JsonObject jsonObject) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        if (jsonObject == null || !jsonObject.has("dolphin_extra")) {
            return;
        }
        JsonElement jsonElement = jsonObject.get("dolphin_extra");
        kotlin.jvm.internal.l.b(jsonElement, "extras[KEY_DOLPHIN_EXTRA]");
        String asString = jsonElement.getAsString();
        SharedPreferences b2 = f3584a.b();
        if (b2 != null && (edit = b2.edit()) != null && (putString = edit.putString("dolphin_extra", asString)) != null) {
            putString.apply();
        }
        SettingTracer.a("update dolphin extra: " + asString);
    }

    @JvmStatic
    public static final void a(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        kotlin.jvm.internal.l.d(str, CJOuterPayManager.KEY_VERSION);
        d = str;
        SharedPreferences b2 = f3584a.b();
        if (b2 != null && (edit = b2.edit()) != null && (putString = edit.putString("setting_sdk_version", str)) != null) {
            putString.apply();
        }
        f3586c = System.currentTimeMillis();
        SettingTracer.a("set setting sdk version: " + str);
    }

    @JvmStatic
    public static final boolean a() {
        String string;
        if (SettingOptConfig.f3531a.a()) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("v2", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        SharedPreferences b2 = f3584a.b();
        String str = "v1";
        if (b2 != null && (string = b2.getString("setting_sdk_version", "v1")) != null) {
            str = string;
        }
        d = str;
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("v2", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final boolean a(JsonElement jsonElement) {
        JsonObject jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast((Object) null, JsonObject.class, "com.byted.broadcast.lite");
        if (jsonElement != null) {
            jsonObject = jsonElement.getAsJsonObject();
        }
        if (jsonObject == null || !jsonObject.has("setting_version")) {
            return false;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("v2", CharSequence.class, "com.byted.broadcast.lite");
        JsonElement jsonElement2 = jsonObject.get("setting_version");
        kotlin.jvm.internal.l.b(jsonElement2, "settingExtra[\"setting_version\"]");
        return TextUtils.equals(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(jsonElement2.getAsString(), CharSequence.class, "com.byted.broadcast.lite"));
    }
}
