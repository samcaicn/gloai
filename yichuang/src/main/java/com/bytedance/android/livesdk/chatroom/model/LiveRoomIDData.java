package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveRoomIDData {

    @SerializedName("room_id_str")
    public Map<String, String> roomIdStr;

    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    public Map<String, Long> roomIds;
}
