package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.feed.constant.OpenFeedConstantKt;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OfficialChannelInfo {

    @SerializedName("backup_room_id")
    public long backupRoomId;

    @SerializedName("host_can_accept_gift")
    public boolean canAcceptGift;

    @SerializedName("channel_intro")
    public String channelIntroduction;

    @SerializedName(OpenFeedConstantKt.KEY_CHANNEL_NAME)
    public String channelName;

    @SerializedName("channel_user")
    public User channelUser;

    @SerializedName("delay_enter_time")
    public Map<Long, Long> delayEnterTime;

    @SerializedName("end_timestamp")
    public long endTimeStamp;

    @SerializedName("forbidden_before_end")
    public long forbiddenBeforeEnd;

    @SerializedName("host_permission")
    public boolean hasHostPermission;

    @SerializedName("host_open_ids")
    public List<String> hostUids;

    @SerializedName("living_user")
    public User livingUser;

    @SerializedName("max_enter_time")
    public long maxEnterTime;

    @SerializedName("max_next_time")
    public long maxNextTime;
}
