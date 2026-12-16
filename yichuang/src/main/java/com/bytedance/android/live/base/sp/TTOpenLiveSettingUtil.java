package com.bytedance.android.live.base.sp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.IAnnieSettingService;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.SettingTracer;
import com.bytedance.android.live.core.setting.SettingVersionUtils;
import com.bytedance.android.live.core.setting.TTHostSettingCache;
import com.bytedance.android.live.core.setting.l;
import com.bytedance.android.live.core.setting.v2.tools.SettingV2Monitor;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TTOpenLiveSettingUtil {
    public static String LITE_OPEN_SETTING = "open_live_config";
    public static boolean TOB_ASYNC_SETTING_ENABLE = false;
    public static String settingAsync = "enable_async_update_settings";
    public static String settingExtraKey = "_setting_extra";
    public static String settingMode = "setting_update_mode";
    public static String settingVersion = "setting_version";
    public static PublishSubject<Boolean> update = PublishSubject.create();
    public static PublishSubject<Boolean> updateAB = PublishSubject.create();
    public static PublishSubject<Boolean> settingUpdateFinish = PublishSubject.create();

    public static void setLocalTest(boolean z) {
    }

    public static boolean isAsyncSettingEnable() {
        try {
            if (TOB_ASYNC_SETTING_ENABLE) {
                return true;
            }
            return ((JSONObject) ZeusTransformUtils.preCheckCast(((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getSetting(LITE_OPEN_SETTING, new JSONObject()), JSONObject.class, "com.byted.broadcast.lite")).optBoolean(settingAsync, true);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static void updateSettings(Context context, final JsonObject jsonObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || jsonObject == null) {
            return;
        }
        settingDataAdapter(jsonObject);
        JsonElement jsonElement = jsonObject.get(settingExtraKey);
        if (jsonElement != null && jsonElement.isJsonObject() && SettingVersionUtils.a(jsonElement)) {
            l.a("update setting v2");
            SettingVersionUtils.a("v2");
            updateSettingsV2(context2, jsonObject, jsonElement.getAsJsonObject());
        } else {
            ((IAnnieSettingService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieSettingService.class), IAnnieSettingService.class, "com.byted.broadcast.lite")).a(context2, jsonObject);
            saveLiveSP(context2, jsonObject);
            final SharedPreferences sharedPreferences = context2.getSharedPreferences("ttlive_open_sdk_shared_pref_cache", 0);
            if (sharedPreferences != null) {
                Observable.fromCallable(new Callable() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$scuKbkHsewJ0oWcNGsm2DDuO6zE
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Boolean saveTTLiveSdkSp;
                        saveTTLiveSdkSp = TTOpenLiveSettingUtil.saveTTLiveSdkSp((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite"), jsonObject);
                        return saveTTLiveSdkSp;
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$AIOO4rkVe7t12H-FVHuEHPTqBbM
                    public final void accept(Object obj) {
                        TTOpenLiveSettingUtil.notifyUpdateObserve((Boolean) obj);
                    }
                });
            }
        }
    }

    private static void saveLiveSP(Context context, final JsonObject jsonObject) {
        final SharedPreferences sharedPreferences = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_open_sdk_shared_pref_cache", 0);
        if (Looper.myLooper() != Looper.getMainLooper() && !isAsyncSettingEnable()) {
            notifyUpdateObserve(saveTTLiveSdkSp(sharedPreferences, jsonObject));
        } else if (sharedPreferences != null) {
            Observable.fromCallable(new Callable() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$1h3y758mzIwndvOHJhgXbDRWqZM
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean saveTTLiveSdkSp;
                    saveTTLiveSdkSp = TTOpenLiveSettingUtil.saveTTLiveSdkSp((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite"), jsonObject);
                    return saveTTLiveSdkSp;
                }
            }).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$HBIPLEwqPnqrp4P6im8pHoroyrw
                public final void accept(Object obj) {
                    TTOpenLiveSettingUtil.notifyUpdateObserve((Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean saveTTLiveSdkSp(SharedPreferences sharedPreferences, JsonObject jsonObject) {
        SharedPreferences.Editor edit = ((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite")).edit();
        edit.putString("key_ttlive_open_sdk_setting", jsonObject.toString());
        copySetingToOuter(edit, jsonObject);
        return Boolean.valueOf(edit.commit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyUpdateObserve(Boolean bool) {
        update.onNext(bool);
    }

    private static void settingDataAdapter(JsonObject jsonObject) {
        if (jsonObject.get(settingExtraKey) == null) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(settingVersion, "v2");
            jsonObject2.addProperty(settingMode, "full");
            jsonObject.add(settingExtraKey, jsonObject2);
        }
    }

    private static void updateSettingsV2(Context context, final JsonObject jsonObject, final JsonObject jsonObject2) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Looper.myLooper() == Looper.getMainLooper() || isAsyncSettingEnable()) {
            Observable.fromCallable(new Callable() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$iIKcWY-xSrAFNbUZUxJR6ETq6oQ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    JsonObject settingObj;
                    settingObj = TTOpenLiveSettingUtil.getSettingObj(jsonObject, jsonObject2);
                    return settingObj;
                }
            }).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$PIj2xOq0H4iLr9h60YVO0aAU_yM
                public final void accept(Object obj) {
                    TTOpenLiveSettingUtil.lambda$updateSettingsV2$5(context2, jsonObject, (JsonObject) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$ranG76f6VSQPlJrfjMA0fA1N6yY
                public final void accept(Object obj) {
                    TTOpenLiveSettingUtil.lambda$updateSettingsV2$6((Throwable) obj);
                }
            });
            return;
        }
        try {
            ((IAnnieSettingService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieSettingService.class), IAnnieSettingService.class, "com.byted.broadcast.lite")).a(context2, getSettingObj(jsonObject, jsonObject2));
            saveLiveSP(context2, jsonObject);
        } catch (Exception e) {
            l.b("update_annie_failed", e);
            SettingV2Monitor.a(1, "incr", "clod", 0L, 0, 0, "update数据" + e.getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$updateSettingsV2$5(Context context, JsonObject jsonObject, JsonObject jsonObject2) throws Exception {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ((IAnnieSettingService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieSettingService.class), IAnnieSettingService.class, "com.byted.broadcast.lite")).a(context2, jsonObject2);
        saveLiveSP(context2, jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$updateSettingsV2$6(Throwable th) throws Exception {
        l.b("update_annie_failed", th);
        SettingV2Monitor.a(1, "incr", "clod", 0L, 0, 0, "update数据" + th.getCause());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JsonObject getSettingObj(JsonObject jsonObject, JsonObject jsonObject2) {
        SettingTracer.a("update setting v2 from cold launch");
        SettingTracer.a("update setting v2, result: " + SettingIncStrategy.f3547a.a(SettingIncStrategy.a.COLD_LAUNCH, jsonObject, jsonObject2) + " thread = " + Thread.currentThread().getId());
        SettingVersionUtils.a(jsonObject2);
        SettingTracer.a("update annie setting");
        return (JsonObject) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(GsonHelper.get().toJson(SettingIncStrategy.f3547a.a().a()), JsonObject.class), JsonObject.class, "com.byted.broadcast.lite");
    }

    public static void updateABSettings(Context context, final JsonObject jsonObject) {
        final SharedPreferences sharedPreferences;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (isAsyncSettingEnable() || context2 == null || jsonObject == null || (sharedPreferences = context2.getSharedPreferences("ttlive_open_sdk_shared_pref_cache", 0)) == null) {
            return;
        }
        Observable.fromCallable(new Callable() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$VFduJbUAMtGoK8Hbo7H2B0fv2Hw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TTOpenLiveSettingUtil.lambda$updateABSettings$7(sharedPreferences, jsonObject);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.base.sp.-$$Lambda$TTOpenLiveSettingUtil$qPgpZtaf_XZzgbmxF_gFo0qoQOo
            public final void accept(Object obj) {
                TTOpenLiveSettingUtil.updateAB.onNext((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$updateABSettings$7(SharedPreferences sharedPreferences, JsonObject jsonObject) throws Exception {
        SharedPreferences.Editor edit = ((SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite")).edit();
        edit.putString("key_ttlive_open_sdk_ab_setting", jsonObject.toString());
        return Boolean.valueOf(edit.commit());
    }

    @Deprecated
    public static void updateAppSettings(JSONObject jSONObject) {
        TTHostSettingCache.f3594a.a("TT_APP_SETTING", jSONObject);
    }

    private static void copySetingToOuter(SharedPreferences.Editor editor, JsonObject jsonObject) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 == null || jsonObject == null || jsonObject.get("live_fresco_config_key") == null) {
            return;
        }
        editor2.putString("live_fresco_config_key", jsonObject.get("live_fresco_config_key").toString());
    }
}
