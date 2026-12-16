package com.bytedance.android.livesdk.rank;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RankEntranceResponse {

    @SerializedName("hour_enter_info")
    public RankEntranceInfo entranceData;

    public RankEntranceInfo getEntranceData() {
        return this.entranceData;
    }

    public void setEntranceData(RankEntranceInfo rankEntranceInfo) {
        this.entranceData = rankEntranceInfo;
    }
}
