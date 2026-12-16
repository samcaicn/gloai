package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LinkerReplyContent {

    @SerializedName("biz_join_channel")
    public boolean bizJoinChannel;

    @SerializedName("from_user_linkmic_info")
    public LinkmicInfo fromLinkmicInfo;

    @SerializedName(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ID)
    public long fromRoomId;

    @SerializedName("from_open_id")
    public String fromUserId;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("linker_setting")
    public LinkerSetting linkerSetting;

    @SerializedName("reply_status")
    public int replyStatus;

    @SerializedName("to_user_linkmic_info")
    public LinkmicInfo toLinkmicInfo;

    @SerializedName("to_open_id")
    public String toUserId;
}
