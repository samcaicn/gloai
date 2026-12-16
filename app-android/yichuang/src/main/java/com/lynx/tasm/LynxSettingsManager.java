package com.lynx.tasm;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxSettingsManager {
    private static final String SETTINGS_KEY = "settings";
    private static final String SETTINGS_TIME_KEY = "settings_time";
    private static final String SP_SETTINGS_KEY = "lynx_settings_manager_sp";
    private static final String TAG = "LynxSettingsManager";
    private static volatile LynxSettingsManager sInstance;
    private SharedPreferences mSP = null;
    private Integer mSettingsTime = 0;

    String getLynxVersion() {
        return "2.4.0-rc.2.5-bugfix";
    }

    public static LynxSettingsManager inst() {
        if (sInstance == null) {
            synchronized (LynxSettingsManager.class) {
                if (sInstance == null) {
                    sInstance = new LynxSettingsManager();
                }
            }
        }
        return sInstance;
    }

    private SharedPreferences initIfNot(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SharedPreferences sharedPreferences = this.mSP;
        return sharedPreferences != null ? sharedPreferences : context2.getSharedPreferences(SP_SETTINGS_KEY, 0);
    }

    public HashMap<String, Object> initSettings(Context context) {
        HashMap<String, Object> tryToLoadLocalCachedSettings;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            if (context2 != null) {
                this.mSP = initIfNot(context2);
            }
            tryToLoadLocalCachedSettings = tryToLoadLocalCachedSettings();
        }
        return tryToLoadLocalCachedSettings;
    }

    Integer getSettingsTime() {
        return this.mSettingsTime;
    }

    private HashMap<String, Object> tryToLoadLocalCachedSettings() {
        SharedPreferences sharedPreferences = this.mSP;
        if (sharedPreferences == null) {
            LLog.e(TAG, "please call initSettings first");
            return null;
        }
        if (!sharedPreferences.contains(SETTINGS_KEY)) {
            LLog.c(TAG, "Lynx load local cached settings: no cached.");
            return null;
        }
        String string = this.mSP.getString(SETTINGS_KEY, "");
        if (this.mSP.contains(SETTINGS_TIME_KEY)) {
            this.mSettingsTime = Integer.valueOf(this.mSP.getInt(SETTINGS_TIME_KEY, 0));
        } else {
            this.mSettingsTime = 0;
        }
        try {
            Gson gson = new Gson();
            JsonObject asJsonObject = ((JsonElement) ZeusTransformUtils.preCheckCast(gson.fromJson(string, JsonElement.class), JsonElement.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAsJsonObject();
            LLog.c(TAG, "Lynx load local cached settings success");
            return (HashMap) ZeusTransformUtils.preCheckCast(gson.fromJson((JsonElement) asJsonObject, HashMap.class), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            LLog.c(TAG, "Lynx load local cached settings exception " + th.toString());
            return null;
        }
    }

    public void setSettingsWithTime(String str, Integer num) {
        LLog.c(TAG, "Lynx setSettings " + str);
        try {
            Gson gson = new Gson();
            LynxEnv.e().a((HashMap<String, Object>) ZeusTransformUtils.preCheckCast(gson.fromJson((JsonElement) ((JsonElement) ZeusTransformUtils.preCheckCast(gson.fromJson(str, JsonElement.class), JsonElement.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAsJsonObject(), HashMap.class), HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Throwable th) {
            LLog.c(TAG, "Lynx set settings exception " + th.toString());
        }
        synchronized (this) {
            this.mSettingsTime = num;
            SharedPreferences sharedPreferences = this.mSP;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(SETTINGS_KEY, str).apply();
                this.mSP.edit().putInt(SETTINGS_TIME_KEY, this.mSettingsTime.intValue()).apply();
            }
        }
    }
}
