package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IPlayerLoggerCenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0005H&J6\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0005H&J(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLoggerCenter;", "", "getDefaultMonitoringData", "Lorg/json/JSONObject;", "insertMonitoringData", "", "data", "type", "", Api.KEY_LAUNCH, "reportExceptionAggregated", "exception", "", "exceptionReason", "exceptionExtraInfo", "", "notify", "", "updatePlayerInfo", "vqosMonitor", "msg", "jsonObject", "extra", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPlayerLoggerCenter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MONITORING_DATA_TYPE_TRAFFIC = 0;

    JSONObject getDefaultMonitoringData();

    void insertMonitoringData(JSONObject data, int type);

    void launch();

    void reportExceptionAggregated(String exception, String exceptionReason, Map<String, String> exceptionExtraInfo, boolean notify);

    void updatePlayerInfo();

    void vqosMonitor(String msg, JSONObject jsonObject, JSONObject extra);

    /* compiled from: IPlayerLoggerCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLoggerCenter$Companion;", "", "()V", "MONITORING_DATA_TYPE_TRAFFIC", "", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MONITORING_DATA_TYPE_TRAFFIC = 0;

        private Companion() {
        }
    }

    /* compiled from: IPlayerLoggerCenter.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void vqosMonitor$default(IPlayerLoggerCenter iPlayerLoggerCenter, String str, JSONObject jSONObject, JSONObject jSONObject2, int i, Object obj) {
            IPlayerLoggerCenter iPlayerLoggerCenter2 = (IPlayerLoggerCenter) ZeusTransformUtils.wrapperContextForParams(iPlayerLoggerCenter, IPlayerLoggerCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: vqosMonitor");
            }
            if ((i & 2) != 0) {
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            iPlayerLoggerCenter2.vqosMonitor(str, jSONObject, jSONObject2);
        }
    }
}
