package com.bytedance.geckox.settings.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.model.Common;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SettingsRequestBody {

    @SerializedName("common")
    private Common common;

    @SerializedName("custom")
    private Map<String, Map<String, Object>> custom;

    @SerializedName("settings")
    private Settings settings;

    public void setCommon(Common common) {
        this.common = common;
    }

    public void setSettings(Settings settings) {
        this.settings = settings;
    }

    public Common getCommon() {
        return this.common;
    }

    public Settings getSettings() {
        return this.settings;
    }

    public Map<String, Map<String, Object>> getCustom() {
        return this.custom;
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Settings {

        @SerializedName("env")
        private int env;

        @SerializedName("version")
        private int version;

        public Settings(int i, int i2) {
            this.version = i;
            this.env = i2;
        }

        public int getVersion() {
            return this.version;
        }

        public int getEnv() {
            return this.env;
        }
    }
}
