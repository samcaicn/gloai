package com.bytedance.android.livesdkapi.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: ILivePlayerUniformLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/log/ILivePlayerUniformLogger;", "", "logException", "", "exceptionName", "", "exceptionReason", "exceptionExtraParams", "", "reportToVqos", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerUniformLogger {
    void logException(String exceptionName, String exceptionReason, Map<String, String> exceptionExtraParams, boolean reportToVqos);

    /* compiled from: ILivePlayerUniformLogger.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void logException$default(ILivePlayerUniformLogger iLivePlayerUniformLogger, String str, String str2, Map map, boolean z, int i, Object obj) {
            ILivePlayerUniformLogger iLivePlayerUniformLogger2 = (ILivePlayerUniformLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerUniformLogger, ILivePlayerUniformLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logException");
            }
            if ((i & 8) != 0) {
                z = true;
            }
            iLivePlayerUniformLogger2.logException(str, str2, map2, z);
        }
    }
}
