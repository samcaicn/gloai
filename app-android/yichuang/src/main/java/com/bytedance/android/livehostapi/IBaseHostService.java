package com.bytedance.android.livehostapi;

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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IBaseHostService {
    @Deprecated
    IHostAccountAuth account();

    IBaseHostAction action();

    IBaseHostContext appContext();

    IHostCoinState coinState();

    IBaseHostConfig config();

    @Deprecated
    IHostDouyinOpenSDKAuth douyinOpenSDKAuth();

    IBaseHostFrescoHelper frescoHelper();

    IBaseHostApp hostApp();

    IHostBusiness hostBusiness();

    IHostDouyinIm hostDouyinIm();

    IHostEmoji hostEmoji();

    IHostFeed hostFeed();

    IBaseHostLiveAd hostLiveAd();

    IHostLivePlayerOptions hostLivePlayerOptions();

    IHostMiniApp hostMiniApp();

    IBaseHostPerformanceMonitor hostPerformanceMonitor();

    IHostWMiniGameInitializer hostWMiniGameInitializer();

    IBaseHostHSFunc hsHostFunc();

    IHostTokenInjectionAuthWrapper injectAccount();

    IBaseHostLog log();

    IBaseHostMonitor monitor();

    IBaseHostNetwork network();

    IBaseHostPlugin plugin();

    IBaseHostShare share();

    IBaseHostUser user();

    IBaseHostVerify verify();

    IBaseHostWallet wallet();

    IBaseHostWebView webView();
}
