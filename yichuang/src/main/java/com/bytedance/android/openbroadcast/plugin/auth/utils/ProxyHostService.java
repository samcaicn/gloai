package com.bytedance.android.openbroadcast.plugin.auth.utils;

import com.bytedance.android.livehostapi.IBaseHostService;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostDouyinIm;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostMiniApp;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.android.livehostapi.business.base.IBaseHostHSFunc;
import com.bytedance.android.livehostapi.business.base.IBaseHostLiveAd;
import com.bytedance.android.livehostapi.business.base.IBaseHostShare;
import com.bytedance.android.livehostapi.business.base.IBaseHostVerify;
import com.bytedance.android.livehostapi.business.base.IBaseHostWallet;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostApp;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostContext;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostNetwork;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostPlugin;
import com.bytedance.android.livehostapi.foundation.player.IHostLivePlayerOptions;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostCoinState;
import com.bytedance.android.livehostapi.platform.IHostDouyinOpenSDKAuth;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.base.IBaseHostAction;
import com.bytedance.android.livehostapi.platform.base.IBaseHostConfig;
import com.bytedance.android.livehostapi.platform.base.IBaseHostLog;
import com.bytedance.android.livehostapi.platform.base.IBaseHostMonitor;
import com.bytedance.android.livehostapi.platform.base.IBaseHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.base.IBaseHostUser;
import com.bytedance.android.livehostapi.platform.base.IBaseHostWebView;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.geckox.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ServiceTransformer.kt */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005H\u0097\u0001J\u0011\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0011\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\nH\u0096\u0001J\u0011\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\f0\fH\u0096\u0001J\u0011\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\u000e0\u000eH\u0096\u0001J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0097\u0001J\u0011\u0010\u0011\u001a\n \u0006*\u0004\u0018\u00010\u00120\u0012H\u0096\u0001J\u0011\u0010\u0013\u001a\n \u0006*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J\u0011\u0010\u0015\u001a\n \u0006*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0097\u0001J\u0011\u0010\u0019\u001a\n \u0006*\u0004\u0018\u00010\u001a0\u001aH\u0096\u0001J\u0011\u0010\u001b\u001a\n \u0006*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0097\u0001J\u000b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0097\u0001J\u0011\u0010!\u001a\n \u0006*\u0004\u0018\u00010\"0\"H\u0096\u0001J\u0011\u0010#\u001a\n \u0006*\u0004\u0018\u00010$0$H\u0096\u0001J\u0011\u0010%\u001a\n \u0006*\u0004\u0018\u00010&0&H\u0096\u0001J\u0011\u0010'\u001a\n \u0006*\u0004\u0018\u00010(0(H\u0096\u0001J\u0011\u0010)\u001a\n \u0006*\u0004\u0018\u00010*0*H\u0096\u0001J\u0011\u0010+\u001a\n \u0006*\u0004\u0018\u00010,0,H\u0096\u0001J\u0011\u0010-\u001a\n \u0006*\u0004\u0018\u00010.0.H\u0096\u0001J\u0011\u0010/\u001a\n \u0006*\u0004\u0018\u00010000H\u0096\u0001J\u0011\u00101\u001a\n \u0006*\u0004\u0018\u00010202H\u0096\u0001J\u0011\u00103\u001a\n \u0006*\u0004\u0018\u00010404H\u0096\u0001J\b\u00105\u001a\u000206H\u0016J\u0011\u00107\u001a\n \u0006*\u0004\u0018\u00010808H\u0096\u0001J\u0011\u00109\u001a\n \u0006*\u0004\u0018\u00010:0:H\u0096\u0001J\u0011\u0010;\u001a\n \u0006*\u0004\u0018\u00010<0<H\u0096\u0001¨\u0006="}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/auth/utils/ProxyHostService;", "Lcom/bytedance/android/livehostapi/IBaseHostService;", "origin", "(Lcom/bytedance/android/livehostapi/IBaseHostService;)V", "account", "Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;", "kotlin.jvm.PlatformType", "action", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostAction;", "appContext", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostContext;", "coinState", "Lcom/bytedance/android/livehostapi/platform/IHostCoinState;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostConfig;", "douyinOpenSDKAuth", "Lcom/bytedance/android/livehostapi/platform/IHostDouyinOpenSDKAuth;", "frescoHelper", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostFrescoHelper;", "hostApp", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostApp;", "hostBusiness", "Lcom/bytedance/android/livehostapi/business/IHostBusiness;", "hostDouyinIm", "Lcom/bytedance/android/livehostapi/business/IHostDouyinIm;", "hostEmoji", "Lcom/bytedance/android/livehostapi/business/IHostEmoji;", "hostFeed", "Lcom/bytedance/android/livehostapi/business/IHostFeed;", "hostLiveAd", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostLiveAd;", "hostLivePlayerOptions", "Lcom/bytedance/android/livehostapi/foundation/player/IHostLivePlayerOptions;", "hostMiniApp", "Lcom/bytedance/android/livehostapi/business/IHostMiniApp;", "hostPerformanceMonitor", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostPerformanceMonitor;", "hostWMiniGameInitializer", "Lcom/bytedance/android/livehostapi/business/IHostWMiniGameInitializer;", "hsHostFunc", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostHSFunc;", "injectAccount", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", AppConstants.API_HOST_LOG_PREFIX, "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostLog;", "monitor", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostMonitor;", "network", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostNetwork;", "plugin", "Lcom/bytedance/android/livehostapi/foundation/base/IBaseHostPlugin;", "share", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostShare;", "user", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostUser;", "verify", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostVerify;", "wallet", "Lcom/bytedance/android/livehostapi/business/base/IBaseHostWallet;", "webView", "Lcom/bytedance/android/livehostapi/platform/base/IBaseHostWebView;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ProxyHostService implements IBaseHostService {
    private final /* synthetic */ IBaseHostService $$delegate_0;

    @Deprecated(message = "Deprecated in Java")
    public IHostAccountAuth account() {
        return this.$$delegate_0.account();
    }

    public IBaseHostAction action() {
        return this.$$delegate_0.action();
    }

    public IBaseHostContext appContext() {
        return this.$$delegate_0.appContext();
    }

    public IHostCoinState coinState() {
        return this.$$delegate_0.coinState();
    }

    public IBaseHostConfig config() {
        return this.$$delegate_0.config();
    }

    @Deprecated(message = "Deprecated in Java")
    public IHostDouyinOpenSDKAuth douyinOpenSDKAuth() {
        return this.$$delegate_0.douyinOpenSDKAuth();
    }

    public IBaseHostFrescoHelper frescoHelper() {
        return this.$$delegate_0.frescoHelper();
    }

    public IBaseHostApp hostApp() {
        return this.$$delegate_0.hostApp();
    }

    public IHostBusiness hostBusiness() {
        return this.$$delegate_0.hostBusiness();
    }

    public IHostDouyinIm hostDouyinIm() {
        return this.$$delegate_0.hostDouyinIm();
    }

    public IHostEmoji hostEmoji() {
        return this.$$delegate_0.hostEmoji();
    }

    public IHostFeed hostFeed() {
        return this.$$delegate_0.hostFeed();
    }

    public IBaseHostLiveAd hostLiveAd() {
        return this.$$delegate_0.hostLiveAd();
    }

    public IHostLivePlayerOptions hostLivePlayerOptions() {
        return this.$$delegate_0.hostLivePlayerOptions();
    }

    public IHostMiniApp hostMiniApp() {
        return this.$$delegate_0.hostMiniApp();
    }

    public IBaseHostPerformanceMonitor hostPerformanceMonitor() {
        return this.$$delegate_0.hostPerformanceMonitor();
    }

    public IHostWMiniGameInitializer hostWMiniGameInitializer() {
        return this.$$delegate_0.hostWMiniGameInitializer();
    }

    public IBaseHostHSFunc hsHostFunc() {
        return this.$$delegate_0.hsHostFunc();
    }

    public IHostTokenInjectionAuthWrapper injectAccount() {
        return this.$$delegate_0.injectAccount();
    }

    public IBaseHostLog log() {
        return this.$$delegate_0.log();
    }

    public IBaseHostMonitor monitor() {
        return this.$$delegate_0.monitor();
    }

    public IBaseHostNetwork network() {
        return this.$$delegate_0.network();
    }

    public IBaseHostPlugin plugin() {
        return this.$$delegate_0.plugin();
    }

    public IBaseHostShare share() {
        return this.$$delegate_0.share();
    }

    public IBaseHostVerify verify() {
        return this.$$delegate_0.verify();
    }

    public IBaseHostWallet wallet() {
        return this.$$delegate_0.wallet();
    }

    public IBaseHostWebView webView() {
        return this.$$delegate_0.webView();
    }

    public ProxyHostService(IBaseHostService iBaseHostService) {
        l.e(iBaseHostService, "origin");
        this.$$delegate_0 = iBaseHostService;
    }

    public IBaseHostUser user() {
        return LiveDefaultUser.INSTANCE;
    }
}
