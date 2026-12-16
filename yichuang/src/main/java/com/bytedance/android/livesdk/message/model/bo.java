package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LinkMicBattleFinishMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bo extends i {

    @SerializedName("battle_settings")
    public BattleSetting a;

    @SerializedName("grade_changes")
    public Map<String, BattleStarActivityGradeChange> b;

    @SerializedName("operational_play")
    public BattleOperationalPlay c;

    @SerializedName("end_reason")
    public int d;

    @SerializedName("cut_short_prompt")
    public String e;

    @SerializedName("cut_short_toast")
    public String f;

    @SerializedName("cut_short_win")
    public boolean g;

    @SerializedName("user_infos")
    public Map<String, BattleUserInfo> h;

    @SerializedName("kill_finish_type")
    public int i;

    public bo() {
        this.type = MessageType.LINK_MIC_BATTLE_FINISH;
    }

    /* compiled from: LinkMicBattleFinishMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        BattleEndReason_TimeUp,
        BattleEndReason_CutShort,
        BattleEndReason_ModeWin,
        BattleEndReason_StartPKGame,
        BattleEndReason_InBattleRestart,
        BattleEndReason_MultipleMatches3,
        BattleEndReason_SecKill;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: LinkMicBattleFinishMessage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        KillFinishUndefined,
        NormalKillFinish,
        TopKillFinish;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }
}
