package com.bytedance.android.livesdk.provideservices;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.api.IEventListenerWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.live.base.api.IOuterLiveRoomServiceWrapper;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.g;
import com.bytedance.android.live.core.setting.n;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.liveplugin.api.IStartLiveListener;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.OuterBroadcastServiceImpl;
import com.bytedance.android.livesdk.chatroom.OuterLiveRoomServiceImpl;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.utils.q;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.j_;
import com.bytedance.android.livesdk.log.AuthLogHelper;
import com.bytedance.android.livesdk.preview.LivePreviewCoverView;
import com.bytedance.android.livesdk.preview.LivePurePreviewView;
import com.bytedance.android.livesdk.push.PushProvider;
import com.bytedance.android.livesdk.utils.AnchorCenterUtil;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.depend.live.IEventService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.eventbus.IEventBus;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.IOpenFeedService;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.recommend.IRecommendController;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback;
import com.bytedance.android.livesdkapi.service.ILiveAnchorCenter;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.InteractStateMonitor;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.livesdkapi.view.ILiveWindow;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: LiveServiceApiImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements ILiveService {
    ILiveWindow a;
    private IOuterLiveRoomServiceWrapper c;
    private IOuterBroadcastServiceWrapper d;
    private final IEventBus b = new IEventBus() { // from class: com.bytedance.android.livesdk.provideservices.-$$Lambda$c$D9hcUv3umcal6roHeYs8z9MboAQ
        @Override // com.bytedance.android.livesdkapi.eventbus.IEventBus
        public final void post(Object obj) {
            c.a(obj);
        }
    };
    private final InteractStateMonitor e = new InteractStateMonitor() { // from class: com.bytedance.android.livesdk.provideservices.c.1
        @Override // com.bytedance.android.livesdkapi.service.InteractStateMonitor
        public void addObserver(Observer<Integer> observer) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.android.livesdkapi.service.InteractStateMonitor
        public void removeObserver(Observer<Integer> observer) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.android.livesdkapi.service.InteractStateMonitor
        public int getState() {
            return ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Object obj) {
        com.bytedance.android.livesdk.ak.a.a().a(obj);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean handleSchema(Context context, Uri uri) {
        return h.k().i().handle((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri.toString());
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void updateSetting(HostSettingKey hostSettingKey, Object obj) {
        com.bytedance.android.live.core.setting.HostSettingCache.b(hostSettingKey, obj);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IAuthLogHelper getAuthLogHelper() {
        return AuthLogHelper.a;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean handleSchemaFromHost(Context context, Uri uri, boolean z) {
        return h.k().i().handleFromHost((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), uri.toString(), z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveRoomService roomService() {
        return (ILiveRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), ILiveRoomService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IOuterLiveRoomServiceWrapper getOuterLiveRoomService() {
        if (this.c == null) {
            this.c = new OuterLiveRoomServiceImpl();
        }
        return this.c;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IOuterBroadcastServiceWrapper getOuterBroadcastService() {
        if (this.d == null) {
            this.d = new OuterBroadcastServiceImpl();
        }
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveGiftPlayControllerManager getLiveGiftPlayControllerManager() {
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            return null;
        }
        return ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).giftPlayControllerManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveRoomPageFragment createLiveRoomFragment(long j, Bundle bundle) {
        return ((ILiveAudienceSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveAudienceSDKService.class), ILiveAudienceSDKService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createLiveRoomFragment(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void createStartLiveFragment(Context context, Bundle bundle, IStartLiveListener iStartLiveListener) {
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createStartLiveFragment((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IStartLiveListener) ZeusTransformUtils.wrapperContextForParams(iStartLiveListener, IStartLiveListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveSettingFragment() {
        return new g();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IEventService eventService() {
        return a.a();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveBrowserFragment createLiveBrowserFragment(Bundle bundle) {
        if (k.a()) {
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_ENABLE, false);
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_INJECT, false);
        }
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveBrowserFragment createSimpleBrowserFragment(Bundle bundle) {
        if (k.a()) {
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_ENABLE, false);
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_INJECT, false);
        }
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createSimpleBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveLynxFragment(Context context, Bundle bundle) {
        return ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createLynxFragment((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), bundle);
    }

    public void a(long j, String str, ICheckRoomStatusCallback iCheckRoomStatusCallback) {
        final ICheckRoomStatusCallback iCheckRoomStatusCallback2 = (ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iCheckRoomStatusCallback2 == null) {
            return;
        }
        ((RoomRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(RoomRetrofitApi.class), RoomRetrofitApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRoomInfoByScene(j, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.provideservices.-$$Lambda$c$ZZnwvRwZwIsnfx4jzj52-1oRCNQ
            public final void accept(Object obj) {
                c.a(ICheckRoomStatusCallback.this, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.provideservices.-$$Lambda$c$9Nf4QrdpJIyQ1jtzlHQ2R1DYmNQ
            public final void accept(Object obj) {
                c.a(ICheckRoomStatusCallback.this, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ICheckRoomStatusCallback iCheckRoomStatusCallback, com.bytedance.android.live.network.response.d dVar) throws Exception {
        ICheckRoomStatusCallback iCheckRoomStatusCallback2 = (ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar == null || dVar.data == null) {
            iCheckRoomStatusCallback2.onFailed();
        } else {
            iCheckRoomStatusCallback2.onSuccess(((Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getStatus() != 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ICheckRoomStatusCallback iCheckRoomStatusCallback, Throwable th) throws Exception {
        ((ICheckRoomStatusCallback) ZeusTransformUtils.wrapperContextForParams(iCheckRoomStatusCallback, ICheckRoomStatusCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onFailed();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean canHandleScheme(Uri uri) {
        return h.k().i().canHandle(uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public View createLiveEntranceView(Context context) {
        return new j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void enterLiveForTask(ILiveCallback<OpenRoom> iLiveCallback, CoinTaskStatus coinTaskStatus, Map<String, String> map) {
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map2.put("enter_from_merge", "live_merge_task");
        q.a(map2, new com.bytedance.android.livesdk.chatroom.n.e("164001", coinTaskStatus), iLiveCallback2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T getLiveSettingValue(String str, T t) {
        return (T) n.a("key_ttlive_sdk_setting", str, t.getClass(), t);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean prePullStream(long j, Bundle bundle) {
        return ((IPullStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPullStreamService.class), IPullStreamService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLivePlayerOptimizer().prePullStream(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveLifecycle getLifeCycle() {
        return (ILiveLifecycle) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveLifecycle.class), ILiveLifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePreviewCoverView makePreviewCoverView(Context context) throws Throwable {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.live.uikit.a.a.a.c()) {
            return new LivePreviewCoverView(context2);
        }
        throw new Throwable("暂未支持");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams) throws Throwable {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.live.uikit.a.a.a.c()) {
            return new LivePreviewCoverView(context2, liveMetricsParams);
        }
        throw new Throwable("暂未支持");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePurePreviewView makePurePreviewView(Context context, LiveMetricsParams liveMetricsParams) throws Throwable {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.live.uikit.a.a.a.c()) {
            return new LivePurePreviewView(context2, liveMetricsParams);
        }
        throw new Throwable("暂未支持");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle) throws Throwable {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.android.live.uikit.a.a.a.c()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            return new LivePreviewCoverView(context2, liveMetricsParams, bundle);
        }
        throw new Throwable("暂未支持");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IOpenFeedRepository getFeedRepository() {
        return ((IOpenFeedService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IOpenFeedService.class), IOpenFeedService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFeedRepository();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IInteractFeedView getInteractFeedViewByVer(Context context, int i, int i2) {
        return ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getInteractFeedView((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IDislikeRepository getDislikeRepository() {
        return ((IOpenFeedService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IOpenFeedService.class), IOpenFeedService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDislikeRepository();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IAuthRoutine authRoutine() {
        return (IAuthRoutine) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthRoutine.class), IAuthRoutine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IOpenLiveListFactory getOpenLiveListFactory() {
        return ((IOpenFeedService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IOpenFeedService.class), IOpenFeedService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getOpenLiveListFactory();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePushWrapper getLivePush() {
        return PushProvider.a.a();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void showLiveWindow(Activity activity, JSONObject jSONObject) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String optString = jSONObject.optString("stream_data");
        String optString2 = jSONObject.optString("live_user_name");
        String optString3 = jSONObject.optString("live_user_avatar");
        if (this.a == null) {
            this.a = new com.bytedance.android.livesdk.chatroom.miniapp.a(activity2, optString, optString2, optString3, false);
        }
        if (this.a.isCloseLiveWindowByUserClick()) {
            return;
        }
        this.a.showLiveWindow();
        this.a.play();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void dismissLiveWindow() {
        ILiveWindow iLiveWindow = this.a;
        if (iLiveWindow == null || iLiveWindow.isCloseLiveWindowByUserClick()) {
            return;
        }
        this.a.dismissLiveWindow();
        this.a = null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void dismissLiveWindowAndStop() {
        dismissLiveWindow();
        this.a = null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IBroadcastMiniAppService getBroadcastMiniappService() {
        return (IBroadcastMiniAppService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastMiniAppService.class), IBroadcastMiniAppService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ICustomizeTool getCustomizeTool() {
        return (ICustomizeTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ICustomizeTool.class), ICustomizeTool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IRecommendController getRecommendController() {
        return (IRecommendController) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRecommendController.class), IRecommendController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void asyncCheckRoomStatus(long j, String str, ILiveCallback<Integer> iLiveCallback) {
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLiveCallback2 == null) {
            return;
        }
        a(j, str, new ICheckRoomStatusCallback(this, iLiveCallback2) { // from class: com.bytedance.android.livesdk.provideservices.c.2
            final /* synthetic */ ILiveCallback a;
            final /* synthetic */ c b;

            {
                ILiveCallback iLiveCallback3 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback2, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = iLiveCallback3;
            }

            @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
            public void onSuccess(boolean z) {
                this.a.onSuccess(Integer.valueOf(z ? 1 : 0));
            }

            @Override // com.bytedance.android.livesdkapi.service.ICheckRoomStatusCallback
            public void onFailed() {
                this.a.onSuccess(-1);
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveStateChecker getLiveStateChecker() {
        return (ILiveStateChecker) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveStateChecker.class), ILiveStateChecker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openAnchorCenter(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        AnchorCenterUtil.a.a((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveProviderWrapper getLiveProvider() {
        return com.bytedance.android.livesdk.provider.b.a();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setEventListener(IEventListenerWrapper iEventListenerWrapper) {
        IEventListenerWrapper iEventListenerWrapper2 = (IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_EVENT_FILTER.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            com.bytedance.android.livesdk.provider.a.a().a(iEventListenerWrapper2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveStateService getLiveStateService() {
        return (ILiveStateService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveStateService.class), ILiveStateService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
