package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RankListAwardMessage extends i {
    public static final int FANS_RANK_LIST_AWARD = 100;

    @SerializedName("effect_open")
    boolean effectOpen;

    @SerializedName("asset_id")
    int giftAssetId;

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_type")
    int rankType;

    public RankListAwardMessage() {
        this.type = MessageType.DAILY_RANK_AWARD;
    }

    public int getGiftAssetId() {
        return this.giftAssetId;
    }

    public void setGiftAssetId(int i) {
        this.giftAssetId = i;
    }

    public boolean isEffectOpen() {
        return this.effectOpen;
    }

    public void setEffectOpen(boolean z) {
        this.effectOpen = z;
    }

    public int getRankType() {
        return this.rankType;
    }

    public void setRankType(int i) {
        this.rankType = i;
    }

    public String toString() {
        return "RankListAwardMessage{, giftAssetId=" + this.giftAssetId + ", effectOpen=" + this.effectOpen + ", rankType=" + this.rankType + '}';
    }
}
