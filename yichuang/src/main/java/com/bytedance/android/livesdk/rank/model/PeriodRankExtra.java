package com.bytedance.android.livesdk.rank.model;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PeriodRankExtra extends Extra {

    @SerializedName("gap_description")
    public String gapDescription;

    @SerializedName("self_info")
    public User mUser;

    @SerializedName("self_rank")
    public int selfRank;

    @SerializedName("self_score")
    public long selfScore;
}
