package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleLinkerInviteMessageExtra {

    @SerializedName(Api.KEY_DURATION)
    public int duration;

    @SerializedName("extra")
    public InviterRivalExtra extra;

    @SerializedName("invite_room")
    public Room inviteRoom;

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName(ILiveRoomPlayFragment.EXTRA_LOG_MATCH_TYPE)
    public int matchType;

    @SerializedName("preview_live_stream")
    public boolean previewLiveStream;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("room_tags")
    public List<BattleRivalTag> roomTags;

    @SerializedName("scene")
    public int scene;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("tags")
    public List<BattleRivalTag> tagList;

    @SerializedName("theme")
    public String theme;

    @SerializedName("tips")
    public String tips;

    @SerializedName("user_tags")
    public List<BattleRivalTag> userTags;
}
