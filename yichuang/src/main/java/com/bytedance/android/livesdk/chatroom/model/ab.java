package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;

/* compiled from: LiveRankConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ab {

    @SerializedName("region_enable")
    private boolean a;

    @SerializedName("hour_rank")
    private int b;

    @SerializedName("region_type")
    private int c;

    @SerializedName("reward_bubble_text")
    private String d;

    @SerializedName("reward_divider_text")
    private String e;

    @SerializedName("rank_list_bottom_button_text")
    private String f;

    @SerializedName("highlight_header_time")
    private long g;

    public ab() {
    }

    public ab(boolean z) {
        this.a = z;
    }
}
