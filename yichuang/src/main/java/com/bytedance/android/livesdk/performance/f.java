package com.bytedance.android.livesdk.performance;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* compiled from: LiveDegradeThresholdSetting.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {

    @SerializedName("enable")
    public boolean a;

    @SerializedName("lintEnable")
    public boolean b;

    @SerializedName("enableLowPower")
    public boolean c;

    @SerializedName("recover_duration")
    public long d;

    @SerializedName("degrade_lev1")
    public a e;

    @SerializedName("degrade_lev2")
    public a f;

    /* compiled from: LiveDegradeThresholdSetting.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {

        @SerializedName(Api.KEY_DURATION)
        public long a;

        @SerializedName("operator")
        public int b;

        @SerializedName(IPerformanceManager.Stall.fps)
        public float c;

        @SerializedName("ui_stall_rate")
        public float d;

        @SerializedName("tempreture_android")
        public float e;
    }
}
