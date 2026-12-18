package com.bytedance.android.livehostapi.wrap;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.AbsLiveAppInfo;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.a_.a;
import com.bytedance.android.live.m.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.callback.TicketCallback;
import com.bytedance.android.livehostapi.foundation.depend.HostBoeParams;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsHostContext implements IHostContext {
    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String ecHostAppId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean enableLynxProfileAB() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String gameId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String gameName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public Map<String, String> getExtraParams() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public Pair<String, String> getFreeFlowModel() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public <T> T getSetting(String str, T t) {
        return t;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public int hostAppId() {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean isSettingEnableForTargetKey(String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public int liveId() {
        return 1;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public void refreshClientABTestValues() {
    }

    public AbsHostContext() {
        e.a((Class<IService>) IHostContext.class, (IService) ZeusTransformUtils.preCheckCast(d.a(this, IHostContext.class), IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public Context context() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getVersionCode() {
        return String.valueOf(BDLiveSdk.getAppInfo().versionCode());
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getChannel() {
        return BDLiveSdk.getAppInfo().channel();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getServerDeviceId() {
        return DeviceRegisterManager.getDeviceId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getPackageName() {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean isLocalTest() {
        return "local_test".equalsIgnoreCase(BDLiveSdk.getAppInfo().channel());
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public int appId() {
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        if (ZeusTransformUtils.instanceOf(appInfo, AbsLiveAppInfo.class)) {
            return ((AbsLiveAppInfo) ZeusTransformUtils.preCheckCast(appInfo, AbsLiveAppInfo.class, "com.byted.broadcast.lite")).webcastId();
        }
        return appInfo.appId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String appName() {
        return BDLiveSdk.getAppInfo().appName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public int appIcon() {
        return BDLiveSdk.getAppInfo().appIcon();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public int getUpdateVersionCode() {
        return BDLiveSdk.getAppInfo().updateVersionCode();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public <T> T getClientABTestValue(a<T> aVar, boolean z) {
        return (T) aVar.a;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getVersionName() {
        return BDLiveSdk.getAppInfo().versionName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean isBoe() {
        return BDLiveSdk.getAppInfo().isBoe();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public HostBoeParams getHostBoeParams() {
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        return new HostBoeParams(appInfo.isBoe(), appInfo.isPPE(), appInfo.boeLane(), appInfo.ppeLane());
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public Map<String, String> getFEParamExtra() {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getXTTicket(TicketCallback ticketCallback) {
        TicketCallback ticketCallback2 = (TicketCallback) ZeusTransformUtils.wrapperContextForParams(ticketCallback, TicketCallback.class, "com.byted.broadcast.lite");
        if (ticketCallback2 != null) {
            ticketCallback2.onGetValidTicketInfo(null, false);
        }
        return null;
    }
}
