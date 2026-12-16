package com.bytedance.android.livesdk.feed.context;

import com.bytedance.android.livehostapi.IHostService;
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
public class FeedHostServiceWrapper implements IHostService {
    IHostService impl;

    public FeedHostServiceWrapper(IHostService iHostService) {
        this.impl = (IHostService) ZeusTransformUtils.wrapperContextForParams(iHostService, IHostService.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostContext appContext() {
        return this.impl.appContext();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostConfig config() {
        return this.impl.config();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostApp hostApp() {
        return this.impl.hostApp();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostMonitor monitor() {
        return this.impl.monitor();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLog log() {
        return this.impl.log();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPlugin plugin() {
        return this.impl.plugin();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWallet wallet() {
        return this.impl.wallet();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostShare share() {
        return this.impl.share();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostNetwork network() {
        return this.impl.network();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostAction action() {
        return this.impl.action();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostUser user() {
        return this.impl.user();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWebView webView() {
        return this.impl.webView();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostVerify verify() {
        return this.impl.verify();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostFrescoHelper frescoHelper() {
        return this.impl.frescoHelper();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostHSFunc hsHostFunc() {
        return this.impl.hsHostFunc();
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostFeed hostFeed() {
        return this.impl.hostFeed();
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostEmoji hostEmoji() {
        return this.impl.hostEmoji();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLiveAd hostLiveAd() {
        return this.impl.hostLiveAd();
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostWMiniGameInitializer hostWMiniGameInitializer() {
        return this.impl.hostWMiniGameInitializer();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPerformanceMonitor hostPerformanceMonitor() {
        return this.impl.hostPerformanceMonitor();
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostBusiness hostBusiness() {
        return this.impl.hostBusiness();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostMiniApp hostMiniApp() {
        return this.impl.hostMiniApp();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostDouyinIm hostDouyinIm() {
        return this.impl.hostDouyinIm();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostAccountAuth account() {
        return this.impl.account();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostDouyinOpenSDKAuth douyinOpenSDKAuth() {
        return this.impl.douyinOpenSDKAuth();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostTokenInjectionAuthWrapper injectAccount() {
        return this.impl.injectAccount();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostCoinState coinState() {
        return this.impl.coinState();
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLivePlayerOptions hostLivePlayerOptions() {
        return this.impl.hostLivePlayerOptions();
    }
}
