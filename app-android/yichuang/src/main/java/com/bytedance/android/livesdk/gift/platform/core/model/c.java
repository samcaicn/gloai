package com.bytedance.android.livesdk.gift.platform.core.model;

import com.bytedance.android.livesdk.gift.model.DoodleTemplate;
import com.bytedance.android.livesdk.gift.model.GiftPage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: GiftListResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {

    @SerializedName("gifts")
    public List<com.bytedance.android.livesdk.gift.model.c> a;

    @SerializedName("gifts_info")
    public d b;

    @SerializedName("pages")
    public List<GiftPage> c;

    @SerializedName("doodle_templates")
    public List<DoodleTemplate> d;

    public List<com.bytedance.android.livesdk.gift.model.c> a() {
        return this.a;
    }

    public d b() {
        return this.b;
    }

    public List<GiftPage> c() {
        return this.c;
    }

    public List<DoodleTemplate> d() {
        return this.d;
    }
}
