package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* compiled from: LiveVoteConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class au {

    @SerializedName("gift_vote_enabled")
    public int a;

    @SerializedName("gift_vote_anchor_create")
    public String b;

    @SerializedName("gift_vote_detail_item")
    public String c;

    public static au a() {
        au auVar = new au();
        auVar.a = 1;
        auVar.b = "https://webcast.amemv.com/falcon/webcast_douyin/page/gift_pk/main/index.html?height=539&web_bg_color=ff161823";
        auVar.c = "https://webcast.amemv.com/falcon/webcast_douyin/page/gift_pk/details/index.html";
        return auVar;
    }
}
