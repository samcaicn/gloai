package com.bytedance.android.livesdk.gift.taskgift.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TaskGiftEvent {
    public static final int TYPE_FOLLOW = 4;
    public static final int TYPE_SHARE = 2;
    public static final int TYPE_WATCH = 1;

    @SerializedName("data")
    private String data;

    @SerializedName("subtitle")
    private String subtitle;

    @SerializedName("type")
    private int type;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }
}
