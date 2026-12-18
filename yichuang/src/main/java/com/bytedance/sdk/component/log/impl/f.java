package com.bytedance.sdk.component.log.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* compiled from: IAdLogDepend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface f {
    boolean canUseSDK();

    com.bytedance.sdk.component.log.impl.c_.a compositeMonitorStates(JSONObject jSONObject);

    String decryptWithCBC(String str);

    String encryptWithCBC(String str);

    int getAdLogEnableType();

    String getDebugLogTag();

    h getLogNetDepend();

    g getOverSeaListener();

    String getWebViewUA();

    boolean isAvailableNet(Context context);

    boolean isDebug();

    boolean isOpenMonitor();

    com.bytedance.sdk.component.log.impl.d_.d providerGetExecutor();

    Executor providerIOExecutor();

    Executor providerLogExecutor();

    int sdkType();
}
