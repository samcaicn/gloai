package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.sdk.component.log.impl.c_.a_;
import com.bytedance.sdk.component.log.impl.d_.d;
import com.bytedance.sdk.component.log.impl.f;
import com.bytedance.sdk.component.log.impl.g;
import com.bytedance.sdk.component.log.impl.h;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LivePangleAdLogDepend implements f {
    private final LiveLogNetDepend liveLogNetDepend = new LiveLogNetDepend();

    public boolean canUseSDK() {
        return true;
    }

    public a compositeMonitorStates(JSONObject jSONObject) {
        return null;
    }

    public boolean enableTrack() {
        return true;
    }

    public int getAdLogEnableType() {
        return 3;
    }

    public String getDebugLogTag() {
        return null;
    }

    public g getOverSeaListener() {
        return null;
    }

    public boolean isAvailableNet(Context context) {
        return true;
    }

    public boolean isOpenMonitor() {
        return false;
    }

    public int sdkType() {
        return 3;
    }

    public boolean isDebug() {
        return BDLiveSdk.getAppInfo().isDebug();
    }

    public String decryptWithCBC(String str) {
        return AESUtils.decryptWithCBC(str);
    }

    public String encryptWithCBC(String str) {
        return AESUtils.encryptWithCBC(str);
    }

    public String getWebViewUA() {
        return this.liveLogNetDepend.getCachedStringArg("ua");
    }

    public d providerGetExecutor() {
        return new GetExecutorWrapper();
    }

    public Executor providerLogExecutor() {
        return PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("LivePangleAdLogDepend"));
    }

    public Executor providerIOExecutor() {
        return PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("LivePangleAdLogDepend"));
    }

    public h getLogNetDepend() {
        return this.liveLogNetDepend;
    }
}
