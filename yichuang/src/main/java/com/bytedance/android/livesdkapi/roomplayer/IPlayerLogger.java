package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IPlayerLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH&J\n\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "feedbackException", "", "exception", "", "exceptionReason", "exceptionExtraParams", "", "logAssembler", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerLoggerAssembler;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPlayerLogger extends ILivePlayerSpmLogger {
    void feedbackException(String exception, String exceptionReason, Map<String, String> exceptionExtraParams);

    ILivePlayerLoggerAssembler logAssembler();
}
