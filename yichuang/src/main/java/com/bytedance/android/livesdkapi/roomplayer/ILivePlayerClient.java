package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.player.api.ILivePlayerControl;
import com.bytedance.android.live.player.api.ILivePlayerRender;
import com.bytedance.android.live.player.api.ILivePlayerStatus;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: ILivePlayerClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001;J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0013H&J\b\u0010\u001e\u001a\u00020\u0017H'J\u000f\u0010\u001f\u001a\u0004\u0018\u00010 H&¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020 H&J\n\u0010#\u001a\u0004\u0018\u00010$H&J\b\u0010%\u001a\u00020\u0017H'J\b\u0010&\u001a\u00020\u0017H'J\b\u0010'\u001a\u00020\u0017H'J\u0010\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H&J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H&J\b\u0010/\u001a\u00020\u0017H'J\u0012\u00100\u001a\u00020\u00172\b\u00101\u001a\u0004\u0018\u000102H&J\u0010\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u000205H'J\b\u00106\u001a\u000207H&J\u0014\u00108\u001a\u00020 2\n\b\u0002\u00109\u001a\u0004\u0018\u00010*H'J\u0012\u0010:\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u00010*H'R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "Lcom/bytedance/android/live/player/api/ILivePlayerRender;", "Lcom/bytedance/android/live/player/api/ILivePlayerStatus;", "Lcom/bytedance/android/live/player/api/ILivePlayerControl;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerExtraRenderController;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVRController;", "eventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "getEventHub", "()Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "playerBlurInitResult", "", "getPlayerBlurInitResult", "()I", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getRenderView", "()Lcom/bytedance/android/livesdkapi/view/IRenderView;", "addSharePlayerController", "", "intercept", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient$ISharePlayerController;", "businessManager", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusinessManager;", "changeRenderView", "View", "clearObservers", "isPreloading", "", "()Ljava/lang/Boolean;", "isRtsStream", "logger", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "markStart", "onBackground", "onForeground", "preCreateSurface", "activity", "Landroid/content/Context;", "preload", "streamInfoJson", "", "removeSharePlayerController", "resetMark", "setFrameCallback", "frameCallback", "Lcom/bytedance/android/livesdkapi/roomplayer/IFrameCallback;", "setUseScene", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "sharedDataManager", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSharedDataManager;", "stop", "context", "stopAndRelease", "ISharePlayerController", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerClient extends ILivePlayerControl, ILivePlayerRender, ILivePlayerStatus, ILivePlayerExtraRenderController, ILivePlayerVRController {

    /* compiled from: ILivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient$ISharePlayerController;", "", "directRunStopOrRelease", "", "interceptStopOrRelease", "", "isRelease", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ISharePlayerController {
        void directRunStopOrRelease();

        boolean interceptStopOrRelease(boolean isRelease);
    }

    void addSharePlayerController(ISharePlayerController intercept);

    IPlayerBusinessManager businessManager();

    void changeRenderView(IRenderView View);

    @Deprecated(message = "To Refactor")
    void clearObservers();

    IRoomEventHub getEventHub();

    LifecycleOwner getLifecycleOwner();

    int getPlayerBlurInitResult();

    IRenderView getRenderView();

    Boolean isPreloading();

    boolean isRtsStream();

    IPlayerLogger logger();

    @Deprecated(message = "To Move")
    void markStart();

    @Deprecated(message = "To Delete")
    void onBackground();

    @Deprecated(message = "To Delete")
    void onForeground();

    boolean preCreateSurface(Context activity);

    void preload(String streamInfoJson);

    void removeSharePlayerController(ISharePlayerController intercept);

    @Deprecated(message = "To Move")
    void resetMark();

    void setFrameCallback(IFrameCallback frameCallback);

    @Deprecated(message = "To Delete")
    void setUseScene(ILivePlayerScene scene);

    ILivePlayerSharedDataManager sharedDataManager();

    @Deprecated(message = "use stop()")
    boolean stop(Context context);

    @Deprecated(message = "use release()")
    boolean stopAndRelease(Context context);

    /* compiled from: ILivePlayerClient.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean stop$default(ILivePlayerClient iLivePlayerClient, Context context, int i, Object obj) {
            ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stop");
            }
            if ((i & 1) != 0) {
                context2 = (Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return iLivePlayerClient2.stop(context2);
        }
    }
}
