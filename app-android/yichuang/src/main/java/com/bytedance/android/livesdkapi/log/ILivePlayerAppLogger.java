package com.bytedance.android.livesdkapi.log;

import com.bytedance.applog.server.Api;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILivePlayerAppLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J4\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/log/ILivePlayerAppLogger;", "", Api.KEY_LAUNCH, "", "teaLog", "", "", "eventName", Api.COL_PARAM, "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerAppLogger {
    void launch();

    Map<String, String> teaLog(String eventName, Map<String, String> params);
}
