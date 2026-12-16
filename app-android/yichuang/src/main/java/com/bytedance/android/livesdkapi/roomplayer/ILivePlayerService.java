package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.livepullstream.api.ILiveStatusErrorView;
import com.bytedance.android.live.room.IDnsOptimizer;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: ILivePlayerService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H'J#\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018H&¢\u0006\u0002\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H&J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010\u0013\u001a\u00020\u0014H&J\n\u0010$\u001a\u0004\u0018\u00010%H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020%H&J\b\u0010(\u001a\u00020)H&J\u0014\u0010*\u001a\u00020)2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&J\b\u0010+\u001a\u00020,H'J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H&J\u0018\u00101\u001a\u00020)2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0014H&J\b\u00103\u001a\u000204H&¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "Lcom/bytedance/android/live/base/IService;", "checkAudioMixedEvent", "", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "createClient", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "createRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "context", "Landroid/content/Context;", "renderViewType", "Lcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;", "destroyClient", "dnsOptimizer", "Lcom/bytedance/android/live/room/IDnsOptimizer;", "getClientWithIdentifier", "identifier", "", "getConfig", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "getLiveStatusErrorView", "Lcom/bytedance/android/live/livepullstream/api/ILiveStatusErrorView;", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "getPlayerLiveStatusController", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerStatusController;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "getPreviewClientListWithIdentifier", "", "hostService", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "inject", "livePlayerHostService", "isInit", "", "isPlaying", "livePlayerClientPool", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClientPool;", "registerPlayerEventObserver", "observer", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerEventObserver;", "removePlayerEventObserver", "updatePlayerIdentifier", "newIdentifier", "vqosLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerService extends IService {
    void checkAudioMixedEvent(ILivePlayerClient client);

    ILivePlayerClient createClient(LivePlayerConfig config);

    @Deprecated(message = "兼容历史业务逻辑, 不推荐直接使用, RenderView的创建应该由LivePlayerView来管理")
    IRenderView createRenderView(Context context, IRenderView.RenderViewType renderViewType);

    void destroyClient(ILivePlayerClient client);

    IDnsOptimizer dnsOptimizer();

    @Deprecated(message = "")
    ILivePlayerClient getClientWithIdentifier(String identifier);

    <T> T getConfig(Class<T> type);

    ILiveStatusErrorView getLiveStatusErrorView(Context context, ILivePlayerScene scene);

    ILivePlayerStatusController getPlayerLiveStatusController(AbsLivePlayerView playerView);

    List<ILivePlayerClient> getPreviewClientListWithIdentifier(String identifier);

    ILivePlayerHostService hostService();

    void inject(ILivePlayerHostService livePlayerHostService);

    boolean isInit();

    boolean isPlaying(ILivePlayerScene scene);

    @Deprecated(message = "获取老的ClientPool，已经废弃，不要使用")
    ILivePlayerClientPool livePlayerClientPool();

    void registerPlayerEventObserver(ILivePlayerEventObserver observer);

    void removePlayerEventObserver(ILivePlayerEventObserver observer);

    boolean updatePlayerIdentifier(ILivePlayerClient client, String newIdentifier);

    ILivePlayerVqosLogger vqosLogger();

    /* compiled from: ILivePlayerService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean isPlaying$default(ILivePlayerService iLivePlayerService, ILivePlayerScene iLivePlayerScene, int i, Object obj) {
            ILivePlayerService iLivePlayerService2 = (ILivePlayerService) ZeusTransformUtils.wrapperContextForParams(iLivePlayerService, ILivePlayerService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isPlaying");
            }
            if ((i & 1) != 0) {
                iLivePlayerScene = (ILivePlayerScene) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerScene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return iLivePlayerService2.isPlaying(iLivePlayerScene);
        }
    }
}
