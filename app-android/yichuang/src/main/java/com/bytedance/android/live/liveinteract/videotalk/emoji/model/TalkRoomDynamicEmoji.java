package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseEmoji;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TalkRoomDynamicEmoji extends TalkRoomBaseEmoji {
    public static final int EMOJI_TYPE_INTERACT = 2;
    public static final int EMOJI_TYPE_SELF = 1;
    public static final int EMOJI_TYPE_UNKNOWN = 0;
    private static final long MIN_SHOW_DURATION = 1000;

    @SerializedName("emoji_dynamic_image")
    public ImageModel emojiDynamicImage;

    @SerializedName("emoji_id")
    public long emojiId;

    @SerializedName("emoji_image")
    public ImageModel emojiImage;

    @SerializedName("emoji_name")
    public String emojiName;

    @SerializedName("permission")
    public TalkRoomEmojiPermission emojiPermission;

    @SerializedName("emoji_sound")
    public String emojiSoundUrl;

    @SerializedName("interact_resource")
    public TalkRoomInteractEmoji interactEmoji;

    @SerializedName("is_random")
    public boolean isRandomEmoji;

    @SerializedName("animation_duration_ms")
    public long animationDuration = MIN_SHOW_DURATION;

    @SerializedName("emoji_result_duration_ms")
    public long emojiResultShowDuration = MIN_SHOW_DURATION;

    @SerializedName("type")
    public int emojiType = 0;

    public TalkRoomDynamicEmoji() {
        this.type = TalkRoomBaseEmoji.Type.NormalEmoji;
    }

    public long getDynamicAnimDuration() {
        long j = this.animationDuration;
        return j < MIN_SHOW_DURATION ? MIN_SHOW_DURATION : j;
    }

    public long getEmojiResultShowDuration() {
        long j = this.emojiResultShowDuration;
        return j < MIN_SHOW_DURATION ? MIN_SHOW_DURATION : j;
    }

    public boolean isInteractEmoji() {
        return this.emojiType == 2;
    }

    public boolean isSoundEmoji() {
        return !TextUtils.isEmpty(this.emojiSoundUrl);
    }
}
