package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SlideUpTipABV2Config {

    @SerializedName("live_room_guide_auto_dismiss_time")
    public int cancelTime;

    @SerializedName("live_room_guide_delay_time")
    public int delaySeconds;

    @SerializedName("live_room_guide_enable_click_dismiss")
    public boolean enableClickDismiss;

    @SerializedName("live_room_guide_show_count")
    public int maxTimes;
}
