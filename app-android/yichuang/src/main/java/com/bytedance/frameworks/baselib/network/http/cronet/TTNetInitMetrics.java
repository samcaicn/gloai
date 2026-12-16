package com.bytedance.frameworks.baselib.network.http.cronet;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TTNetInitMetrics {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String HTTP_CALLBACK_ADDRESS = "http_callback";
    public static final String LOG_TYPE = "ttnet_init";
    private static final String MSBridgeML = "com.bytedance.mobsec.metasec.ml.MSB";
    private static final String MSBridgeMethod = "a";
    private static final String MSBridgeOV = "com.bytedance.mobsec.metasec.ov.MSB";
    public static final String TAG = "TTNetInitMetrics";
    private static final int TTNET_TYPE = 1;
    private static final String WS_CALLBACK_ADDRESS = "ws_callback";
    public static volatile TTNetInitMetrics sInstance;
    public long createEngineEndTime;
    public long createEngineStartTime;
    public long executeWaitingTaskEndTime;
    public long initMSSdkDuration;
    public long initMetasecEndTime;
    public long initMetasecStartTime;
    public long initTTNetEndTime;
    public long initTTNetStartTime;
    public long initThreadEndTime;
    public long initThreadStartTime;
    public long nativeInitThreadEndTime;
    public long nativeInitThreadStartTime;
    public int netThreadPriority;
    public long networkThreadEndTime;
    public long networkThreadStartTime;
    public long preconnectStartTime;
    public CronetInitMode mode = CronetInitMode.NONE;
    public boolean isMainProcess = true;
    public long builderBuildDuration = -1;
    public long loadCronetSoDuration = -1;
    public long nqeInitDuration = -1;
    public long prefsInitDuration = -1;
    public long channelInitDuration = -1;
    public long contextBuilderDuration = -1;
    public long tncConfigDuration = -1;
    public long updateAppinfoDuration = -1;
    public long netlogInitDuration = -1;
    public long nqeDetectDuration = -1;
    public long preconnectDuration = -1;
    public long sslSessionDuration = -1;
    public long ttnetConfigDuration = -1;
    public long installCertDuration = -1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum CronetInitMode {
        NONE(0),
        LAZY_INIT(1),
        PRE_INIT(2),
        FORCE_INIT(3);

        final int initMode;

        CronetInitMode(int i) {
            this.initMode = i;
        }

        public static CronetInitMode valueOf(String str) {
            return (CronetInitMode) ZeusTransformUtils.preCheckCast(Enum.valueOf(CronetInitMode.class, str), CronetInitMode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static TTNetInitMetrics inst() {
        if (sInstance == null) {
            synchronized (TTNetInitMetrics.class) {
                if (sInstance == null) {
                    sInstance = new TTNetInitMetrics();
                }
            }
        }
        return sInstance;
    }

    private boolean setCallbackAddress(Context context, List<Long> list) {
        Class cls;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = null;
        try {
            cls = ZeusTransformUtils.forName(MSBridgeML, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            try {
                cls = ZeusTransformUtils.forName(MSBridgeOV, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (ClassNotFoundException unused2) {
            }
        }
        if (cls == null) {
            return false;
        }
        if (list2 != null) {
            try {
                if (list2.size() == 2) {
                    hashMap = new HashMap();
                    hashMap.put(HTTP_CALLBACK_ADDRESS, String.valueOf(list2.get(0)));
                    hashMap.put(WS_CALLBACK_ADDRESS, String.valueOf(list2.get(1)));
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
        cls.getMethod(MSBridgeMethod, Context.class, Integer.TYPE, Map.class).invoke(cls, context2, 1, hashMap);
        return true;
    }

    private void validateAndSetTimingValue(JSONObject jSONObject, String str, long j, long j2) {
        try {
            if (j > j2) {
                jSONObject.put(str, -1);
            } else {
                jSONObject.put(str, j2 - j);
            }
        } catch (JSONException unused) {
        }
    }

    public void initMSSdk(Context context, List<Long> list) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.size() != 2) {
            return;
        }
        String str = TAG;
        Logger.d(str, "http address: " + list2.get(0) + " ws address: " + list2.get(1));
        this.initMetasecStartTime = System.currentTimeMillis();
        if (!setCallbackAddress(context2, list2)) {
            Logger.d(str, "init mssdk failed.");
        }
        this.initMetasecEndTime = System.currentTimeMillis();
    }

    public void initMSSdkFromTTNet(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long currentTimeMillis = System.currentTimeMillis();
        setCallbackAddress(context2, null);
        this.initMSSdkDuration = System.currentTimeMillis() - currentTimeMillis;
    }

    public boolean isPreOrForceInitCronet() {
        CronetInitMode cronetInitMode = this.mode;
        return cronetInitMode == CronetInitMode.PRE_INIT || cronetInitMode == CronetInitMode.FORCE_INIT;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("mode", this.mode.initMode);
            jSONObject.put("is_main_process", this.isMainProcess);
            jSONObject.put("net_thread_priority", this.netThreadPriority);
            jSONObject2.put("ttnet_start", this.initTTNetStartTime);
            jSONObject2.put("ttnet_end", this.initTTNetEndTime);
            jSONObject2.put("engine_start", this.createEngineStartTime);
            jSONObject2.put("engine_end", this.createEngineEndTime);
            jSONObject2.put("init_start", this.initThreadStartTime);
            jSONObject2.put("init_end", this.initThreadEndTime);
            jSONObject2.put("network_start", this.networkThreadStartTime);
            jSONObject2.put("network_end", this.networkThreadEndTime);
            jSONObject2.put("exec_wait_end", this.executeWaitingTaskEndTime);
            jSONObject2.put("preconnect_start", this.preconnectStartTime);
            jSONObject3.put("builder_build", this.builderBuildDuration);
            jSONObject3.put("load_cronet", this.loadCronetSoDuration);
            jSONObject3.put("init_mssdk", this.initMSSdkDuration);
            validateAndSetTimingValue(jSONObject3, "init_ttnet", this.initTTNetStartTime, this.initTTNetEndTime);
            validateAndSetTimingValue(jSONObject3, "init_metasec", this.initMetasecStartTime, this.initMetasecEndTime);
            validateAndSetTimingValue(jSONObject3, "create_engine", this.createEngineStartTime, this.createEngineEndTime);
            validateAndSetTimingValue(jSONObject3, "init_thread", this.initThreadStartTime, this.initThreadEndTime);
            validateAndSetTimingValue(jSONObject3, "native_init_thread", this.nativeInitThreadStartTime, this.nativeInitThreadEndTime);
            validateAndSetTimingValue(jSONObject3, "network_thread", this.networkThreadStartTime, this.networkThreadEndTime);
            validateAndSetTimingValue(jSONObject3, "exec_tasks", this.networkThreadEndTime, this.executeWaitingTaskEndTime);
            validateAndSetTimingValue(jSONObject3, "init_total", this.initTTNetStartTime, this.networkThreadEndTime);
            validateAndSetTimingValue(jSONObject3, "init_preconnect", this.initTTNetStartTime, this.preconnectStartTime);
            jSONObject3.put("nqe_init", this.nqeInitDuration);
            jSONObject3.put("prefs_init", this.prefsInitDuration);
            jSONObject3.put("channel_init", this.channelInitDuration);
            jSONObject3.put("context_build", this.contextBuilderDuration);
            jSONObject3.put("tnc_config", this.tncConfigDuration);
            jSONObject3.put("update_appinfo", this.updateAppinfoDuration);
            jSONObject3.put("netlog_init", this.netlogInitDuration);
            jSONObject3.put("nqe_detect", this.nqeDetectDuration);
            jSONObject3.put("preconnect", this.preconnectDuration);
            jSONObject3.put("ssl_session", this.sslSessionDuration);
            jSONObject3.put("ttnet_config", this.ttnetConfigDuration);
            jSONObject3.put("install_cert", this.installCertDuration);
            jSONObject.put("ttnet_timestamp", jSONObject2);
            jSONObject.put("ttnet_duration", jSONObject3);
        } catch (JSONException unused) {
        }
        Logger.d(TAG, "cronet init metrics json: " + jSONObject.toString());
        return jSONObject;
    }
}
