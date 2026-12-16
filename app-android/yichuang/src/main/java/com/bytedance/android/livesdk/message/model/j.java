package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePairInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleStarActivityGradeChange;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* compiled from: BattleFinishResultInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class j {

    @SerializedName("battle_settings")
    public BattleSetting a;

    @SerializedName("battle_scores")
    public List<BattleScorePairInRoom> b;

    @SerializedName("grade_changes")
    public Map<String, BattleStarActivityGradeChange> c;

    @SerializedName("operational_play")
    public BattleOperationalPlay d;

    @SerializedName("end_reason")
    public int e;

    @SerializedName("cut_short_prompt")
    public String f;

    @SerializedName("cut_short_toast")
    public String g;

    @SerializedName("cut_short_win")
    public boolean h;

    @SerializedName("user_infos")
    public Map<String, BattleUserInfo> i;
}
