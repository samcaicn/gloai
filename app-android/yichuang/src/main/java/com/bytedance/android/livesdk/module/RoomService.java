package com.bytedance.android.livesdk.module;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.Spannable;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.u;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.b_.a;
import com.bytedance.android.live.room.l;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.room.p;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.action.instance.AudioTalkInviteAction;
import com.bytedance.android.livesdk.action.instance.FetchAction;
import com.bytedance.android.livesdk.action.instance.GestureMagicDialogAction;
import com.bytedance.android.livesdk.action.instance.GiftPanelAction;
import com.bytedance.android.livesdk.action.instance.LiveLogAction;
import com.bytedance.android.livesdk.action.instance.MultiAction;
import com.bytedance.android.livesdk.action.instance.PeriodCardAction;
import com.bytedance.android.livesdk.action.instance.RandomPkAction;
import com.bytedance.android.livesdk.action.instance.RechargeDialogAction;
import com.bytedance.android.livesdk.action.instance.SendGiftAction;
import com.bytedance.android.livesdk.action.instance.ShareAction;
import com.bytedance.android.livesdk.action.instance.ShowFansGroupAction;
import com.bytedance.android.livesdk.action.instance.StickerDialogAction;
import com.bytedance.android.livesdk.action.instance.ToastAction;
import com.bytedance.android.livesdk.action.instance.VideoTalkInviteAction;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.detail.LivePingController;
import com.bytedance.android.livesdk.chatroom.utils.EnterConfigManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.utils.k;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.DrawerGuideUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.LiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.NewLiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnimatedButtonController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IAnimatedButtonController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.jsbridge.RoomJsBridgeMethodFactory;
import com.bytedance.android.livesdk.schema.interfaces.b;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.depend.live.EntryType;
import com.bytedance.android.livesdkapi.depend.live.IInteractStateChangeListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.roomplayer.IRoomPingController;
import com.bytedance.android.livesdkapi.service.InteractStateMonitor;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.livesdkapi.sti.IShortTermIndicatorManager;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RoomService implements m {
    private static final String LIVING_ROOM = "https://hotsoon.snssdk.com/hotsoon/room/follow/ids/";
    private PublishSubject<Boolean> followChangeSubject;
    private Room mCurRoom;
    private a sCrossRoomGift;
    private boolean mHasAddInteractObserve = false;
    private final List<IInteractStateChangeListener> mListeners = new ArrayList();
    private final Observer<Integer> mInteractObserver = new Observer() { // from class: com.bytedance.android.livesdk.module.-$$Lambda$RoomService$gciJ9PTNt_UCW-0BT0wJek1eGG4
        public final void onChanged(Object obj) {
            RoomService.this.lambda$new$0$RoomService((Integer) obj);
        }
    };
    private HashMap<String, Class<? extends LiveRecyclableWidget>> mWidgetPool = new HashMap<>();
    private final InteractStateMonitor mStateMonitor = new InteractStateMonitor() { // from class: com.bytedance.android.livesdk.module.RoomService.1
        public void addObserver(Observer<Integer> observer) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"));
        }

        public void removeObserver(Observer<Integer> observer) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"));
        }

        public int getState() {
            return ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue();
        }
    };
    IEnterConfigManager mEnterConfigManager = null;

    public void getRoomDetector() {
    }

    public /* synthetic */ void lambda$new$0$RoomService(Integer num) {
        boolean isInteracting = isInteracting();
        Iterator<IInteractStateChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            ((IInteractStateChangeListener) ZeusTransformUtils.preCheckCast(it.next(), IInteractStateChangeListener.class, "com.byted.broadcast.lite")).onChange(isInteracting);
        }
    }

    public RoomService() {
        if (DrawerGuideUtils.a.c()) {
            this.mWidgetPool.put("entrance_widget", NewLiveDrawerEntranceWidget.class);
        } else {
            this.mWidgetPool.put("entrance_widget", LiveDrawerEntranceWidget.class);
        }
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (iBrowserService != null) {
            registerActions();
            iBrowserService.registerExternalMethodFactory(RoomJsBridgeMethodFactory.a).subscribe();
        }
    }

    public void setCurrentRoom(Room room) {
        this.mCurRoom = room;
    }

    public Room getCurrentRoom() {
        return this.mCurRoom;
    }

    public List<Long> getLivingRoomIds() throws Exception {
        return ((c) ZeusTransformUtils.preCheckCast(((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomRetrofitApi.class), RoomRetrofitApi.class, "com.byted.broadcast.lite")).getLivingRoomIds().execute().body(), c.class, "com.byted.broadcast.lite")).b;
    }

    public boolean isInteracting() {
        int state = this.mStateMonitor.getState();
        return state == 2 || state == 1;
    }

    public void registerInteractStateChangeListener(IInteractStateChangeListener iInteractStateChangeListener) {
        IInteractStateChangeListener iInteractStateChangeListener2 = (IInteractStateChangeListener) ZeusTransformUtils.wrapperContextForParams(iInteractStateChangeListener, IInteractStateChangeListener.class, "com.byted.broadcast.lite");
        if (!this.mHasAddInteractObserve) {
            addInteractObserve();
        }
        if (this.mListeners.contains(iInteractStateChangeListener2)) {
            return;
        }
        this.mListeners.add(iInteractStateChangeListener2);
    }

    private void addInteractObserve() {
        this.mStateMonitor.addObserver(this.mInteractObserver);
        this.mHasAddInteractObserve = true;
    }

    public void removeInteractStateChangeListener(IInteractStateChangeListener iInteractStateChangeListener) {
        this.mListeners.remove((IInteractStateChangeListener) ZeusTransformUtils.wrapperContextForParams(iInteractStateChangeListener, IInteractStateChangeListener.class, "com.byted.broadcast.lite"));
    }

    public void recordEnterStart(EntryType entryType) {
        h.k().d().a(new com.bytedance.android.livesdk.live.b.a(entryType.typeName));
    }

    public boolean isDrawerEnable() {
        return k.a();
    }

    @Override // com.bytedance.android.live.room.m
    public a setCrossRoomGift(a aVar) {
        this.sCrossRoomGift = aVar;
        return aVar;
    }

    @Override // com.bytedance.android.live.room.m
    public a getCrossRoomGift() {
        a aVar = this.sCrossRoomGift;
        if (aVar == null) {
            return null;
        }
        a e = aVar.e();
        this.sCrossRoomGift = null;
        return e;
    }

    @Override // com.bytedance.android.live.room.m
    public p toolbarManagerHelper() {
        return new p() { // from class: com.bytedance.android.livesdk.module.RoomService.2
            @Override // com.bytedance.android.live.room.p
            public n a() {
                return al.a();
            }

            @Override // com.bytedance.android.live.room.p
            public n b() {
                return al.b();
            }

            @Override // com.bytedance.android.live.room.p
            public n c() {
                return al.e();
            }
        };
    }

    @Override // com.bytedance.android.live.room.m
    public com.bytedance.android.live.room.k messageManagerHelper() {
        return new com.bytedance.android.live.room.k() { // from class: com.bytedance.android.livesdk.module.RoomService.3
            @Override // com.bytedance.android.live.room.k
            public d a() {
                return ba.a();
            }
        };
    }

    public String getLiveType(Room room) {
        return (room == null || !room.isScreenshot) ? (room == null || !room.isThirdParty) ? (room == null || !room.isLiveTypeAudio()) ? FileUtils.VIDEO : "audio" : "thirdparty" : "game";
    }

    @Override // com.bytedance.android.live.room.m
    public l roomManager() {
        return com.bytedance.android.livesdk.chatroom.bl.e.a();
    }

    @Override // com.bytedance.android.live.room.m
    public b actionHandler() {
        return h.k().i();
    }

    @Override // com.bytedance.android.live.room.m
    public com.bytedance.android.livesdk.share.a share() {
        return TTLiveSDKContext.getHostService().e();
    }

    public Spannable parsePatternAndGetSpannable(String str, Text text) {
        return com.bytedance.android.livesdk.chatroom.textmessage.e.a(str, text);
    }

    public Spannable parsePatternAndGetSpannable(Text text, String str) {
        return com.bytedance.android.livesdk.chatroom.textmessage.e.a(text, str);
    }

    public boolean needHideShare(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        return hVar2 != null && hVar2.getSecret() == 1;
    }

    public int getInteractionLayoutId() {
        return ZeusTransformUtils.mapRes(R.id.interaction_layout, "id", "interaction_layout");
    }

    public com.ss.ugc.live.b.a.a_.b getRoomPushMessage(long j, ImageModel imageModel, String str, int i, String str2, String str3, String str4, String str5) {
        return com.bytedance.android.livesdk.chatroom.bl.b.a(j, imageModel, str, i, str2, str3, str4, str5);
    }

    @Override // com.bytedance.android.live.room.m
    public HashMap<String, Class<? extends LiveRecyclableWidget>> getWidgetPool() {
        return this.mWidgetPool;
    }

    private RoomContext getRoomDataContext(com.bytedance.ies.sdk.widgets.a aVar) {
        Room room = this.mCurRoom;
        return RoomContext.b.a(aVar, room != null ? room.getId() : 0L);
    }

    @Override // com.bytedance.android.live.room.m
    public IShortTermIndicatorManager getShortTermIndicatorManager(com.bytedance.ies.sdk.widgets.a aVar) {
        RoomContext roomDataContext = getRoomDataContext(aVar);
        if (roomDataContext != null) {
            return (IShortTermIndicatorManager) ZeusTransformUtils.preCheckCast(roomDataContext.k().c(), IShortTermIndicatorManager.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @Override // com.bytedance.android.live.room.m
    public IAnimatedButtonController getAnimatedButtonController() {
        return new AnimatedButtonController();
    }

    @Override // com.bytedance.android.live.room.m
    public IAnimatedButtonController getAnimatedButtonController(long j, long j2) {
        return new AnimatedButtonController(j, j2);
    }

    @Override // com.bytedance.android.live.room.m
    public boolean isRecording() {
        return h.k().j().isRecording();
    }

    @Override // com.bytedance.android.live.room.m
    public boolean isClearRecord() {
        return h.k().j().isClearScreen();
    }

    @Override // com.bytedance.android.live.room.m
    public void gotoLiveByProfile(Activity activity, com.bytedance.ies.sdk.widgets.a aVar, String str, long j, long j2) {
        com.bytedance.android.livesdk.jsbridge.methods.profile.c.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), aVar, str, j, j2);
    }

    @Override // com.bytedance.android.live.room.m
    public ILiveOntologyInfoManager getLiveOntologyRecord() {
        return com.bytedance.android.livesdk.chatroom.e.a();
    }

    @Override // com.bytedance.android.live.room.m
    public ICalendarManager getCalendarManager(Context context) {
        return new CalendarManager((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public <T> T getLiveSettingValue(String str, T t) {
        return (T) com.bytedance.android.live.core.setting.n.a("key_ttlive_sdk_setting", str, t.getClass(), t);
    }

    public <T> T getHostSettingValue(HostSettingKey hostSettingKey, T t) {
        return (T) com.bytedance.android.live.core.setting.HostSettingCache.a(hostSettingKey, t);
    }

    @Override // com.bytedance.android.live.room.m
    public boolean handleSchema(Context context, Uri uri) {
        return h.k().i().handle((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), uri.toString());
    }

    @Override // com.bytedance.android.live.room.m
    public IEnterConfigManager getEnterConfigManager() {
        if (this.mEnterConfigManager == null) {
            this.mEnterConfigManager = new EnterConfigManager();
        }
        return this.mEnterConfigManager;
    }

    public IRoomPingController getRoomPingController(long j, long j2, IRoomPingController.PingListener pingListener, boolean z) {
        return new LivePingController(j, j2, z, (IRoomPingController.PingListener) ZeusTransformUtils.wrapperContextForParams(pingListener, IRoomPingController.PingListener.class, "com.byted.broadcast.lite"));
    }

    public Object onFollowStatusChange() {
        if (this.followChangeSubject == null) {
            synchronized (this) {
                if (this.followChangeSubject == null) {
                    this.followChangeSubject = PublishSubject.create();
                }
            }
        }
        return this.followChangeSubject;
    }

    public HashMap<String, String> initLiveParams() {
        return LiveAdUtils.a.a(getCurrentRoom());
    }

    public void liveLog(String str, Map<String, String> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (z) {
            com.bytedance.android.livesdk.log.h.a().a(str, map2, new Object[]{new s()});
        } else {
            com.bytedance.android.livesdk.log.h.a().a(str, map2, new Object[0]);
        }
    }

    public u getFontManager() {
        return h.k().c().a();
    }

    public void registerActions() {
        ActionManager.getInstance().register(new ToastAction());
        ActionManager.getInstance().register(new FetchAction());
        ActionManager.getInstance().register(new GiftPanelAction());
        ActionManager.getInstance().register(new LiveLogAction());
        ActionManager.getInstance().register(new MultiAction());
        ActionManager.getInstance().register(new SendGiftAction());
        ActionManager.getInstance().register(new ShowFansGroupAction());
        ActionManager.getInstance().register(new RechargeDialogAction());
        ActionManager.getInstance().register(new RandomPkAction());
        ActionManager.getInstance().register(new ShareAction());
        ActionManager.getInstance().register(new StickerDialogAction());
        ActionManager.getInstance().register(new GestureMagicDialogAction());
        ActionManager.getInstance().register(new VideoTalkInviteAction());
        ActionManager.getInstance().register(new AudioTalkInviteAction());
        ActionManager.getInstance().register(new PeriodCardAction());
    }
}
