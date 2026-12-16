package com.bytedance.falconx.statistic;

import android.os.Build;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Common {

    @SerializedName(Api.KEY_APP_VERSION)
    public String appVersion;

    @SerializedName(Api.KEY_DEVICE_ID)
    public String deviceId;

    @SerializedName("region")
    public String region;

    @SerializedName(Api.KEY_SDK_VERSION)
    public String sdkVersion = "2.0.3-alpha.46-support";

    @SerializedName("device_model")
    public String deviceModel = Build.MODEL;

    @SerializedName("os")
    public int os = 0;
}
