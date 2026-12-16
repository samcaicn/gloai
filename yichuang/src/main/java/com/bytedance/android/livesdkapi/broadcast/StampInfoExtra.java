package com.bytedance.android.livesdkapi.broadcast;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StampInfoExtra {

    @SerializedName("review_status")
    public int review_status = 0;

    @SerializedName("customized_cover_uri")
    public String customized_cover_uri = "";

    @SerializedName("customized_cover")
    public ImageModel customized_cover = null;

    @SerializedName("can_modify_cover")
    public boolean can_modify_cover = true;

    @SerializedName("from_review")
    public boolean from_review = false;
}
