package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleUserInfo {

    @SerializedName("consecutive_record")
    public BattleConsecutiveRecordInfo battleConsecutiveRecordInfo;

    @SerializedName("grade")
    public BattleStarActivityGrade grade;

    @SerializedName("grade_change")
    public BattleStarActivityGradeChange gradeChange;

    @SerializedName("pk_result")
    public int pkResult;

    @SerializedName("pk_role")
    public int pkRole;

    @SerializedName("tags")
    public List<BattleRivalTag> tagList;

    @SerializedName("team_coach_score")
    public String teamCoachScore;

    @SerializedName("user")
    public BaseUserInfo userInfo;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum PKResult {
        PKUnCompute,
        PKVictory,
        PKFail,
        PKTie;

        public static PKResult valueOf(String str) {
            return (PKResult) ZeusTransformUtils.preCheckCast(Enum.valueOf(PKResult.class, str), PKResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
