package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: LuckyBoxRushResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ae {

    @SerializedName("succeed")
    public boolean a;

    @SerializedName("expired")
    public boolean b;

    @SerializedName("image")
    public ImageModel c;

    @SerializedName("text")
    public String d;

    @SerializedName("diamond_count")
    public int e;

    @SerializedName("cash_count")
    public int f;

    @SerializedName("box_type")
    public int g;

    @SerializedName("gift_id")
    public long h;

    @SerializedName("gift_name")
    public String i;

    @SerializedName("gift_guide")
    public a j;

    /* compiled from: LuckyBoxRushResult.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("gift_id")
        public long a;

        @SerializedName("prop_def_id")
        public long b;

        @SerializedName("gift_count")
        public long c;

        @SerializedName("gift_image")
        public ImageModel d;

        @SerializedName("gift_name")
        String e;

        @SerializedName("coin_animation")
        public ImageModel f;
    }
}
