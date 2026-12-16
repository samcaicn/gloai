package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerInviteContent {

    @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ID)
    public long fromRoomId;

    @SerializedName("from_open_id")
    public String fromUserId;

    @SerializedName("rtc_join_channel")
    public boolean rtcJoinChannel;

    @SerializedName("rtc_push_stream")
    public boolean rtcPushStream;

    @SerializedName("sec_from_user_id")
    public String secFromUserId;

    @SerializedName("to_linkmic_id_str")
    public String toLinkmicIdStr;

    @SerializedName("to_rtc_ext_info")
    public String toRtcExtInfo;

    @SerializedName("vendor")
    public int vendor;
}
