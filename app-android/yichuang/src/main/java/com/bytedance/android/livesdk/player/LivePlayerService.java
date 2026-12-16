package com.bytedance.android.livesdk.player;

import android.content.Context;
import com.bytedance.android.live.livepullstream.api.ILiveStatusErrorView;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.live.room.IDnsOptimizer;
import com.bytedance.android.livesdk.player.dns.DnsOptimizerImpl;
import com.bytedance.android.livesdk.player.monitor.LivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.DefaultPlayerBaseHostService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerStatusController;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientContext;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerStatusController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.KeepSurfaceTextureRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LivePlayerService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0010\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010.\u001a\u00020/H\u0016J\u0012\u00100\u001a\u0004\u0018\u00010\u001c2\u0006\u00101\u001a\u00020\u0005H\u0016J!\u00102\u001a\u0002H3\"\u0004\b\u0000\u001032\f\u00104\u001a\b\u0012\u0004\u0012\u0002H305H\u0016¢\u0006\u0002\u00106J\u001a\u00107\u001a\u0002082\u0006\u0010)\u001a\u00020*2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0016J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001c0@2\u0006\u00101\u001a\u00020\u0005H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010A\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010B\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010C\u001a\u00020\u0016H\u0016J\u0012\u0010D\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\u0012\u0010E\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010F\u001a\u00020GH\u0016J\u0010\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0010\u0010J\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u0011H\u0016J\u0018\u0010K\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u0005H\u0016J\b\u0010M\u001a\u00020NH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR!\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerService;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "()V", "clientPool", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/livesdk/player/IClientReference;", "defaultBaseHostService", "Lcom/bytedance/android/livesdkapi/roomplayer/DefaultPlayerBaseHostService;", "dnsOptimize", "Lcom/bytedance/android/livesdk/player/dns/DnsOptimizerImpl;", "getDnsOptimize", "()Lcom/bytedance/android/livesdk/player/dns/DnsOptimizerImpl;", "dnsOptimize$delegate", "Lkotlin/Lazy;", "eventObserver", "Ljava/util/HashSet;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerEventObserver;", "Lkotlin/collections/HashSet;", "getEventObserver", "()Ljava/util/HashSet;", "firstPlayer", "", "hostService", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerHostService;", "checkAudioMixedEvent", "", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "clearMapNullClient", "clientIsPreviewUse", "createCacheKeyV1", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "createCacheKeyV2", "createClient", "createClientReference", "createClientV1", "createClientV2", "createRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "context", "Landroid/content/Context;", "renderViewType", "Lcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;", "destroyClient", "dnsOptimizer", "Lcom/bytedance/android/live/room/IDnsOptimizer;", "getClientWithIdentifier", "identifier", "getConfig", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "getLiveStatusErrorView", "Lcom/bytedance/android/live/livepullstream/api/ILiveStatusErrorView;", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "getPlayerLiveStatusController", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerStatusController;", "playerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "getPreviewClientListWithIdentifier", "", "inject", "innerCreatePlayerClient", "isInit", "isInnerClient", "isPlaying", "livePlayerClientPool", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClientPool;", "registerPlayerEventObserver", "observer", "removePlayerEventObserver", "updatePlayerIdentifier", "newIdentifier", "vqosLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerService implements ILivePlayerService {
    private static ILivePlayerHostService hostService;
    public static final LivePlayerService INSTANCE = new LivePlayerService();
    private static final kotlin.g dnsOptimize$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private static final HashSet<ILivePlayerEventObserver> eventObserver = new HashSet<>();
    private static boolean firstPlayer = true;
    private static final ConcurrentHashMap<String, IClientReference> clientPool = new ConcurrentHashMap<>();
    private static final DefaultPlayerBaseHostService defaultBaseHostService = new DefaultPlayerBaseHostService();

    private final DnsOptimizerImpl getDnsOptimize() {
        return (DnsOptimizerImpl) ZeusTransformUtils.preCheckCast(dnsOptimize$delegate.a(), DnsOptimizerImpl.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private LivePlayerService() {
    }

    /* compiled from: LivePlayerService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/dns/DnsOptimizerImpl;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<DnsOptimizerImpl> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsOptimizerImpl invoke() {
            return new DnsOptimizerImpl();
        }
    }

    public final HashSet<ILivePlayerEventObserver> getEventObserver() {
        return eventObserver;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void inject(ILivePlayerHostService hostService2) {
        ILivePlayerHostService iLivePlayerHostService = (ILivePlayerHostService) ZeusTransformUtils.wrapperContextForParams(hostService2, ILivePlayerHostService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerHostService, "hostService");
        if (kotlin.jvm.internal.l.a(hostService, iLivePlayerHostService)) {
            return;
        }
        hostService = iLivePlayerHostService;
        TTLivePlayerLicenseManager.a.a(iLivePlayerHostService);
        PlayerALogger.d("inject  ILivePlayerHostHostService@" + iLivePlayerHostService);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClient createClient(LivePlayerConfig config) {
        kotlin.jvm.internal.l.e(config, MetadataParser.ParserState.START_CONFIG);
        ILivePlayerHostService iLivePlayerHostService = hostService;
        com.bytedance.android.livesdk.player.utils.g.a(iLivePlayerHostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iLivePlayerHostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        if (!((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2()) {
            return createClientV1(config);
        }
        return createClientV2(config);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
    
        if (com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r6, com.bytedance.android.livesdk.player.State.Released.class) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ce, code lost:
    
        if (((com.bytedance.android.livesdk.player.State.Preparing) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, com.bytedance.android.livesdk.player.State.Preparing.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFirstFrame() == false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient createClientV2(com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r11) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerService.createClientV2(com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig):com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient");
    }

    private final String createCacheKeyV2(LivePlayerConfig config) {
        if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(config.getIdentifier(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("@T", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
            return config.getIdentifier();
        }
        return config.getIdentifier() + "@T[" + System.currentTimeMillis() + ']';
    }

    private final ILivePlayerClient createClientV1(LivePlayerConfig config) {
        String createCacheKeyV1 = createCacheKeyV1(config);
        ConcurrentHashMap<String, IClientReference> concurrentHashMap = clientPool;
        IClientReference iClientReference = (IClientReference) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(createCacheKeyV1), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerClient a2 = iClientReference != null ? iClientReference.getA() : null;
        if (a2 != null) {
            return a2;
        }
        config.setIdentifier(createCacheKeyV1);
        ILivePlayerClient innerCreatePlayerClient = innerCreatePlayerClient(config);
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(createCacheKeyV1, new ClientReference(innerCreatePlayerClient));
        IPlayerLogger livePlayerOuterLogger = innerCreatePlayerClient.getLivePlayerOuterLogger();
        if (livePlayerOuterLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "add client to client pool", null, false, 6, null);
        }
        return innerCreatePlayerClient;
    }

    private final String createCacheKeyV1(LivePlayerConfig config) {
        if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(config.getIdentifier(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(":", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
            return config.getIdentifier();
        }
        return config.getScene().getScene() + ':' + config.getIdentifier();
    }

    private final ILivePlayerClient innerCreatePlayerClient(LivePlayerConfig config) {
        LivePlayerClient livePlayerClient;
        if (o.a[config.getType().ordinal()] == 1) {
            livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(new LiveFirstShowPlayerClient(config), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            livePlayerClient = new LivePlayerClient(config);
        }
        if (firstPlayer) {
            livePlayerClient.getOuterPlayerContext().setColdFirstPlayer(true);
            firstPlayer = false;
        }
        return (ILivePlayerClient) ZeusTransformUtils.preCheckCast(livePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void destroyClient(ILivePlayerClient client) {
        IPlayerLogger livePlayerOuterLogger;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerClient, "client");
        if (((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2()) {
            return;
        }
        String identifier = iLivePlayerClient.identifier();
        ConcurrentHashMap<String, IClientReference> concurrentHashMap = clientPool;
        IClientReference iClientReference = (IClientReference) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(identifier), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (kotlin.jvm.internal.l.a(iClientReference != null ? iClientReference.getA() : null, iLivePlayerClient)) {
            if (!(concurrentHashMap.remove(identifier) != null) || (livePlayerOuterLogger = iLivePlayerClient.getLivePlayerOuterLogger()) == null) {
                return;
            }
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "remove client from client pool", null, false, 6, null);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public IRenderView createRenderView(Context context, IRenderView.RenderViewType renderViewType) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        kotlin.jvm.internal.l.e(renderViewType, "renderViewType");
        int i = o.b[renderViewType.ordinal()];
        if (i == 1) {
            return (IRenderView) ZeusTransformUtils.preCheckCast(new KeepSurfaceTextureRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (i == 2) {
            return (IRenderView) ZeusTransformUtils.preCheckCast(new SurfaceRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return (IRenderView) ZeusTransformUtils.preCheckCast(new TextureRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void clearMapNullClient() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(clientPool, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((IClientReference) ZeusTransformUtils.preCheckCast(entry.getValue(), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(kotlin.collections.s.l((Iterable) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).keySet(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it2.hasNext()) {
            clientPool.remove((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean isPlaying(ILivePlayerScene scene) {
        Collection<IClientReference> values = clientPool.values();
        kotlin.jvm.internal.l.c(values, "clientPool.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            ILivePlayerClient a2 = ((IClientReference) ZeusTransformUtils.preCheckCast(it.next(), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
            if (a2 != null) {
                if (scene != null) {
                    if (kotlin.jvm.internal.l.a(scene, a2.context().getUseScene()) && a2.isPlaying()) {
                        return true;
                    }
                } else if (a2.isPlaying()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClient getClientWithIdentifier(String identifier) {
        String identifier2;
        LivePlayerClientContext context;
        kotlin.jvm.internal.l.e(identifier, "identifier");
        Collection<IClientReference> values = clientPool.values();
        kotlin.jvm.internal.l.c(values, "clientPool.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            ILivePlayerScene iLivePlayerScene = null;
            if (!it.hasNext()) {
                return null;
            }
            IClientReference iClientReference = (IClientReference) ZeusTransformUtils.preCheckCast(it.next(), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ILivePlayerClient a2 = iClientReference.getA();
            if (a2 != null && (identifier2 = a2.identifier()) != null && kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(identifier2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(identifier, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                LivePlayerService livePlayerService = INSTANCE;
                ILivePlayerClient a3 = iClientReference.getA();
                if (a3 != null && (context = a3.context()) != null) {
                    iLivePlayerScene = context.getCreateScene();
                }
                if (!livePlayerService.isInnerClient(iLivePlayerScene)) {
                    return iClientReference.getA();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public List<ILivePlayerClient> getPreviewClientListWithIdentifier(String identifier) {
        String identifier2;
        ILivePlayerClient a2;
        LivePlayerClientContext context;
        kotlin.jvm.internal.l.e(identifier, "identifier");
        ArrayList arrayList = new ArrayList();
        Collection<IClientReference> values = clientPool.values();
        kotlin.jvm.internal.l.c(values, "clientPool.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            IClientReference iClientReference = (IClientReference) ZeusTransformUtils.preCheckCast(it.next(), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ILivePlayerClient a3 = iClientReference.getA();
            if (a3 != null && (identifier2 = a3.identifier()) != null) {
                ILivePlayerScene iLivePlayerScene = null;
                if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(identifier2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(identifier, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
                    LivePlayerService livePlayerService = INSTANCE;
                    ILivePlayerClient a4 = iClientReference.getA();
                    if (a4 != null && (context = a4.context()) != null) {
                        iLivePlayerScene = context.getCreateScene();
                    }
                    if (!livePlayerService.isInnerClient(iLivePlayerScene) && (a2 = iClientReference.getA()) != null) {
                        arrayList.add(a2);
                    }
                }
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean updatePlayerIdentifier(ILivePlayerClient client, String newIdentifier) {
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerClient, "client");
        kotlin.jvm.internal.l.e(newIdentifier, "newIdentifier");
        Iterator<Map.Entry<String, IClientReference>> it = clientPool.entrySet().iterator();
        String str = "";
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (kotlin.jvm.internal.l.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), newIdentifier)) {
                return false;
            }
            if (kotlin.jvm.internal.l.a(((IClientReference) ZeusTransformUtils.preCheckCast(entry.getValue(), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA(), iLivePlayerClient)) {
                Object key = entry.getKey();
                kotlin.jvm.internal.l.c(key, "entry.key");
                str = (String) ZeusTransformUtils.preCheckCast(key, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            return false;
        }
        ConcurrentHashMap<String, IClientReference> concurrentHashMap = clientPool;
        concurrentHashMap.remove(str);
        iLivePlayerClient.updateIdentifier(newIdentifier);
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(newIdentifier, createClientReference(iLivePlayerClient));
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void checkAudioMixedEvent(ILivePlayerClient client) {
        LiveMixedAudioChecker.a((ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerVqosLogger vqosLogger() {
        return (ILivePlayerVqosLogger) ZeusTransformUtils.preCheckCast(LivePlayerVqosLogger.a.a(), ILivePlayerVqosLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean clientIsPreviewUse(ILivePlayerClient client) {
        if (((ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return true;
        }
        return !isInnerClient(r3.context().getUseScene());
    }

    private final boolean isInnerClient(ILivePlayerScene scene) {
        return kotlin.jvm.internal.l.a(scene, ILivePlayerScene.INSTANCE.innerDraw());
    }

    private final IClientReference createClientReference(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return ((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2() ? (IClientReference) ZeusTransformUtils.preCheckCast(new WeakClientReference(iLivePlayerClient2), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (IClientReference) ZeusTransformUtils.preCheckCast(new ClientReference(iLivePlayerClient2), IClientReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerStatusController getPlayerLiveStatusController(AbsLivePlayerView playerView) {
        kotlin.jvm.internal.l.e(playerView, "playerView");
        return (ILivePlayerStatusController) ZeusTransformUtils.preCheckCast(new LivePlayerStatusController(playerView), ILivePlayerStatusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerClientPool livePlayerClientPool() {
        return (ILivePlayerClientPool) ZeusTransformUtils.preCheckCast(LivePlayerClientPool.INSTANCE, ILivePlayerClientPool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public boolean isInit() {
        ILivePlayerHostService iLivePlayerHostService = hostService;
        return (iLivePlayerHostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iLivePlayerHostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null) != null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILivePlayerHostService hostService() {
        return hostService;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public <T> T getConfig(Class<T> type) {
        kotlin.jvm.internal.l.e(type, "type");
        ILivePlayerHostService iLivePlayerHostService = hostService;
        T t = iLivePlayerHostService != null ? (T) iLivePlayerHostService.getConfig(type) : null;
        return t != null ? t : (T) defaultBaseHostService.getConfig(type);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public ILiveStatusErrorView getLiveStatusErrorView(Context context, ILivePlayerScene scene) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        return (ILiveStatusErrorView) ZeusTransformUtils.preCheckCast(new LiveStatusErrorView(context2, scene), ILiveStatusErrorView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public IDnsOptimizer dnsOptimizer() {
        return (IDnsOptimizer) ZeusTransformUtils.preCheckCast(getDnsOptimize(), IDnsOptimizer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void registerPlayerEventObserver(ILivePlayerEventObserver observer) {
        ILivePlayerEventObserver iLivePlayerEventObserver = (ILivePlayerEventObserver) ZeusTransformUtils.wrapperContextForParams(observer, ILivePlayerEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerEventObserver, "observer");
        eventObserver.add(iLivePlayerEventObserver);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService
    public void removePlayerEventObserver(ILivePlayerEventObserver observer) {
        ILivePlayerEventObserver iLivePlayerEventObserver = (ILivePlayerEventObserver) ZeusTransformUtils.wrapperContextForParams(observer, ILivePlayerEventObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(iLivePlayerEventObserver, "observer");
        eventObserver.remove(iLivePlayerEventObserver);
    }
}
