package com.bytedance.android.live.broadcast.api.game.interactgame;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.model.InteractID;
import com.bytedance.android.live.broadcast.api.model.InteractItem;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: IInteractGameService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H&J\n\u0010\"\u001a\u0004\u0018\u00010#H&J0\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0013H&J\b\u0010)\u001a\u00020*H&J\b\u0010+\u001a\u00020*H&J\u0010\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H&J\u0018\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020*2\u0006\u00100\u001a\u000201H&J\b\u00102\u001a\u00020\u0003H&J\u0018\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u000206H&J*\u00107\u001a\u00020\u00032\b\u00108\u001a\u0004\u0018\u00010\u00132\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020*H&J\u0012\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0011H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u0013H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020BH&J\u0012\u0010C\u001a\u00020\u00032\b\u0010D\u001a\u0004\u0018\u00010#H&J\u0010\u0010E\u001a\u00020\u00032\u0006\u0010F\u001a\u00020*H&¨\u0006G"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractGameService;", "Lcom/bytedance/android/live/base/IService;", "callPkServiceStartANewGamePk", "", "mode", "", "gameId", "", "rewardId", "duration", "cancelInviteGame", "gameBeInviteStateChange", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameBeInviteState;", "gameInviteStateChange", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteState;", "getCurrentPlayingGame", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "getEnterFrom", "", "getGameExitConformDialog", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IGameExitConformDialog;", "context", "Landroid/content/Context;", "getGameInviteWidget", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "getGameListViewForPk", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractAnchorGameForPkView;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getGameTipsWidget", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/IInteractGameSEIWidget;", "liveStream", "Lcom/bytedance/android/live/pushstream/ILiveStream;", "getWMiniGameEngine", "Lcom/ss/avframework/livestreamv2/core/IGameEngine;", "inviteGame", "inviteKind", "roomId", "anchorId", "from", "isInGameInviting", "", "isPlayingGame", "gameType", "Lcom/bytedance/android/live/broadcast/api/model/InteractID;", "notifyPkServiceThatGameOver", "completeOver", "gameResult", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameResult;", "notifyPkServiceThatGameStart", "replyInviteGame", "replyCode", "inviteInfo", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GameInviteInfo;", "sendSeiData", "seiMsg", "sendTimes", "keyFrameOnly", "canBeCovered", "setCurrentPlayingGame", "game", "setEnterFrom", "enterFrom", "setGamePkResult", "pkResult", "Lcom/bytedance/android/live/broadcast/api/game/interactgame/GamePkResult;", "setWMiniGameEngine", "gameEngine", "showGameInviteDialog", "showEndPkOption", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.game.interactgame.IInteractGameService, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IInteractGameService extends IService {
    Observable<GameBeInviteState> gameBeInviteStateChange();

    Observable<GameInviteState> gameInviteStateChange();

    InteractItem getCurrentPlayingGame();

    String getEnterFrom();

    IGameExitConformDialog getGameExitConformDialog(Context context);

    void inviteGame(int inviteKind, long roomId, String anchorId, long gameId, String from);

    boolean isInGameInviting();

    boolean isPlayingGame();

    boolean isPlayingGame(InteractID interactID);

    void sendSeiData(String seiMsg, int sendTimes, boolean keyFrameOnly, boolean canBeCovered);

    void setEnterFrom(String enterFrom);

    void showGameInviteDialog(boolean showEndPkOption);
}
