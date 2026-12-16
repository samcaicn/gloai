package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.BattleOperationalPlay;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.BattleTask;
import com.bytedance.android.livesdkapi.depend.model.live.BattleUserInfo;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: LinkMicBattleMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class br extends i {

    @SerializedName("battle_settings")
    public BattleSetting a;

    @SerializedName("battle_mode")
    public BattleMode b;

    @SerializedName("battle_task")
    public BattleTask c;

    @SerializedName("skin_type")
    public int d;

    @SerializedName("user_infos")
    public Map<String, BattleUserInfo> e;

    @SerializedName("operational_play")
    public BattleOperationalPlay f;

    public br() {
        this.type = MessageType.LINK_MIC_BATTLE;
    }
}
