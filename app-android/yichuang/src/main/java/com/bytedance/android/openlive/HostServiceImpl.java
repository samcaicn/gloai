package com.bytedance.android.openlive;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.IBaseHostService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostHSFunc;
import com.bytedance.android.livehostapi.business.IHostMiniApp;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.android.livehostapi.business.LiveHostBusinessDummy;
import com.bytedance.android.livehostapi.business.LiveHostEmojiDummy;
import com.bytedance.android.livehostapi.business.LiveHostMiniAppDummy;
import com.bytedance.android.livehostapi.business.LiveHostVerifyDummy;
import com.bytedance.android.livehostapi.business.LiveHostWMiniGameInitializerDummy;
import com.bytedance.android.livehostapi.business.base.IBaseHostHSFunc;
import com.bytedance.android.livehostapi.business.base.IBaseHostLiveAd;
import com.bytedance.android.livehostapi.business.base.IBaseHostShare;
import com.bytedance.android.livehostapi.business.base.IBaseHostVerify;
import com.bytedance.android.livehostapi.business.base.IBaseHostWallet;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.LiveHostConfig;
import com.bytedance.android.livehostapi.foundation.LiveHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.LiveHostNetwork;
import com.bytedance.android.livehostapi.foundation.LiveHostPlugin;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostApp;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostContext;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostNetwork;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostPlugin;
import com.bytedance.android.livehostapi.foundation.player.IHostLivePlayerOptions;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostCoinState;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livehostapi.platform.LiveHostApp;
import com.bytedance.android.livehostapi.platform.LiveHostCommerceServiceImpl;
import com.bytedance.android.livehostapi.platform.LiveHostLog;
import com.bytedance.android.livehostapi.platform.LiveHostMonitor;
import com.bytedance.android.livehostapi.platform.LiveHostUser;
import com.bytedance.android.livehostapi.platform.base.IBaseHostAction;
import com.bytedance.android.livehostapi.platform.base.IBaseHostConfig;
import com.bytedance.android.livehostapi.platform.base.IBaseHostLog;
import com.bytedance.android.livehostapi.platform.base.IBaseHostMonitor;
import com.bytedance.android.livehostapi.platform.base.IBaseHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.base.IBaseHostUser;
import com.bytedance.android.livehostapi.platform.base.IBaseHostWebView;
import com.bytedance.android.livehostapi.wrap.AbsHostCoinState;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openlive.platform.ExternalLiveHostContext;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HostServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001:\u0001UB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u00103\u001a\u0004\u0018\u00010\nH\u0016J\n\u00104\u001a\u0004\u0018\u00010\fH\u0016J\n\u00105\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u00106\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u00107\u001a\u0004\u0018\u00010\u0014H\u0016J\n\u00108\u001a\u0004\u0018\u000109H\u0016J\n\u0010:\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010;\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010<\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010=\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010>\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010?\u001a\u0004\u0018\u00010@H\u0016J\n\u0010A\u001a\u0004\u0018\u00010BH\u0016J\n\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020FH\u0016J\n\u0010G\u001a\u0004\u0018\u00010\"H\u0016J\n\u0010H\u001a\u0004\u0018\u00010.H\u0016J\n\u0010I\u001a\u0004\u0018\u00010JH\u0016J\n\u0010K\u001a\u0004\u0018\u00010(H\u0016J\n\u0010L\u001a\u0004\u0018\u00010\u001cH\u0016J\n\u0010M\u001a\u0004\u0018\u00010\u001eH\u0016J\n\u0010N\u001a\u0004\u0018\u00010 H\u0016J\n\u0010O\u001a\u0004\u0018\u00010$H\u0016J\n\u0010P\u001a\u0004\u0018\u00010&H\u0016J\n\u0010Q\u001a\u0004\u0018\u00010*H\u0016J\n\u0010R\u001a\u0004\u0018\u00010,H\u0016J\n\u0010S\u001a\u0004\u0018\u000100H\u0016J\n\u0010T\u001a\u0004\u0018\u000102H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/bytedance/android/openlive/HostServiceImpl;", "Lcom/bytedance/android/livehostapi/IBaseHostService;", "liveContext", "Lcom/bytedance/android/openlive/LiveContext;", "(Lcom/bytedance/android/openlive/LiveContext;)V", "douyinImDummy", "Lcom/bytedance/android/livehostapi/business/IHostDouyinIm;", "liveHostMiniAppDummy", "Lcom/bytedance/android/livehostapi/business/LiveHostMiniAppDummy;", "mHostAccountAuth", "Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;", "mHostAction", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostAction;", "mHostApp", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostApp;", "mHostBusiness", "Lcom/bytedance/android/livehostapi/business/IHostBusiness;", "mHostCoinState", "Lcom/bytedance/android/livehostapi/platform/IHostCoinState;", "mHostConfig", "Lcom/bytedance/android/livehostapi/platform/IHostConfig;", "mHostContext", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostContext;", "mHostEmoji", "Lcom/bytedance/android/livehostapi/business/IHostEmoji;", "mHostFrescoHelper", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper;", "mHostLog", "Lcom/bytedance/android/livehostapi/platform/IHostLog;", "mHostMonitor", "Lcom/bytedance/android/livehostapi/platform/IHostMonitor;", "mHostNetwork", "Lcom/bytedance/android/livehostapi/foundation/IHostNetwork;", "mHostPerformanceMonitor", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostPerformanceMonitor;", "mHostPlugin", "Lcom/bytedance/android/livehostapi/foundation/IHostPlugin;", "mHostShare", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostShare;", "mHostTokenInjectionAuth", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "mHostUser", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostUser;", "mHostVerify", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostVerify;", "mHostWMiniGameInitializer", "Lcom/bytedance/android/livehostapi/business/IHostWMiniGameInitializer;", "mHostWallet", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostWallet;", "mHostWebView", "Lcom/bytedance/android/livehostapi/platform/IHostWebView;", "account", "action", "appContext", "coinState", MetadataParser.ParserState.START_CONFIG, "douyinOpenSDKAuth", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth;", "frescoHelper", "hostApp", "hostBusiness", "hostDouyinIm", "hostEmoji", "hostFeed", "Lcom/bytedance/android/livehostapi/business/IHostFeed;", "hostLiveAd", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostLiveAd;", "hostLivePlayerOptions", "Lcom/bytedance/android/livehostapi/foundation/player/IHostLivePlayerOptions;", "hostMiniApp", "Lcom/bytedance/android/livehostapi/business/IHostMiniApp;", "hostPerformanceMonitor", "hostWMiniGameInitializer", "hsHostFunc", "Lcom/bytedance/android/livehostapi/business/IHostHSFunc;", "injectAccount", AppConstants.API_HOST_LOG_PREFIX, "monitor", "network", "plugin", "share", "user", "verify", "wallet", "webView", "LiveHostAppWrapper", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HostServiceImpl implements IBaseHostService {
    private IHostDouyinIm douyinImDummy;
    private final LiveHostMiniAppDummy liveHostMiniAppDummy;
    private IHostAccountAuth mHostAccountAuth;
    private IBaseHostAction mHostAction;
    private IBaseHostApp mHostApp;
    private IHostBusiness mHostBusiness;
    private IHostCoinState mHostCoinState;
    private IHostConfig mHostConfig;
    private IBaseHostContext mHostContext;
    private IHostEmoji mHostEmoji;
    private IHostFrescoHelper mHostFrescoHelper;
    private IHostLog mHostLog;
    private IHostMonitor mHostMonitor;
    private IHostNetwork mHostNetwork;
    private IBaseHostPerformanceMonitor mHostPerformanceMonitor;
    private IHostPlugin mHostPlugin;
    private IBaseHostShare mHostShare;
    private IHostTokenInjectionAuthWrapper mHostTokenInjectionAuth;
    private IBaseHostUser mHostUser;
    private IBaseHostVerify mHostVerify;
    private IHostWMiniGameInitializer mHostWMiniGameInitializer;
    private IBaseHostWallet mHostWallet;
    private IHostWebView mHostWebView;

    public IHostDouyinOpenSDKAuth douyinOpenSDKAuth() {
        return null;
    }

    public IHostFeed hostFeed() {
        return null;
    }

    public IBaseHostLiveAd hostLiveAd() {
        return null;
    }

    public IHostLivePlayerOptions hostLivePlayerOptions() {
        return null;
    }

    public IHostHSFunc hsHostFunc() {
        return null;
    }

    public HostServiceImpl(LiveContext liveContext) {
        l.d(liveContext, "liveContext");
        this.liveHostMiniAppDummy = new LiveHostMiniAppDummy();
        this.mHostContext = (IBaseHostContext) ZeusTransformUtils.preCheckCast(new ExternalLiveHostContext(liveContext), IBaseHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostApp = (IBaseHostApp) ZeusTransformUtils.preCheckCast(new LiveHostAppWrapper(liveContext), IBaseHostApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostWallet = (IBaseHostWallet) ZeusTransformUtils.preCheckCast(liveContext.getWallet(), IBaseHostWallet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostUser = (IBaseHostUser) ZeusTransformUtils.preCheckCast(new LiveHostUser(), IBaseHostUser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostConfig = (IHostConfig) ZeusTransformUtils.preCheckCast(new LiveHostConfig(), IHostConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostMonitor = (IHostMonitor) ZeusTransformUtils.preCheckCast(new LiveHostMonitor(), IHostMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostAction = (IBaseHostAction) ZeusTransformUtils.preCheckCast(liveContext.get$localAction(), IBaseHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostWebView webView = liveContext.getWebView();
        this.mHostWebView = webView;
        e.a(IHostWebView.class, (IService) ZeusTransformUtils.preCheckCast(webView, IService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.mHostLog = (IHostLog) ZeusTransformUtils.preCheckCast(new LiveHostLog(), IHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(new LiveHostNetwork(), IHostNetwork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LiveHostCommerceServiceImpl.registerLiveHostCommerceService();
        this.mHostShare = (IBaseHostShare) ZeusTransformUtils.preCheckCast(liveContext.getShare(), IBaseHostShare.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostVerify = (IBaseHostVerify) ZeusTransformUtils.preCheckCast(new LiveHostVerifyDummy(), IBaseHostVerify.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostFrescoHelper = (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(new LiveHostFrescoHelper(), IHostFrescoHelper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostEmoji = (IHostEmoji) ZeusTransformUtils.preCheckCast(new LiveHostEmojiDummy(), IHostEmoji.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostWMiniGameInitializer = (IHostWMiniGameInitializer) ZeusTransformUtils.preCheckCast(new LiveHostWMiniGameInitializerDummy(), IHostWMiniGameInitializer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostBusiness = (IHostBusiness) ZeusTransformUtils.preCheckCast(new LiveHostBusinessDummy(), IHostBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostAccountAuth = liveContext.getAccountAuth();
        this.mHostTokenInjectionAuth = liveContext.get$localAuth();
        this.mHostCoinState = (IHostCoinState) ZeusTransformUtils.preCheckCast(new AbsHostCoinState(), IHostCoinState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHostPlugin = (IHostPlugin) ZeusTransformUtils.preCheckCast(new LiveHostPlugin(), IHostPlugin.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: config, reason: collision with other method in class */
    public /* synthetic */ IBaseHostConfig m48config() {
        return (IBaseHostConfig) ZeusTransformUtils.preCheckCast(getMHostConfig(), IBaseHostConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: frescoHelper, reason: collision with other method in class */
    public /* synthetic */ IBaseHostFrescoHelper m49frescoHelper() {
        return (IBaseHostFrescoHelper) ZeusTransformUtils.preCheckCast(getMHostFrescoHelper(), IBaseHostFrescoHelper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: hsHostFunc, reason: collision with other method in class */
    public /* synthetic */ IBaseHostHSFunc m50hsHostFunc() {
        return (IBaseHostHSFunc) ZeusTransformUtils.preCheckCast(hsHostFunc(), IBaseHostHSFunc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: log, reason: collision with other method in class */
    public /* synthetic */ IBaseHostLog m51log() {
        return (IBaseHostLog) ZeusTransformUtils.preCheckCast(getMHostLog(), IBaseHostLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: monitor, reason: collision with other method in class */
    public /* synthetic */ IBaseHostMonitor m52monitor() {
        return (IBaseHostMonitor) ZeusTransformUtils.preCheckCast(getMHostMonitor(), IBaseHostMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: network, reason: collision with other method in class */
    public /* synthetic */ IBaseHostNetwork m53network() {
        return (IBaseHostNetwork) ZeusTransformUtils.preCheckCast(getMHostNetwork(), IBaseHostNetwork.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: plugin, reason: collision with other method in class */
    public /* synthetic */ IBaseHostPlugin m54plugin() {
        return (IBaseHostPlugin) ZeusTransformUtils.preCheckCast(getMHostPlugin(), IBaseHostPlugin.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: webView, reason: collision with other method in class */
    public /* synthetic */ IBaseHostWebView m55webView() {
        return (IBaseHostWebView) ZeusTransformUtils.preCheckCast(getMHostWebView(), IBaseHostWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: HostServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/bytedance/android/openlive/HostServiceImpl$LiveHostAppWrapper;", "Lcom/bytedance/android/livehostapi/platform/LiveHostApp;", "liveContext", "Lcom/bytedance/android/openlive/LiveContext;", "(Lcom/bytedance/android/openlive/LiveContext;)V", "getLiveContext", "()Lcom/bytedance/android/openlive/LiveContext;", "setLiveContext", "getHostActivity", "Ljava/lang/Class;", "type", "", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class LiveHostAppWrapper extends LiveHostApp {
        private LiveContext liveContext;

        public LiveHostAppWrapper(LiveContext liveContext) {
            l.d(liveContext, "liveContext");
            this.liveContext = liveContext;
        }

        public final LiveContext getLiveContext() {
            return this.liveContext;
        }

        public final void setLiveContext(LiveContext liveContext) {
            l.d(liveContext, "<set-?>");
            this.liveContext = liveContext;
        }

        public Class<?> getHostActivity(int type) {
            return this.liveContext.getHostActivity(type);
        }
    }

    /* renamed from: appContext, reason: from getter */
    public IBaseHostContext getMHostContext() {
        return this.mHostContext;
    }

    /* renamed from: config, reason: from getter */
    public IHostConfig getMHostConfig() {
        return this.mHostConfig;
    }

    /* renamed from: hostApp, reason: from getter */
    public IBaseHostApp getMHostApp() {
        return this.mHostApp;
    }

    /* renamed from: monitor, reason: from getter */
    public IHostMonitor getMHostMonitor() {
        return this.mHostMonitor;
    }

    /* renamed from: log, reason: from getter */
    public IHostLog getMHostLog() {
        return this.mHostLog;
    }

    /* renamed from: coinState, reason: from getter */
    public IHostCoinState getMHostCoinState() {
        return this.mHostCoinState;
    }

    /* renamed from: plugin, reason: from getter */
    public IHostPlugin getMHostPlugin() {
        return this.mHostPlugin;
    }

    /* renamed from: wallet, reason: from getter */
    public IBaseHostWallet getMHostWallet() {
        return this.mHostWallet;
    }

    /* renamed from: share, reason: from getter */
    public IBaseHostShare getMHostShare() {
        return this.mHostShare;
    }

    public IHostMiniApp hostMiniApp() {
        return (IHostMiniApp) ZeusTransformUtils.preCheckCast(this.liveHostMiniAppDummy, IHostMiniApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: hostDouyinIm, reason: from getter */
    public IHostDouyinIm getDouyinImDummy() {
        return this.douyinImDummy;
    }

    /* renamed from: network, reason: from getter */
    public IHostNetwork getMHostNetwork() {
        return this.mHostNetwork;
    }

    /* renamed from: action, reason: from getter */
    public IBaseHostAction getMHostAction() {
        return this.mHostAction;
    }

    /* renamed from: user, reason: from getter */
    public IBaseHostUser getMHostUser() {
        return this.mHostUser;
    }

    /* renamed from: webView, reason: from getter */
    public IHostWebView getMHostWebView() {
        return this.mHostWebView;
    }

    /* renamed from: verify, reason: from getter */
    public IBaseHostVerify getMHostVerify() {
        return this.mHostVerify;
    }

    /* renamed from: frescoHelper, reason: from getter */
    public IHostFrescoHelper getMHostFrescoHelper() {
        return this.mHostFrescoHelper;
    }

    /* renamed from: hostEmoji, reason: from getter */
    public IHostEmoji getMHostEmoji() {
        return this.mHostEmoji;
    }

    /* renamed from: hostWMiniGameInitializer, reason: from getter */
    public IHostWMiniGameInitializer getMHostWMiniGameInitializer() {
        return this.mHostWMiniGameInitializer;
    }

    /* renamed from: hostPerformanceMonitor, reason: from getter */
    public IBaseHostPerformanceMonitor getMHostPerformanceMonitor() {
        return this.mHostPerformanceMonitor;
    }

    /* renamed from: hostBusiness, reason: from getter */
    public IHostBusiness getMHostBusiness() {
        return this.mHostBusiness;
    }

    /* renamed from: account, reason: from getter */
    public IHostAccountAuth getMHostAccountAuth() {
        return this.mHostAccountAuth;
    }

    /* renamed from: injectAccount, reason: from getter */
    public IHostTokenInjectionAuthWrapper getMHostTokenInjectionAuth() {
        return this.mHostTokenInjectionAuth;
    }
}
