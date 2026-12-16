package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TalkRoomEmojiListResponse {

    @SerializedName("emoji")
    public List<TalkRoomDynamicEmoji> emojiList;

    @SerializedName("time_control_text")
    public String sendLimitDesc;

    @SerializedName("millisecond_level_time_control")
    public long sendLimitTime;
}
