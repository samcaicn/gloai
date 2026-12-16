package com.android.ttcjpaysdk.base.settings.abtest;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: CJPayABExperimentUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J/\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f2\u0006\u0010\r\u001a\u0002H\n¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\b¨\u0006\u0010"}, d2 = {"Lcom/android/ttcjpaysdk/base/settings/abtest/CJPayABExperimentUtils;", "", "()V", "checkABSDKInstalled", "", "exposureWithKey", "", "key", "", "getABValueFromSettings", "T", "type", "Ljava/lang/Class;", "defaultValue", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "getAbVersionForRequestParams", "base-settings_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayABExperimentUtils {
    public static final CJPayABExperimentUtils INSTANCE = new CJPayABExperimentUtils();

    private CJPayABExperimentUtils() {
    }

    @JvmStatic
    public static final void exposureWithKey(String key) {
        l.d(key, "key");
        CJPayABExperimentKt.tryGetWithNoClassDefCatch((Function0) ZeusTransformUtils.preCheckCast(new CJPayABExperimentUtils$exposureWithKey$1(key), Function0.class, "com.byted.broadcast.lite"));
    }

    public final <T> T getABValueFromSettings(String key, Class<T> type, T defaultValue) {
        l.d(key, "key");
        l.d(type, "type");
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        if (!cJPaySettingsManager.getLibraConfigFromSettings().has(key)) {
            return defaultValue;
        }
        if (l.a(type, String.class)) {
            CJPaySettingsManager cJPaySettingsManager2 = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager2, "CJPaySettingsManager.getInstance()");
            return (T) cJPaySettingsManager2.getLibraConfigFromSettings().optString(key);
        }
        if (l.a(type, Integer.TYPE)) {
            CJPaySettingsManager cJPaySettingsManager3 = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager3, "CJPaySettingsManager.getInstance()");
            return (T) Integer.valueOf(cJPaySettingsManager3.getLibraConfigFromSettings().optInt(key));
        }
        if (l.a(type, Boolean.TYPE)) {
            CJPaySettingsManager cJPaySettingsManager4 = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager4, "CJPaySettingsManager.getInstance()");
            return (T) Boolean.valueOf(cJPaySettingsManager4.getLibraConfigFromSettings().optBoolean(key));
        }
        if (!l.a(type, CJPayObject.class)) {
            return defaultValue;
        }
        CJPaySettingsManager cJPaySettingsManager5 = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager5, "CJPaySettingsManager.getInstance()");
        return (T) CJPayJsonParser.fromJson(cJPaySettingsManager5.getLibraConfigFromSettings().optJSONObject(key), type);
    }

    public final boolean checkABSDKInstalled() {
        try {
            ZeusTransformUtils.forName("com.bytedance.dataplatform.ABExtraProvider", "com.byted.broadcast.lite");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String getAbVersionForRequestParams() {
        return (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(CJPayABExperimentKeys.getTwoRealNameAuth().value(false), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("new", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(CJPayABExperimentKeys.getQuickBindCardTestA().value(false), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(CJPayABExperimentKeys.getQuickBindCardTestA().value(false), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("2", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(CJPayABExperimentKeys.getQuickBindCardTestB().value(false), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("1", CharSequence.class, "com.byted.broadcast.lite"))) ? "cjpay_2_real_name_auth" : "";
    }
}
