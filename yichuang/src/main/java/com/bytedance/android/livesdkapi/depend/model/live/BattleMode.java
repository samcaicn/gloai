package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleMode {
    public static final int MODE_NORMAL = 0;
    public static final int MODE_STEAL_TOWER = 1;

    @SerializedName("mode")
    public int mode;

    @SerializedName("steal_tower_data")
    public StealTowerData stealTowerData;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class StealTowerData {

        @SerializedName("attacker_id")
        public String mAttackerId;

        @SerializedName("count")
        public int mCount;

        @SerializedName(Api.KEY_DURATION)
        public int mDuration;

        @SerializedName("finish_time")
        public long mFinishTime;

        @SerializedName("win")
        public int mIsAttackerWon;

        @SerializedName("finish")
        public boolean mIsFinished;

        @SerializedName("open_score")
        public int mOpenScore;

        @SerializedName("start_time")
        public long mStartTime;

        @SerializedName("target_score")
        public int mTargetScore;

        @SerializedName("trigger_time")
        public int mTriggerTime;
    }
}
