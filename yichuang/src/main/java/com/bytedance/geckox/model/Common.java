package com.bytedance.geckox.model;

import android.os.Build;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Common {

    @SerializedName(Api.KEY_AID)
    public long aid;

    @SerializedName("app_name")
    public String appName;

    @SerializedName(Api.KEY_APP_VERSION)
    public String appVersion;

    @SerializedName(Api.KEY_DEVICE_ID)
    public String deviceId;

    @SerializedName("region")
    public String region;

    @SerializedName("os")
    public int os = 0;

    @SerializedName("os_version")
    public String osVersion = Build.VERSION.SDK_INT + "";

    @SerializedName("device_model")
    public String deviceModel = Build.MODEL;

    @SerializedName("device_platform")
    public String devicePlatform = "android";

    @SerializedName(Api.KEY_SDK_VERSION)
    public String sdkVersion = "3.2.10";

    public Common(long j, String str, String str2, String str3) {
        this.aid = j;
        this.appVersion = str;
        this.deviceId = str2;
        this.region = str3;
    }
}
