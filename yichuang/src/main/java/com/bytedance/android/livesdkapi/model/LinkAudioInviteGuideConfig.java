package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkAudioInviteGuideConfig {

    @SerializedName("enabled")
    public int enabled;

    @SerializedName("threshold")
    public int threshold;

    public LinkAudioInviteGuideConfig(int i, int i2) {
        this.enabled = i;
        this.threshold = i2;
    }

    public LinkAudioInviteGuideConfig() {
        this.enabled = 1;
        this.threshold = 5;
    }
}
