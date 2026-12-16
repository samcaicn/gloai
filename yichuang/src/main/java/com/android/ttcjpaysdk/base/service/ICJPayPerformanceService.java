package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayPerformanceService extends ICJPayService {
    void endKeepPage(String str);

    void init(Context context);

    void initModule(String str);

    boolean isInstallApmMonitor();

    boolean isInstallAppLog();

    void onApmMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    void onAppLogEvent(String str, JSONObject jSONObject);

    void startFpsTrace(String str, boolean z);

    void startFpsTraceForDelayStop(String str, boolean z, long j);

    void startKeepPage(String str);

    void stopFpsTrace(String str);
}
