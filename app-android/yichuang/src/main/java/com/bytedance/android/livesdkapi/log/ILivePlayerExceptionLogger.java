package com.bytedance.android.livesdkapi.log;

import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ILivePlayerExceptionLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdkapi/log/ILivePlayerExceptionLogger;", "", "blackMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerBlackScreenMonitor;", "handleDataFromStreamTraceEvent", "", Api.KEY_V1, "Lorg/json/JSONObject;", Api.KEY_LAUNCH, "stallMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerStallMonitor;", "trafficMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerTrafficMonitor;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerExceptionLogger {
    IPlayerBlackScreenMonitor blackMonitor();

    void handleDataFromStreamTraceEvent(JSONObject event);

    void launch();

    IPlayerStallMonitor stallMonitor();

    IPlayerTrafficMonitor trafficMonitor();
}
