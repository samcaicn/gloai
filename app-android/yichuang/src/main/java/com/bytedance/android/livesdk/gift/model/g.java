package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* compiled from: GiftResultData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {

    @SerializedName("display_text")
    public Text a;

    @SerializedName("describe")
    public String b;

    @SerializedName("gift_id")
    public long c;

    @SerializedName("group_count")
    public int d;

    @SerializedName("repeat_count")
    public int e;

    @SerializedName("combo_count")
    public int f;

    @SerializedName("msg_id")
    public long g;

    @SerializedName("tray_display_text")
    public Text h;

    @SerializedName("gift_banner")
    public GiftBanner i;
    public GiftTip j;

    @SerializedName("gift_extra")
    public GiftExtraInfo k;
}
