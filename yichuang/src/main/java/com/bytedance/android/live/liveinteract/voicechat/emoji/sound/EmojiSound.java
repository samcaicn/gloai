package com.bytedance.android.live.liveinteract.voicechat.emoji.sound;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EmojiSoundManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u000fJ\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/emoji/sound/EmojiSound;", "", IHostAction.BUNDLE_URL, "", "emoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "(Ljava/lang/String;Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;)V", "getEmoji", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isInteractEmoji", "toString", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.a.b.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class EmojiSound {

    /* renamed from: a, reason: from toString */
    private final String url;

    /* renamed from: b, reason: from toString */
    private final TalkRoomDynamicEmoji emoji;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, EmojiSound.class)) {
            return false;
        }
        EmojiSound emojiSound = (EmojiSound) ZeusTransformUtils.preCheckCast(other, EmojiSound.class, "com.byted.broadcast.lite");
        return l.a(this.url, emojiSound.url) && l.a(this.emoji, emojiSound.emoji);
    }

    public int hashCode() {
        String str = this.url;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = this.emoji;
        return hashCode + (talkRoomDynamicEmoji != null ? talkRoomDynamicEmoji.hashCode() : 0);
    }

    public String toString() {
        return "EmojiSound(url=" + this.url + ", emoji=" + this.emoji + ")";
    }

    public EmojiSound(String str, TalkRoomDynamicEmoji talkRoomDynamicEmoji) {
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(talkRoomDynamicEmoji, "emoji");
        this.url = str;
        this.emoji = talkRoomDynamicEmoji;
    }

    /* renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: c, reason: from getter */
    public final TalkRoomDynamicEmoji getEmoji() {
        return this.emoji;
    }

    public final boolean a() {
        return this.emoji.isInteractEmoji();
    }
}
