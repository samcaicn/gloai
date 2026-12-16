package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent;", "", "()V", "EmojiOnEndEvent", "EmojiOnRandomResultEvent", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent$EmojiOnRandomResultEvent;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent$EmojiOnEndEvent;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class EmojiAnimEvent {
    private EmojiAnimEvent() {
    }

    public /* synthetic */ EmojiAnimEvent(g gVar) {
        this();
    }

    /* compiled from: DynamicEmojiView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent$EmojiOnRandomResultEvent;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent;", "coreInfo", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getCoreInfo", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class EmojiOnRandomResultEvent extends EmojiAnimEvent {
        private final DynamicEmojiCoreInfo coreInfo;

        public static /* synthetic */ EmojiOnRandomResultEvent copy$default(EmojiOnRandomResultEvent emojiOnRandomResultEvent, DynamicEmojiCoreInfo dynamicEmojiCoreInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                dynamicEmojiCoreInfo = emojiOnRandomResultEvent.coreInfo;
            }
            return emojiOnRandomResultEvent.copy(dynamicEmojiCoreInfo);
        }

        /* renamed from: component1, reason: from getter */
        public final DynamicEmojiCoreInfo getCoreInfo() {
            return this.coreInfo;
        }

        public final EmojiOnRandomResultEvent copy(DynamicEmojiCoreInfo coreInfo) {
            return new EmojiOnRandomResultEvent(coreInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, EmojiOnRandomResultEvent.class)) {
                return l.a(this.coreInfo, ((EmojiOnRandomResultEvent) ZeusTransformUtils.preCheckCast(other, EmojiOnRandomResultEvent.class, "com.byted.broadcast.lite")).coreInfo);
            }
            return false;
        }

        public int hashCode() {
            DynamicEmojiCoreInfo dynamicEmojiCoreInfo = this.coreInfo;
            if (dynamicEmojiCoreInfo != null) {
                return dynamicEmojiCoreInfo.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "EmojiOnRandomResultEvent(coreInfo=" + this.coreInfo + ")";
        }

        public EmojiOnRandomResultEvent(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            this.coreInfo = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getCoreInfo() {
            return this.coreInfo;
        }
    }

    /* compiled from: DynamicEmojiView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent$EmojiOnEndEvent;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/EmojiAnimEvent;", "coreInfo", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getCoreInfo", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class EmojiOnEndEvent extends EmojiAnimEvent {
        private final DynamicEmojiCoreInfo coreInfo;

        public static /* synthetic */ EmojiOnEndEvent copy$default(EmojiOnEndEvent emojiOnEndEvent, DynamicEmojiCoreInfo dynamicEmojiCoreInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                dynamicEmojiCoreInfo = emojiOnEndEvent.coreInfo;
            }
            return emojiOnEndEvent.copy(dynamicEmojiCoreInfo);
        }

        /* renamed from: component1, reason: from getter */
        public final DynamicEmojiCoreInfo getCoreInfo() {
            return this.coreInfo;
        }

        public final EmojiOnEndEvent copy(DynamicEmojiCoreInfo coreInfo) {
            return new EmojiOnEndEvent(coreInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, EmojiOnEndEvent.class)) {
                return l.a(this.coreInfo, ((EmojiOnEndEvent) ZeusTransformUtils.preCheckCast(other, EmojiOnEndEvent.class, "com.byted.broadcast.lite")).coreInfo);
            }
            return false;
        }

        public int hashCode() {
            DynamicEmojiCoreInfo dynamicEmojiCoreInfo = this.coreInfo;
            if (dynamicEmojiCoreInfo != null) {
                return dynamicEmojiCoreInfo.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "EmojiOnEndEvent(coreInfo=" + this.coreInfo + ")";
        }

        public EmojiOnEndEvent(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            this.coreInfo = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getCoreInfo() {
            return this.coreInfo;
        }
    }
}
