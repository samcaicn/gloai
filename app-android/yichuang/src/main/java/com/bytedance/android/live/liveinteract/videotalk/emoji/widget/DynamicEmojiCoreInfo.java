package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "", "fromUser", "Lcom/bytedance/android/live/base/model/user/User;", "dynamicEmoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "randomEmojiImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "baseMessage", "Lcom/bytedance/android/livesdkapi/message/CommonMessageData;", "(Lcom/bytedance/android/live/base/model/user/User;Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;Lcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/livesdkapi/message/CommonMessageData;)V", "getBaseMessage", "()Lcom/bytedance/android/livesdkapi/message/CommonMessageData;", "getDynamicEmoji", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "getFromUser", "()Lcom/bytedance/android/live/base/model/user/User;", "getRandomEmojiImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiCoreInfo {
    private final CommonMessageData baseMessage;
    private final TalkRoomDynamicEmoji dynamicEmoji;
    private final User fromUser;
    private final ImageModel randomEmojiImage;

    public DynamicEmojiCoreInfo(User user, TalkRoomDynamicEmoji talkRoomDynamicEmoji, ImageModel imageModel, CommonMessageData commonMessageData) {
        l.d(user, "fromUser");
        l.d(talkRoomDynamicEmoji, "dynamicEmoji");
        l.d(imageModel, "randomEmojiImage");
        l.d(commonMessageData, "baseMessage");
        this.fromUser = user;
        this.dynamicEmoji = talkRoomDynamicEmoji;
        this.randomEmojiImage = imageModel;
        this.baseMessage = commonMessageData;
    }

    public final User getFromUser() {
        return this.fromUser;
    }

    public final TalkRoomDynamicEmoji getDynamicEmoji() {
        return this.dynamicEmoji;
    }

    public final ImageModel getRandomEmojiImage() {
        return this.randomEmojiImage;
    }

    public final CommonMessageData getBaseMessage() {
        return this.baseMessage;
    }
}
