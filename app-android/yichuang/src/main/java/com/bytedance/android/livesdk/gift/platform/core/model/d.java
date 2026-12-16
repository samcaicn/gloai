package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.b.a.b;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: GiftsInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {

    @SerializedName("speedy_gift_id")
    public long a;

    @SerializedName("gift_group_infos")
    public List<b> b;

    @SerializedName("fansclub_gift_ids")
    public List<Long> c;

    @SerializedName("new_gift_id")
    public long d = -1;

    @SerializedName("gift_words")
    public String e;

    @SerializedName("free_cell_items")
    public List<b> f;

    @SerializedName("game_gift_items")
    public List<com.bytedance.android.livesdk.gift.model.b> g;

    @SerializedName("honor_gift_ids")
    public List<Long> h;

    @SerializedName("noble_gift_ids")
    public List<Long> i;

    @SerializedName("vip_gift_ids")
    public List<Long> j;

    @SerializedName("gift_entrance_icon")
    public ImageModel k;

    @SerializedName("gift_combo_infos")
    public List<a> l;

    public long a() {
        return this.a;
    }

    public List<b> b() {
        return this.b;
    }

    public List<Long> c() {
        return this.c;
    }
}
