package com.bytedance.android.livehostapi.gamelivesdk;

import com.bytedance.android.livehostapi.IHostService;
import com.bytedance.android.livehostapi.business.IGameLiveSDKHost;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostHSFunc;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.business.LiveHostBusinessDummy;
import com.bytedance.android.livehostapi.business.LiveHostEmojiDummy;
import com.bytedance.android.livehostapi.business.LiveHostShareDummy;
import com.bytedance.android.livehostapi.business.LiveHostVerifyDummy;
import com.bytedance.android.livehostapi.business.LiveHostWMiniGameInitializerDummy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.LiveHostConfig;
import com.bytedance.android.livehostapi.foundation.LiveHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.LiveHostNetwork;
import com.bytedance.android.livehostapi.foundation.LiveHostPlugin;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostApp;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostCoinState;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livehostapi.platform.LiveHostContext;
import com.bytedance.android.livehostapi.platform.LiveHostLog;
import com.bytedance.android.livehostapi.platform.LiveHostMonitor;
import com.bytedance.android.livehostapi.platform.LiveHostUser;
import com.bytedance.android.livehostapi.platform.LivePerformanceMonitor;
import com.bytedance.android.livehostapi.platform.base.IBaseHostAction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsGameHostService implements IHostService {
    private IHostAction mHostAction;
    private IHostContext mHostContext = new LiveHostContext();
    private IHostConfig mHostConfig = new LiveHostConfig();
    private IHostNetwork mHostNetwork = new LiveHostNetwork();
    private IHostFrescoHelper mHostFrescoHelper = new LiveHostFrescoHelper();
    private IHostLog mHostLog = new LiveHostLog();
    private IHostMonitor mHostMonitor = new LiveHostMonitor();
    private IHostPerformanceMonitor mHostPerformanceMonitor = new LivePerformanceMonitor();
    private IHostBusiness mHostBusiness = new LiveHostBusinessDummy();
    private IHostEmoji mHostEmoji = new LiveHostEmojiDummy();
    private IHostWMiniGameInitializer mHostWMiniGameInitializer = new LiveHostWMiniGameInitializerDummy();
    private IHostPlugin mHostPlugin = new LiveHostPlugin();
    private IHostShare mHostShare = new LiveHostShareDummy();
    private IHostVerify mHostVerify = new LiveHostVerifyDummy();
    private IHostUser mHostUser = new LiveHostUser();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostAccountAuth account() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public /* bridge */ /* synthetic */ IBaseHostAction action() {
        IBaseHostAction action;
        action = action();
        return action;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostCoinState coinState() {
        return null;
    }

    public abstract IGameLiveSDKHost gameLiveSDKHost();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public /* bridge */ /* synthetic */ IBaseHostApp hostApp() {
        IBaseHostApp hostApp;
        hostApp = hostApp();
        return hostApp;
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostFeed hostFeed() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLiveAd hostLiveAd() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostHSFunc hsHostFunc() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostTokenInjectionAuthWrapper injectAccount() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWallet wallet() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostWebView webView() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostContext appContext() {
        return this.mHostContext;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostConfig config() {
        return this.mHostConfig;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostNetwork network() {
        return this.mHostNetwork;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostFrescoHelper frescoHelper() {
        return this.mHostFrescoHelper;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostLog log() {
        return this.mHostLog;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostMonitor monitor() {
        return this.mHostMonitor;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPerformanceMonitor hostPerformanceMonitor() {
        return this.mHostPerformanceMonitor;
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostBusiness hostBusiness() {
        return this.mHostBusiness;
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostEmoji hostEmoji() {
        return this.mHostEmoji;
    }

    @Override // com.bytedance.android.livehostapi.IHostService, com.bytedance.android.livehostapi.IBaseHostService
    public IHostWMiniGameInitializer hostWMiniGameInitializer() {
        return this.mHostWMiniGameInitializer;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostPlugin plugin() {
        return this.mHostPlugin;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public final IHostShare share() {
        return this.mHostShare;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostVerify verify() {
        return this.mHostVerify;
    }

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    public IHostUser user() {
        return this.mHostUser;
    }
}
