package com.bytedance.android.live.broadcast.api.game.interactgame;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;

/* compiled from: GameInviteStates.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00060\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteSendState;", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteBaseState;", "inviteInfo", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "(Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;)V", "TIMEOUT_SECONDES", "", "_timeoutChange", "Lio/reactivex/subjects/BehaviorSubject;", "kotlin.jvm.PlatformType", "value", "leftTime", "setLeftTime", "(I)V", "timeOutDisposable", "Lio/reactivex/disposables/Disposable;", "destroy", "", "getGameInviteInfo", "stateType", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteState$InviteStateType;", "timeoutChange", "Lio/reactivex/Observable;", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteSendState, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GameInviteSendState extends GameInviteBaseState {

    /* renamed from: a, reason: collision with root package name */
    private final BehaviorSubject<Integer> f2330a;

    /* renamed from: b, reason: collision with root package name */
    private final GameInviteInfo f2331b;

    public final Observable<Integer> a() {
        return (Observable) ZeusTransformUtils.preCheckCast(this.f2330a, Observable.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final GameInviteInfo getF2331b() {
        return this.f2331b;
    }
}
