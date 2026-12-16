package com.bytedance.android.livesdkapi.log;

import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IPlayerStallMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/log/IPlayerStallMonitor;", "", Api.KEY_LAUNCH, "", "stallDetectFromStreamTrace", Api.KEY_V1, "Lorg/json/JSONObject;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPlayerStallMonitor {
    void launch();

    void stallDetectFromStreamTrace(JSONObject event);
}
