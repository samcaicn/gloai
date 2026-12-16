package com.bytedance.android.livesdk.message.model;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;

/* compiled from: LinkMicDynamicEmojiMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class by extends i {

    @SerializedName("from_user")
    public User a;

    @SerializedName("to_user")
    public User b;

    @SerializedName("emoji")
    public TalkRoomDynamicEmoji c;

    @SerializedName("emoji_image_result")
    public ImageModel d;

    public boolean canText() {
        return true;
    }

    public by() {
        this.type = MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE;
    }

    public boolean a() {
        User user;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji;
        User user2 = this.a;
        return (user2 == null || TextUtils.isEmpty(user2.getId()) || (user = this.b) == null || TextUtils.isEmpty(user.getId()) || (talkRoomDynamicEmoji = this.c) == null || !talkRoomDynamicEmoji.isInteractEmoji()) ? false : true;
    }

    public boolean b() {
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = this.c;
        return talkRoomDynamicEmoji != null && talkRoomDynamicEmoji.isSoundEmoji();
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
