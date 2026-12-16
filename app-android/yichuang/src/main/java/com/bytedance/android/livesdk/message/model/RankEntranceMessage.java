package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RankEntranceMessage extends i {

    @SerializedName("hour_enter_info")
    public RankEntranceInfo rankEntranceInfo;

    public RankEntranceMessage() {
        setType(MessageType.RANK_ENTRANCE);
    }

    public RankEntranceInfo getRankEntranceInfo() {
        return this.rankEntranceInfo;
    }

    public void setRankEntranceInfo(RankEntranceInfo rankEntranceInfo) {
        this.rankEntranceInfo = rankEntranceInfo;
    }
}
