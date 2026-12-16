package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RoomLinkInfo {

    @SerializedName("anchors")
    public List<User> anchors;

    @SerializedName("battle_mode")
    public BattleMode battleMode;

    @SerializedName("battle_scores")
    public List<BattleScorePairInRoom> battleScorePairList;

    @SerializedName("battle_settings")
    public BattleSettingInRoom battleSetting;

    @SerializedName("battle_task")
    public BattleTask battleTask;

    @SerializedName("user_infos")
    public Map<String, BattleUserInfo> battleUserInfoMap;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("channel_info")
    public ChannelInfoInRoom channelInfo;

    @SerializedName("rival_anchor_open_id")
    public String guestId;

    @SerializedName("multiple_matches")
    public BattleOperationalPlay multipleMatches;

    @SerializedName("battle_armies")
    public List<MvpListInfo> mvpListInfoList;

    @SerializedName("skin_type")
    public int skinType;

    @SerializedName("team_task")
    public TeamTask teamTask;

    @SerializedName("team_task_json")
    public String teamTaskJson;
}
