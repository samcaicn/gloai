package com.bytedance.android.livehostapi;

import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostHSFunc;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.business.IHostWMiniGameInitializer;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IHostWebView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostService extends IBaseHostService {
    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostAction action();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostContext appContext();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostConfig config();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostFrescoHelper frescoHelper();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostApp hostApp();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostBusiness hostBusiness();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostEmoji hostEmoji();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostFeed hostFeed();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostLiveAd hostLiveAd();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostPerformanceMonitor hostPerformanceMonitor();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostWMiniGameInitializer hostWMiniGameInitializer();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostHSFunc hsHostFunc();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostLog log();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostMonitor monitor();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostNetwork network();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostPlugin plugin();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostShare share();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostUser user();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostVerify verify();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostWallet wallet();

    @Override // com.bytedance.android.livehostapi.IBaseHostService
    IHostWebView webView();

    /* renamed from: com.bytedance.android.livehostapi.IHostService$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
    }
}
