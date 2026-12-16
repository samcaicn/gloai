package com.bytedance.geckox.settings;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.gson.GsonUtil;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.geckox.settings.model.SettingsLocal;
import com.bytedance.geckox.utils.SPManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GlobalSettingsStoreManager {
    public static final String GECKO_SETTINGS = "gecko_settings";
    public static final String GECKO_SETTINGS_LOCAL = "gecko_settings_local";

    public void putSettings(Context context, GlobalConfigSettings globalConfigSettings) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "settings cache stored");
        if (globalConfigSettings == null) {
            return;
        }
        SPManager.inst().putString(context2, GECKO_SETTINGS, GsonUtil.inst().gson().toJson(globalConfigSettings));
    }

    public static void putSettingsLocal(Context context, SettingsLocal settingsLocal) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "settings local cache stored", settingsLocal);
        if (settingsLocal == null) {
            return;
        }
        SPManager.inst().putString(context2, GECKO_SETTINGS_LOCAL, GsonUtil.inst().gson().toJson(settingsLocal));
    }

    public GlobalConfigSettings getSettings(Context context) {
        String string = SPManager.inst().getString((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), GECKO_SETTINGS, null);
        if (string == null) {
            return null;
        }
        try {
            return (GlobalConfigSettings) ZeusTransformUtils.preCheckCast(GsonUtil.inst().gson().fromJson(string, GlobalConfigSettings.class), GlobalConfigSettings.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return null;
        }
    }

    public static SettingsLocal getSettingsLocal(Context context) {
        String string = SPManager.inst().getString((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), GECKO_SETTINGS_LOCAL, null);
        if (string == null) {
            return null;
        }
        try {
            return (SettingsLocal) ZeusTransformUtils.preCheckCast(GsonUtil.inst().gson().fromJson(string, SettingsLocal.class), SettingsLocal.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return null;
        }
    }

    public void deleteSettings(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "settings cache deleted");
        SPManager.inst().delete(context2, GECKO_SETTINGS);
    }
}
