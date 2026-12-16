package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TalkRoomInteractEmoji {

    @SerializedName("pass_image")
    public InteractEmojiAnim pathEmoji;

    @SerializedName("to_image")
    public InteractEmojiAnim receiverEmoji;

    @SerializedName("from_image")
    public InteractEmojiAnim senderEmoji;

    public boolean isValid() {
        InteractEmojiAnim interactEmojiAnim = this.pathEmoji;
        return interactEmojiAnim != null && interactEmojiAnim.isValid();
    }
}
