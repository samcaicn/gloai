package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveRankOptimizeConfig {

    @SerializedName("hour_rank")
    public int hourRank;

    @SerializedName("rank_optimize_enable")
    public int rankOptimizeEnable;

    @SerializedName("show_entrance_rank")
    public int showEntranceRank;

    public LiveRankOptimizeConfig(int i, int i2, int i3) {
        this.rankOptimizeEnable = 1;
        this.rankOptimizeEnable = i;
        this.hourRank = i2;
        this.showEntranceRank = i3;
    }

    public LiveRankOptimizeConfig() {
        this.rankOptimizeEnable = 1;
    }
}
