package com.bytedance.android.livesdk.gift.platform.airdropgift;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;

/* compiled from: AirdropGiftConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public long a;
    public long b;
    public long c;
    public boolean d = false;
    public long e;

    @SerializedName("bottom_send_tip")
    public String f;

    @SerializedName("play_kind_name")
    public String g;

    @SerializedName("play_kind_no_need_authorize")
    public String h;

    @SerializedName("enable_popup_tip")
    public String i;

    @SerializedName("disable_popup_tip")
    public String j;

    @SerializedName("toolbar_icon_enable")
    public String k;

    @SerializedName("toolbar_icon_disable")
    public String l;

    @SerializedName("rule_url_douyin")
    public String m;

    @SerializedName("rule_url_hotsoon")
    public String n;

    public boolean a() {
        String str = this.h;
        return str == null || !str.equals(IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
    }

    public String b() {
        return this.m;
    }
}
