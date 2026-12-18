package com.bytedance.android.live.broadcast.api.game;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameBeInviteState;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteInfo;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteInitState;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameInviteState;
import com.bytedance.android.live.broadcast.api.game.interactgame.GamePkResult;
import com.bytedance.android.live.broadcast.api.game.interactgame.GameResult;
import com.bytedance.android.live.broadcast.api.game.interactgame.IGameExitConformDialog;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractAnchorGameForPkView;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameSEIWidget;
import com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcast.api.model.InteractID;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import com.bytedance.android.live.m.e;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.avframework.livestreamv2.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractGameServiceDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\n\u0010#\u001a\u0004\u0018\u00010$H\u0016J0\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0014H\u0016J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020.H\u0016J\u0018\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\u0004H\u0016J\u0018\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u000207H\u0016J*\u00108\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\u00142\u0006\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020+2\u0006\u0010<\u001a\u00020+H\u0016J\u0012\u0010=\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0014H\u0016J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u00020CH\u0016J\u0012\u0010D\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020+H\u0016¨\u0006H"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/InteractGameServiceDummy;", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractGameService;", "()V", "callPkServiceStartANewGamePk", "", "mode", "", "gameId", "", "rewardId", "duration", "cancelInviteGame", "gameBeInviteStateChange", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameBeInviteState;", "gameInviteStateChange", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteState;", "getCurrentPlayingGame", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "getEnterFrom", "", "getGameExitConformDialog", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IGameExitConformDialog;", "context", "Landroid/content/Context;", "getGameInviteWidget", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getGameListViewForPk", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractAnchorGameForPkView;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getGameTipsWidget", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractGameSEIWidget;", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "getWMiniGameEngine", "Lcom/ss/avframework/livestreamv2/core/IGameEngine;", "inviteGame", "inviteKind", "roomId", "anchorId", "from", "isInGameInviting", "", "isPlayingGame", "gameType", "Lcom/bytedance/android/live/broadcast/api/model/InteractID;", "notifyPkServiceThatGameOver", "completeOver", "gameResult", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameResult;", "notifyPkServiceThatGameStart", "replyInviteGame", "replyCode", "inviteInfo", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "sendSeiData", "seiMsg", "sendTimes", "keyFrameOnly", "canBeCovered", "setCurrentPlayingGame", "game", "setEnterFrom", "enterFrom", "setGamePkResult", "pkResult", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GamePkResult;", "setWMiniGameEngine", "gameEngine", "showGameInviteDialog", "showEndPkOption", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractGameServiceDummy implements IInteractGameService {
    public void callPkServiceStartANewGamePk(int mode, long gameId, long rewardId, long duration) {
    }

    public void cancelInviteGame() {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public InteractItem getCurrentPlayingGame() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public String getEnterFrom() {
        return "";
    }

    public d getWMiniGameEngine() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public void inviteGame(int inviteKind, long roomId, String anchorId, long gameId, String from) {
        l.d(anchorId, "anchorId");
        l.d(from, "from");
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public boolean isInGameInviting() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public boolean isPlayingGame() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public boolean isPlayingGame(InteractID interactID) {
        l.d(interactID, "gameType");
        return false;
    }

    public void notifyPkServiceThatGameOver(boolean z, GameResult gameResult) {
        l.d(gameResult, "gameResult");
    }

    public void notifyPkServiceThatGameStart() {
    }

    public void replyInviteGame(int i, GameInviteInfo gameInviteInfo) {
        l.d(gameInviteInfo, "inviteInfo");
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public void sendSeiData(String seiMsg, int sendTimes, boolean keyFrameOnly, boolean canBeCovered) {
    }

    public void setCurrentPlayingGame(InteractItem interactItem) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public void setEnterFrom(String enterFrom) {
        l.d(enterFrom, "enterFrom");
    }

    public void setGamePkResult(GamePkResult gamePkResult) {
        l.d(gamePkResult, "pkResult");
    }

    public void setWMiniGameEngine(d dVar) {
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public void showGameInviteDialog(boolean showEndPkOption) {
    }

    public InteractGameServiceDummy() {
        e.a(IInteractGameService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public Observable<GameInviteState> gameInviteStateChange() {
        BehaviorSubject createDefault = BehaviorSubject.createDefault(new GameInviteInitState());
        l.b(createDefault, "BehaviorSubject.createDe…lt(GameInviteInitState())");
        return (Observable) ZeusTransformUtils.preCheckCast(createDefault, Observable.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public Observable<GameBeInviteState> gameBeInviteStateChange() {
        PublishSubject create = PublishSubject.create();
        l.b(create, "PublishSubject.create()");
        return (Observable) ZeusTransformUtils.preCheckCast(create, Observable.class, "com.byted.broadcast.lite");
    }

    public LiveRecyclableWidget getGameInviteWidget() {
        return (LiveRecyclableWidget) ZeusTransformUtils.preCheckCast(new LiveRecyclableWidget() { // from class: com.bytedance.android.live.broadcast.api.game.InteractGameServiceDummy$getGameInviteWidget$1
            public void a(Object[] objArr) {
            }

            public void a_() {
            }

            public void b(Object[] objArr) {
            }
        }, LiveRecyclableWidget.class, "com.byted.broadcast.lite");
    }

    public IInteractGameSEIWidget getGameTipsWidget(com.bytedance.android.live.pushstream.b bVar) {
        return (IInteractGameSEIWidget) ZeusTransformUtils.preCheckCast(new IInteractGameSEIWidget() { // from class: com.bytedance.android.live.broadcast.api.game.InteractGameServiceDummy$getGameTipsWidget$1
            @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameSEIWidget
            public void a(String str) {
                l.d(str, "seiMsg");
            }

            public void a(Object[] objArr) {
            }

            public void a_() {
            }

            public void b(Object[] objArr) {
            }
        }, IInteractGameSEIWidget.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractGameServiceDummy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/broadcast/api/game/InteractGameServiceDummy$getGameListViewForPk$1", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractAnchorGameForPkView;", "getGameListVisibility", "", "setGameListVisibility", "", "visible", "setListener", "listener", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractAnchorGameForPkView$Listener;", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends IInteractAnchorGameForPkView {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2323a;

        @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractAnchorGameForPkView
        public boolean getGameListVisibility() {
            return false;
        }

        @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractAnchorGameForPkView
        public void setGameListVisibility(boolean visible) {
        }

        @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractAnchorGameForPkView
        public void setListener(IInteractAnchorGameForPkView.a aVar) {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        b(android.content.Context r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
                r2.f2323a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.api.game.InteractGameServiceDummy.b.<init>(android.content.Context, android.content.Context):void");
        }
    }

    public IInteractAnchorGameForPkView getGameListViewForPk(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        return (IInteractAnchorGameForPkView) ZeusTransformUtils.preCheckCast(new b(context2, context2), IInteractAnchorGameForPkView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: InteractGameServiceDummy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/broadcast/api/game/InteractGameServiceDummy$getGameExitConformDialog$1", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IGameExitConformDialog;", "dismiss", "", "setOnCancelBtnClickListener", "listener", "Landroid/view/View$OnClickListener;", "setOnExitBtnClickListener", "show", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements IGameExitConformDialog {
        @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IGameExitConformDialog
        public void a() {
        }

        @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IGameExitConformDialog
        public void a(View.OnClickListener onClickListener) {
        }

        a() {
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService
    public IGameExitConformDialog getGameExitConformDialog(Context context) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        return (IGameExitConformDialog) ZeusTransformUtils.preCheckCast(new a(), IGameExitConformDialog.class, "com.byted.broadcast.lite");
    }
}
