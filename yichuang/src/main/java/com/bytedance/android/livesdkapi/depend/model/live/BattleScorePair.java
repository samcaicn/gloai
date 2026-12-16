package com.bytedance.android.livesdkapi.depend.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleScorePair {

    @SerializedName("battle_rank")
    public int battleRank;

    @SerializedName("grade")
    public BattleStarActivityGrade grade;

    @SerializedName("is_large_pk_score")
    public boolean isHugeRewardPk;

    @SerializedName("room_like_trigger")
    public boolean roomLikeTrigger;

    @SerializedName("score")
    public int score;

    @SerializedName("score_relative")
    public boolean scoreRelative;

    @SerializedName("score_relative_text")
    public String scoreRelativeText;

    @SerializedName("score_blur_text")
    public String scoreText;

    @SerializedName("open_id")
    public String userId;

    public String toString() {
        return "BattleScorePair{userId=" + this.userId + ", score=" + this.score + ", grade=" + this.grade + ", scoreRelative=" + this.scoreRelative + ", scoreRelativeText='" + this.scoreRelativeText + "', isHugeRewardPk=" + this.isHugeRewardPk + ", scoreText='" + this.scoreText + "', roomLikeTrigger=" + this.roomLikeTrigger + ", battleRank=" + this.battleRank + '}';
    }
}
