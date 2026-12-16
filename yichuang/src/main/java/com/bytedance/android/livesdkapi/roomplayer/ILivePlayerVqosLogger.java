package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ILivePlayerVqosLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "", "asyncSendLiveLog", "", "object", "Lorg/json/JSONObject;", "asyncSendLiveLogV2", "tag", "", "markStart", "resetMark", "vqosMonitor", "msg", "jsonObject", "extra", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerVqosLogger {
    void asyncSendLiveLog(JSONObject object);

    void asyncSendLiveLogV2(JSONObject object, String tag);

    void markStart();

    void resetMark();

    void vqosMonitor(String msg, JSONObject jsonObject, JSONObject extra);

    /* compiled from: ILivePlayerVqosLogger.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void vqosMonitor$default(ILivePlayerVqosLogger iLivePlayerVqosLogger, String str, JSONObject jSONObject, JSONObject jSONObject2, int i, Object obj) {
            ILivePlayerVqosLogger iLivePlayerVqosLogger2 = (ILivePlayerVqosLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerVqosLogger, ILivePlayerVqosLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: vqosMonitor");
            }
            if ((i & 2) != 0) {
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            iLivePlayerVqosLogger2.vqosMonitor(str, jSONObject, jSONObject2);
        }
    }
}
