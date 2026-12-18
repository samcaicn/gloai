package com.bytedance.android.live.liveinteract.api;

import android.content.Context;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.liveinteract.api.BaseLinkControlWidget;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.multianchor.IMultiPlayerProxy;
import com.bytedance.android.live.liveinteract.plantform.a.b;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.livesdkapi.service.ILinkDistributionSettingCallback;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IInteractService extends d {
    public static final String CMD_DRAW_GUESS = "cmd_draw_guess";
    public static final String CMD_KTV = "cmd_ktv";
    public static final String CMD_SMALL_GAME = "small_game";
    public static final int INTERACT_ING = 2;
    public static final int PK_ING = 1;
    public static final HashMap<String, Integer> micRoomHostStateMap = new HashMap<>();

    void addAnchorPreView(View view);

    void addMultiAnchorLinkedListListener(b.b bVar);

    String changeMode2String(int i);

    LiveWidget createInteractAudienceAnchorWidget(com.bytedance.android.livesdk.chatroom.g_.e eVar);

    LiveWidget createInteractAudienceGuestWidget();

    BaseLinkControlWidget createLinkControlWidget(BaseLinkControlWidget.a aVar, ViewGroup viewGroup, Boolean bool);

    BaseLinkWidget createLinkCrossRoomWidget(com.bytedance.android.livesdk.chatroom.g_.e eVar);

    BaseLinkWidget createLinkInRoomAudioWidget(com.bytedance.android.live.pushstream.b bVar, com.bytedance.android.livesdk.chatroom.g_.f fVar);

    LiveWidget createLinkInRoomWidget();

    BaseLinkWidget createLinkVideoTalkRoomAnchorWidget(com.bytedance.android.livesdk.chatroom.g_.e eVar, com.bytedance.android.live.pushstream.b bVar);

    LiveWidget createLinkVideoTalkRoomGuestWidget();

    com.bytedance.android.live.liveinteract.api.data.a_.a_.a createLiveSeiHelper(a.InterfaceC0110a interfaceC0110a, a.b bVar, a.c cVar, a.d dVar);

    BaseLinkWidget createMultiAnchorWidget(com.bytedance.android.livesdk.chatroom.g_.e eVar);

    IMultiPlayerProxy createMultiPlayerProxy(com.bytedance.ies.sdk.widgets.a aVar, boolean z, boolean z2);

    boolean enableCaptureAudioOnBackground(boolean z);

    void finishPk();

    SurfaceView getAnchorLinkmicSurfaceView();

    c getAudioTalkService();

    int getCurrentScene();

    com.bytedance.android.livesdk.widget.CommonBottomDialog getDynamicEmojiDialog(Context context, com.bytedance.ies.sdk.widgets.a aVar, String str);

    com.bytedance.android.livesdk.LiveDialogFragment getFeedbackDialog(int i, boolean z, String str, String str2, FeedbackDialogListener feedbackDialogListener);

    e getInteractAudienceService();

    IInteractFeedView getInteractFeedView(Context context, int i, int i2);

    String getLinkAnchorCount();

    @Nullable
    com.ss.avframework.livestreamv2.c_.b getLinkClient();

    String getLinkConnectionType();

    int getLinkMode();

    com.bytedance.android.live.liveinteract.plantform.a.h<com.bytedance.android.live.liveinteract.plantform.model.d> getLinkUserInfoCenter();

    List<com.bytedance.android.live.liveinteract.multianchor.g.e> getMultiAnchorLink();

    int getMultiAnchorLinkNum();

    int getOnlineGuestCount();

    int getOnlineGuestLinkCount(boolean z);

    PublishSubject<String> getPkInvitedObservable();

    com.bytedance.android.live.base.model.user.h getPkRival();

    int getPkState();

    Single<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.d>> getUserWaitingRankPosition(long j, long j2, int i);

    int getVideoTalkRoomAnchorContainerOffset();

    h getVideoTalkService();

    void handleInteractClick();

    void handleInteractState(com.bytedance.ies.sdk.widgets.a aVar, String str, HandleInteractCallback handleInteractCallback);

    boolean inOperationalPlayBeInvited();

    boolean inOperationalPlayInviting();

    boolean isAudienceLinkEngineOn();

    boolean isClientStreamMix();

    boolean isEnableTalkRoomEmoji();

    boolean isMatching();

    boolean isMicRoomHost(String str);

    Boolean isOnlineGuestLinkEmpty(boolean z);

    boolean isTwoAnchorGameUnavailable();

    boolean isUserInMultiAnchorLink(String str);

    boolean isVideoFriendPlayMode();

    void jumpToCityMatchPage(Context context, Bundle bundle);

    void kickOutLinkUserInChatRoom(String str, String str2, String str3);

    f linkCrossRoomWidget();

    void logAnchorFastMatchShow();

    void logChatMatchClick();

    void logChatMatchShow(String str);

    g multiAnchorLinkRoomWidget();

    void reloadChijiBanner();

    void resetAnchorLinkmicSurfaceView(SurfaceView surfaceView);

    void showLinkDistributeSetting(Context context, int i, String str, ILinkDistributionSettingCallback iLinkDistributionSettingCallback);

    void showOperationalPlayInviteDialog(int i, int i2);

    void showPkFeedbackDialog(FragmentActivity fragmentActivity);

    Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>> syncLinkerRankList(long j, String str, String str2, long j2);

    void triggleFastMatch(int i);

    com.bytedance.android.live.liveinteract.plantform.model.j tryGetCurrUserType();

    com.bytedance.android.live.liveinteract.plantform.model.j tryGetTargetUserType(String str);

    void unloadChijiBanner();
}
