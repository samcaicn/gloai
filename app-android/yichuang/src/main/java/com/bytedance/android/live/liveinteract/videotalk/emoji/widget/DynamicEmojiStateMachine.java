package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiAction;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiState;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DynamicEmojiStateMachine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0005\u001a\u00020\u0004J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\u00040\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiStateMachine;", "", "()V", "value", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiState;", "state", "setState", "(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiState;)V", "stateObserver", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "currMessage", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiCoreInfo;", "Lio/reactivex/Observable;", "transform", "", "action", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/DynamicEmojiAction;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicEmojiStateMachine {
    private DynamicEmojiState state;
    private final BehaviorSubject<DynamicEmojiState> stateObserver;

    public DynamicEmojiStateMachine() {
        DynamicEmojiState dynamicEmojiState = (DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.Idle(), DynamicEmojiState.class, "com.byted.broadcast.lite");
        this.state = dynamicEmojiState;
        BehaviorSubject<DynamicEmojiState> createDefault = BehaviorSubject.createDefault(dynamicEmojiState);
        l.b(createDefault, "BehaviorSubject.createDefault(state)");
        this.stateObserver = createDefault;
    }

    private final void setState(DynamicEmojiState dynamicEmojiState) {
        this.state = dynamicEmojiState;
        this.stateObserver.onNext(dynamicEmojiState);
    }

    /* renamed from: state, reason: from getter */
    public final DynamicEmojiState getState() {
        return this.state;
    }

    public final DynamicEmojiCoreInfo currMessage() {
        DynamicEmojiState state = getState();
        if (ZeusTransformUtils.instanceOf(state, DynamicEmojiState.Show.class)) {
            return ((DynamicEmojiState.Show) ZeusTransformUtils.preCheckCast(state, DynamicEmojiState.Show.class, "com.byted.broadcast.lite")).getMessage();
        }
        if (ZeusTransformUtils.instanceOf(state, DynamicEmojiState.Randoming.class)) {
            return ((DynamicEmojiState.Randoming) ZeusTransformUtils.preCheckCast(state, DynamicEmojiState.Randoming.class, "com.byted.broadcast.lite")).getMessage();
        }
        if (ZeusTransformUtils.instanceOf(state, DynamicEmojiState.ShowRandomResult.class)) {
            return ((DynamicEmojiState.ShowRandomResult) ZeusTransformUtils.preCheckCast(state, DynamicEmojiState.ShowRandomResult.class, "com.byted.broadcast.lite")).getMessage();
        }
        if (ZeusTransformUtils.instanceOf(state, DynamicEmojiState.End.class)) {
            return ((DynamicEmojiState.End) ZeusTransformUtils.preCheckCast(state, DynamicEmojiState.End.class, "com.byted.broadcast.lite")).getMessage();
        }
        return null;
    }

    public final Observable<DynamicEmojiState> stateObserver() {
        return (Observable) ZeusTransformUtils.preCheckCast(this.stateObserver, Observable.class, "com.byted.broadcast.lite");
    }

    public final void transform(DynamicEmojiAction action) {
        l.d(action, "action");
        if (ZeusTransformUtils.instanceOf(action, DynamicEmojiAction.Show.class)) {
            setState((DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.Show(((DynamicEmojiAction.Show) ZeusTransformUtils.preCheckCast(action, DynamicEmojiAction.Show.class, "com.byted.broadcast.lite")).getMessage()), DynamicEmojiState.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(action, DynamicEmojiAction.Random.class)) {
            setState((DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.Randoming(((DynamicEmojiAction.Random) ZeusTransformUtils.preCheckCast(action, DynamicEmojiAction.Random.class, "com.byted.broadcast.lite")).getMessage()), DynamicEmojiState.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(action, DynamicEmojiAction.ShowRandomResult.class)) {
            setState((DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.ShowRandomResult(((DynamicEmojiAction.ShowRandomResult) ZeusTransformUtils.preCheckCast(action, DynamicEmojiAction.ShowRandomResult.class, "com.byted.broadcast.lite")).getMessage()), DynamicEmojiState.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(action, DynamicEmojiAction.End.class)) {
            setState((DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.End(((DynamicEmojiAction.End) ZeusTransformUtils.preCheckCast(action, DynamicEmojiAction.End.class, "com.byted.broadcast.lite")).getMessage()), DynamicEmojiState.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(action, DynamicEmojiAction.Reset.class)) {
            setState((DynamicEmojiState) ZeusTransformUtils.preCheckCast(new DynamicEmojiState.Idle(), DynamicEmojiState.class, "com.byted.broadcast.lite"));
        }
    }
}
