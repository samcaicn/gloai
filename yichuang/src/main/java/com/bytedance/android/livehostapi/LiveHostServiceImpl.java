package com.bytedance.android.livehostapi;

import com.bytedance.android.live.m.d;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostHSFunc;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostMiniApp;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.player.IHostLivePlayerOptions;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostCoinState;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostServiceImpl implements IHostService {
    private IBaseHostService mBaseHostService;

    public LiveHostServiceImpl(IBaseHostService iBaseHostService) {
        this.mBaseHostService = (IBaseHostService) ZeusTransformUtils.wrapperContextForParams(iBaseHostService, IBaseHostService.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostContext appContext() {
        return (IHostContext) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.appContext(), IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostConfig config() {
        return (IHostConfig) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.config(), IHostConfig.class), IHostConfig.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostApp hostApp() {
        return (IHostApp) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostApp(), IHostApp.class), IHostApp.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostMonitor monitor() {
        return (IHostMonitor) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.monitor(), IHostMonitor.class), IHostMonitor.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLog log() {
        return (IHostLog) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.log(), IHostLog.class), IHostLog.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPlugin plugin() {
        return (IHostPlugin) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.plugin(), IHostPlugin.class), IHostPlugin.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWallet wallet() {
        return (IHostWallet) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.wallet(), IHostWallet.class), IHostWallet.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostShare share() {
        return (IHostShare) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.share(), IHostShare.class), IHostShare.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostNetwork network() {
        return (IHostNetwork) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.network(), IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostAction action() {
        return (IHostAction) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.action(), IHostAction.class), IHostAction.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostUser user() {
        return (IHostUser) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.user(), IHostUser.class), IHostUser.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWebView webView() {
        return (IHostWebView) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.webView(), IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostVerify verify() {
        return (IHostVerify) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.verify(), IHostVerify.class), IHostVerify.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostFrescoHelper frescoHelper() {
        return (IHostFrescoHelper) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.frescoHelper(), IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostHSFunc hsHostFunc() {
        return (IHostHSFunc) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hsHostFunc(), IHostHSFunc.class), IHostHSFunc.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostFeed hostFeed() {
        if (this.mBaseHostService.hostFeed() == null) {
            return null;
        }
        return (IHostFeed) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostFeed(), IHostFeed.class), IHostFeed.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostEmoji hostEmoji() {
        return (IHostEmoji) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostEmoji(), IHostEmoji.class), IHostEmoji.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLiveAd hostLiveAd() {
        if (this.mBaseHostService.hostLiveAd() == null) {
            return null;
        }
        return (IHostLiveAd) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostLiveAd(), IHostLiveAd.class), IHostLiveAd.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostWMiniGameInitializer hostWMiniGameInitializer() {
        return (IHostWMiniGameInitializer) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostWMiniGameInitializer(), IHostWMiniGameInitializer.class), IHostWMiniGameInitializer.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPerformanceMonitor hostPerformanceMonitor() {
        if (this.mBaseHostService.hostPerformanceMonitor() == null) {
            return null;
        }
        return (IHostPerformanceMonitor) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostPerformanceMonitor(), IHostPerformanceMonitor.class), IHostPerformanceMonitor.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostBusiness hostBusiness() {
        return (IHostBusiness) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostBusiness(), IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostMiniApp hostMiniApp() {
        return (IHostMiniApp) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.hostMiniApp(), IHostMiniApp.class), IHostMiniApp.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostDouyinIm hostDouyinIm() {
        return this.mBaseHostService.hostDouyinIm();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostAccountAuth account() {
        if (this.mBaseHostService.account() == null) {
            return null;
        }
        return (IHostAccountAuth) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.account(), IHostAccountAuth.class), IHostAccountAuth.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostDouyinOpenSDKAuth douyinOpenSDKAuth() {
        if (this.mBaseHostService.douyinOpenSDKAuth() == null) {
            return null;
        }
        return (IHostDouyinOpenSDKAuth) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.douyinOpenSDKAuth(), IHostDouyinOpenSDKAuth.class), IHostDouyinOpenSDKAuth.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostTokenInjectionAuthWrapper injectAccount() {
        if (this.mBaseHostService.injectAccount() == null) {
            return null;
        }
        return this.mBaseHostService.injectAccount();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostCoinState coinState() {
        return (IHostCoinState) ZeusTransformUtils.preCheckCast(d.a(this.mBaseHostService.coinState(), IHostCoinState.class), IHostCoinState.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLivePlayerOptions hostLivePlayerOptions() {
        return this.mBaseHostService.hostLivePlayerOptions();
    }
}
