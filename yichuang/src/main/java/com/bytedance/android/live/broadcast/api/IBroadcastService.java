package com.bytedance.android.live.broadcast.api;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.IXTBroadcastService;
import com.bytedance.android.live.broadcast.api.c.c;
import com.bytedance.android.live.broadcast.api.effectgame.IEffectGameControlService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.api.window.IBroadcastFloatWindowManager;
import com.bytedance.android.live.core.widget.IWidgetShowCallback;
import com.bytedance.android.live.effect.api.IEffectGestureDetector;
import com.bytedance.android.liveplugin.api.IStartLiveListener;
import com.bytedance.android.livesdkapi.IBgBroadcastService;
import com.bytedance.android.livesdkapi.LiveActivityProxy;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IStartLiveFragment;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IStartLiveManager;
import com.bytedance.android.livesdkapi.depend.model.broadcast.LiveBroadcastHashTagUpdateParams;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBroadcastService extends IService {
    public static final int COPYING = 1;
    public static final String LIVE_HEALTH_SCORE_URL = "https://webcast.huoshan.com/falcon/webcast_huoshan/page/health_score/main/index.html?showHeader=1";
    public static final int REC_COPY_DONE = 2;
    public static final String TAG_MSG_VIEW = "msg_view";
    public static final int TYPE_LINK_IN_ROOM_VIEW_AUDIO = 1;
    public static final int TYPE_LINK_IN_ROOM_VIEW_RADIO = 0;
    public static final int WIDGET_TYPE_BROADCAST_INFO = 0;
    public static final int WIDGET_TYPE_BROADCAST_KTV = 3;
    public static final int WIDGET_TYPE_STICKER_TIP = 1;
    public static final int WIDGET_TYPE_TASK_FINISH_ANIM = 2;

    IBroadcastFloatWindowManager broadcastFloatWindowManager();

    void clearLiveStatus();

    IBgBroadcastService createBgBroadcastBinder();

    Fragment createBgBroadcastFragment(a aVar, Bundle bundle);

    com.bytedance.android.live.broadcast.api.c.e createCoverController(Fragment fragment, Room room);

    com.bytedance.android.live.broadcast.api.a_.a createDutyGiftBaseControlPresenter(Room room, com.bytedance.ies.sdk.widgets.a aVar);

    IEffectGameControlService createEffectGameControl();

    IEffectGestureDetector createEffectGestureDetector(Context context);

    com.bytedance.android.live.broadcast.api.c.d createLinkInRoomView(com.bytedance.android.live.pushstream.b bVar, Context context, int i);

    com.bytedance.android.live.broadcast.api.c.c createLinkVideoView(Context context, c.a aVar, String str);

    Fragment createLiveBroadcastFragment(a aVar, Bundle bundle);

    LiveActivityProxy createStartLiveActivityProxy(FragmentActivity fragmentActivity);

    void createStartLiveFragment(Context context, IStartLiveListener iStartLiveListener);

    IStartLiveFragment createStartLiveInteractionFragment();

    com.bytedance.android.live.broadcast.api.c.f createVideoTalkView(Context context, String str, boolean z);

    int curLiveStatus(com.bytedance.android.live.pushstream.b bVar);

    void downloadRequirements(List<String> list);

    <T extends Widget> Class<T> getCommerceShortcutWidget();

    String getLiveCoreVersion();

    IMsgFilter getMsgFilter();

    <T> Class<T> getWidgetClass(int i);

    IXTBroadcastService getXTBroadcastService();

    void init();

    boolean isInDrawGuessGame();

    boolean isPlayingGame();

    boolean isRequirementsDownloaded(List<String> list);

    IWidgetShowCallback loadBroadcastFilterEntryWidget(h hVar, int i);

    Observable<Integer> loadShortVideoRes();

    Observable<com.bytedance.android.live.network.response.d<Object>> notifyServerGameStart(long j, long j2, String str);

    Observable<com.bytedance.android.live.network.response.d<Object>> notifyServerGameStop(long j, long j2, long j3, String str, boolean z);

    void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InnerForenoticeCallback innerForenoticeCallback, int i, String str);

    void openPrivilegeDetailSettingDialog(Context context);

    void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l);

    void pauseLiveStream(Context context, com.bytedance.android.live.pushstream.b bVar, boolean z, Function0 function0, Function0 function02);

    void preInitStartLiveData();

    void setPlayingGame(boolean z);

    IStartLiveManager startLiveManager();

    void updateBannedStatus(boolean z);

    Observable<Boolean> updateBroadcastRoomHashTag(LiveBroadcastHashTagUpdateParams liveBroadcastHashTagUpdateParams);

    Observable<String> updateForenoticeInfo(ScheduledSettingInfo scheduledSettingInfo);

    void updateGameMsgViewUserCount(long j);
}
