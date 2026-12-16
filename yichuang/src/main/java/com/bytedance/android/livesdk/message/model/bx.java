package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.TeamTask;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicBattleTeamTaskMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class bx extends i {

    @SerializedName("team_task")
    public TeamTask a;

    @SerializedName("team_task_json")
    public String b;

    public bx() {
        this.type = MessageType.LINK_MIC_BATTLE_TEAM_TASK;
    }
}
