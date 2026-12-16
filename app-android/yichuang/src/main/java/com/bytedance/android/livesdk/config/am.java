package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* compiled from: LivePkInviteConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class am {

    @SerializedName("live_pk_disable_frequency_control")
    public boolean a = true;

    @SerializedName("start_limit_interval")
    public int b = 1000;

    @SerializedName("initiative_end_times_limit")
    public int c = 100;

    @SerializedName("end_limit_interval")
    public int d = 60000;

    @SerializedName("continuous_refused_limit_interval")
    public int e = 300000;

    @SerializedName("refused_times_limit")
    public int f = 10;

    @SerializedName("rufused_limit_interval")
    public int g = 60000;
}
