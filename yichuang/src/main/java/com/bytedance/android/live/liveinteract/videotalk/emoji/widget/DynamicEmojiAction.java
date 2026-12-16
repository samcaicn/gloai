package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "", "()V", "End", "Random", "Reset", "Show", "ShowRandomResult", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Show;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Random;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$ShowRandomResult;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$End;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Reset;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class DynamicEmojiAction {

    /* compiled from: DynamicEmojiStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Show;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "message", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getMessage", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Show extends DynamicEmojiAction {
        private final DynamicEmojiCoreInfo message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Show(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            l.d(dynamicEmojiCoreInfo, "message");
            this.message = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getMessage() {
            return this.message;
        }
    }

    private DynamicEmojiAction() {
    }

    public /* synthetic */ DynamicEmojiAction(g gVar) {
        this();
    }

    /* compiled from: DynamicEmojiStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Random;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "message", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getMessage", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Random extends DynamicEmojiAction {
        private final DynamicEmojiCoreInfo message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Random(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            l.d(dynamicEmojiCoreInfo, "message");
            this.message = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getMessage() {
            return this.message;
        }
    }

    /* compiled from: DynamicEmojiStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$ShowRandomResult;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "message", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getMessage", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class ShowRandomResult extends DynamicEmojiAction {
        private final DynamicEmojiCoreInfo message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowRandomResult(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            l.d(dynamicEmojiCoreInfo, "message");
            this.message = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getMessage() {
            return this.message;
        }
    }

    /* compiled from: DynamicEmojiStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$End;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "message", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;)V", "getMessage", "()Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class End extends DynamicEmojiAction {
        private final DynamicEmojiCoreInfo message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public End(DynamicEmojiCoreInfo dynamicEmojiCoreInfo) {
            super(null);
            l.d(dynamicEmojiCoreInfo, "message");
            this.message = dynamicEmojiCoreInfo;
        }

        public final DynamicEmojiCoreInfo getMessage() {
            return this.message;
        }
    }

    /* compiled from: DynamicEmojiStateMachine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction$Reset;", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "()V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Reset extends DynamicEmojiAction {
        public Reset() {
            super(null);
        }
    }
}
