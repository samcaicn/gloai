package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.BattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePairInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.ChannelInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleStatsMeta {

    @SerializedName("anchors")
    public List<User> anchors;

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("battle_mode")
    public BattleMode battleMode;

    @SerializedName("battle_scores")
    public List<BattleScorePairInRoom> battleScorePairList;

    @SerializedName("battle_settings")
    public BattleSetting battleSetting;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("channel_info")
    public ChannelInfo channelInfo;

    @SerializedName("loser_open_id")
    public String loserId;

    @SerializedName("battle_armies")
    public List<BattleArmy> mvpListInfoList;
}
