package com.bytedance.android.livesdk.message.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RankInfo {

    @SerializedName("rank")
    int rank;

    @SerializedName("rank_type")
    int rankType;

    public int getRank() {
        return this.rank;
    }

    public int getRankType() {
        return this.rankType;
    }

    public String toString() {
        return "RankInfo{rankType=" + this.rankType + ", rank=" + this.rank + '}';
    }
}
