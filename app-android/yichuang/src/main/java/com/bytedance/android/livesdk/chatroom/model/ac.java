package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: LuckyBoxResponse.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ac {

    @SerializedName("user")
    public User a;

    @SerializedName("box_id")
    public long b;

    @SerializedName("send_time")
    public long c;

    @SerializedName("delay_time")
    public int d;

    @SerializedName("box_type")
    public int e;

    @SerializedName(IHostAction.BUNDLE_TITLE)
    public String f;

    @SerializedName("diamond_count")
    public int g;

    @SerializedName("priority")
    public int h;

    @SerializedName("large")
    public boolean i;

    @SerializedName("description_list")
    public List<a> j;

    @SerializedName("background")
    public ImageModel k;

    @SerializedName("is_official")
    public boolean l;

    @SerializedName("display_duration")
    public long m;

    @SerializedName("box_status")
    public int n;

    @SerializedName("flat_duration")
    public int o;

    @SerializedName("unpack_type")
    public int p;

    @SerializedName("rush_condition")
    public int q;

    @SerializedName("business_type")
    public long r;

    @SerializedName("top_cover_image")
    public ImageModel s;

    @SerializedName("bottom_cover_image")
    public ImageModel t;

    @SerializedName("is_risky_owner")
    public boolean u;

    /* compiled from: LuckyBoxResponse.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("gift_id")
        public long a;

        @SerializedName("number")
        public long b;

        @SerializedName("image")
        public ImageModel c;

        @SerializedName("text")
        public String d;
    }
}
