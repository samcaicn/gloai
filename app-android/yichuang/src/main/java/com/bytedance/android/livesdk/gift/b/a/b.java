package com.bytedance.android.livesdk.gift.b.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: GiftRelayInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {

    @SerializedName("detail_url")
    public String a;

    @SerializedName("rank_list_url")
    public String b;

    @SerializedName("gift_id")
    public long c;

    @SerializedName("rules")
    public List<a> d;

    @SerializedName("text")
    public String e;

    /* compiled from: GiftRelayInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("gap_desc")
        public String a;

        @SerializedName("group")
        public int b;

        @SerializedName("id")
        public int c;

        @SerializedName("image")
        public ImageModel d;

        @SerializedName("desc_icon")
        public ImageModel e;

        @SerializedName("gift_label_icon")
        public ImageModel f;
    }
}
