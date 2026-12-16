package com.bytedance.geckox.settings.model;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SettingsLocal {

    @SerializedName("access_keys_md5")
    private String accessKeysMd5;

    @SerializedName(Api.KEY_APP_VERSION)
    private String appVersion;

    @SerializedName("env")
    private String env;

    public SettingsLocal(String str, String str2) {
        this.env = str;
        this.appVersion = str2;
    }

    public SettingsLocal(String str, String str2, String str3) {
        this.env = str;
        this.appVersion = str2;
        this.accessKeysMd5 = str3;
    }

    public String getEnv() {
        return this.env;
    }

    public void setEnv(String str) {
        this.env = str;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public String getAccessKeysMd5() {
        return this.accessKeysMd5;
    }

    public void setAccessKeysMd5(String str) {
        this.accessKeysMd5 = str;
    }
}
