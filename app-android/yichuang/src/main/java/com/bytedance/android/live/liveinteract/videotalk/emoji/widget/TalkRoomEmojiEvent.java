package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomEmojiEvent;", "", "state", "", "emoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "interceptStopSound", "", "(ILcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;Z)V", "getEmoji", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "getInterceptStopSound", "()Z", "getState", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class TalkRoomEmojiEvent {
    private final TalkRoomDynamicEmoji emoji;
    private final boolean interceptStopSound;
    private final int state;

    public static /* synthetic */ TalkRoomEmojiEvent copy$default(TalkRoomEmojiEvent talkRoomEmojiEvent, int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = talkRoomEmojiEvent.state;
        }
        if ((i2 & 2) != 0) {
            talkRoomDynamicEmoji = talkRoomEmojiEvent.emoji;
        }
        if ((i2 & 4) != 0) {
            z = talkRoomEmojiEvent.interceptStopSound;
        }
        return talkRoomEmojiEvent.copy(i, talkRoomDynamicEmoji, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: component2, reason: from getter */
    public final TalkRoomDynamicEmoji getEmoji() {
        return this.emoji;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getInterceptStopSound() {
        return this.interceptStopSound;
    }

    public final TalkRoomEmojiEvent copy(int state, TalkRoomDynamicEmoji emoji, boolean interceptStopSound) {
        l.d(emoji, "emoji");
        return new TalkRoomEmojiEvent(state, emoji, interceptStopSound);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, TalkRoomEmojiEvent.class)) {
            return false;
        }
        TalkRoomEmojiEvent talkRoomEmojiEvent = (TalkRoomEmojiEvent) ZeusTransformUtils.preCheckCast(other, TalkRoomEmojiEvent.class, "com.byted.broadcast.lite");
        return this.state == talkRoomEmojiEvent.state && l.a(this.emoji, talkRoomEmojiEvent.emoji) && this.interceptStopSound == talkRoomEmojiEvent.interceptStopSound;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = this.state * 31;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = this.emoji;
        int hashCode = (i + (talkRoomDynamicEmoji != null ? talkRoomDynamicEmoji.hashCode() : 0)) * 31;
        boolean z = this.interceptStopSound;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return hashCode + i2;
    }

    public String toString() {
        return "TalkRoomEmojiEvent(state=" + this.state + ", emoji=" + this.emoji + ", interceptStopSound=" + this.interceptStopSound + ")";
    }

    public TalkRoomEmojiEvent(int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, boolean z) {
        l.d(talkRoomDynamicEmoji, "emoji");
        this.state = i;
        this.emoji = talkRoomDynamicEmoji;
        this.interceptStopSound = z;
    }

    public final int getState() {
        return this.state;
    }

    public final TalkRoomDynamicEmoji getEmoji() {
        return this.emoji;
    }

    public /* synthetic */ TalkRoomEmojiEvent(int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, boolean z, int i2, g gVar) {
        this(i, talkRoomDynamicEmoji, (i2 & 4) != 0 ? false : z);
    }

    public final boolean getInterceptStopSound() {
        return this.interceptStopSound;
    }
}
