package com.bytedance.retrofit2;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RetrofitMetrics {
    public long appCreateRetrofitStart;
    public long appLevelRequestStart;
    public long beforeAllInterceptors;
    public long callExecuteStartTime;
    public long callServerInterceptorTime;
    public List<JSONObject> connectionAttempts;
    public long createSsHttpCallTime;
    public JSONArray dispatchQueryActionInfo;
    public long enqueueTime;
    public long executeCallEndTime;
    public long executeCallStartTime;
    public long executeTime;
    public boolean isConcurrent;
    public long responseChainTime;
    public long retrofitLogReportTime;
    public long retrofitMethodInvokeTime;
    public long toRequestEndTime;
    public long toRequestStartTime;
    public long toResponseEndTime;
    public long toResponseStartTime;
    public String transactionId;
    public int fallbackReason = -1;
    public String fallbackMessage = "";
    public Map<String, Long> requestInterceptDuration = new HashMap();
    public Map<String, Long> responseInterceptDuration = new HashMap();
    public long filterUrlDuration = -1;
    public long addCommonParamDuration = -1;
    public long requestVerifyDuration = -1;
    public long filterDupQueryDuration = -1;
    public long encryptRequestDuration = -1;
    public long genReqTicketDuration = -1;
    public long checkReqTicketDuration = -1;
    public long preCdnCacheVerifyDuration = -1;
    public long addClientKeyDuration = -1;
    public long updateClientKeyDuration = -1;
    public long postCdnCacheVerifyDuration = -1;
    public long commandListenerDuration = -1;
    public long queryFilterDuration = -1;
    public Map<String, Long> extra = new HashMap();
    public String ttnetVersion = "";
    public Map<String, Long> interceptorNameAndTime = new ConcurrentHashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ExtraKeys {
        public static final String RECEIVED_BYTE_COUNT = "receivedByteCount";
        public static final String SENT_BYTE_COUNT = "sentByteCount";
        public static final String STREAM_READ_BYTE_COUNT = "streamReadByteCount";
        public static final String STREAM_READ_TIME = "streamReadTime";
    }

    public RetrofitMetrics() {
    }

    public RetrofitMetrics(long j, long j2) {
        this.appLevelRequestStart = j;
        this.beforeAllInterceptors = j2;
    }

    public String getRetrofitLog() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.fallbackReason != -1) {
                jSONObject.put("model", getModelInfoWhenFallback());
            }
            List<JSONObject> list = this.connectionAttempts;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<JSONObject> it = this.connectionAttempts.iterator();
                while (it.hasNext()) {
                    jSONArray.put((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                jSONObject.put("connectionAttempts", jSONArray);
            }
            jSONObject.put("concurrent", this.isConcurrent);
            jSONObject.put("base", getBaseTimingInfo());
            jSONObject.put("callback", getCallbackTimingInfo());
            jSONObject.put("interceptor", getInterceptorTimingInfo());
            jSONObject.put("ttnetVersion", this.ttnetVersion);
            JSONArray jSONArray2 = this.dispatchQueryActionInfo;
            if (jSONArray2 != null) {
                jSONObject.put("actionInfo", jSONArray2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private JSONObject getModelInfoWhenFallback() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("model", Build.MODEL);
            String str = "";
            if (Build.VERSION.SDK_INT < 21) {
                str = Build.CPU_ABI;
            } else {
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr != null && strArr.length > 0) {
                    str = Arrays.asList(strArr).toString();
                }
            }
            jSONObject.put("abis", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject getBaseTimingInfo() {
        boolean validateAndSetTimingValue;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fallback", this.fallbackReason);
            if (!TextUtils.isEmpty(this.fallbackMessage)) {
                jSONObject.put("fallbackMessage", this.fallbackMessage);
            }
            jSONObject.put("createRetrofitTime", this.appCreateRetrofitStart);
            jSONObject.put("appRequestStartTime", this.appLevelRequestStart);
            jSONObject.put("beforeAllInterceptTime", this.beforeAllInterceptors);
            jSONObject.put("callServerInterceptTime", this.callServerInterceptorTime);
            jSONObject.put("callExecuteStartTime", this.callExecuteStartTime);
            jSONObject.put("reportTime", this.retrofitLogReportTime);
            jSONObject.put("injectInterceptorTime", getInjectInterceptorTimingInfo());
            if (!TextUtils.isEmpty(this.transactionId)) {
                jSONObject.put("transactionId", this.transactionId);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        boolean validateAndSetTimingValue2 = validateAndSetTimingValue(jSONObject, "loadServiceMethod", this.retrofitMethodInvokeTime, this.createSsHttpCallTime, true);
        long j = this.enqueueTime;
        if (j > 0) {
            validateAndSetTimingValue = validateAndSetTimingValue(jSONObject, "enqueueWait", j, this.responseChainTime, validateAndSetTimingValue2);
        } else {
            validateAndSetTimingValue = validateAndSetTimingValue(jSONObject, "executeWait", this.executeTime, this.responseChainTime, validateAndSetTimingValue2);
        }
        validateAndSetTimingValue(jSONObject, "responseParse", this.toResponseStartTime, this.toResponseEndTime, validateAndSetTimingValue(jSONObject, "requestParse", this.toRequestStartTime, this.toRequestEndTime, validateAndSetTimingValue(jSONObject, "executeCall", this.executeCallStartTime, this.executeCallEndTime, validateAndSetTimingValue)));
        return jSONObject;
    }

    private JSONObject getInjectInterceptorTimingInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<Map.Entry<String, Long>> it = this.interceptorNameAndTime.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject getCallbackTimingInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("filterUrl", this.filterUrlDuration);
            jSONObject.put("addCommonParam", this.addCommonParamDuration);
            jSONObject.put("requestVerify", this.requestVerifyDuration);
            jSONObject.put("encryptRequest", this.encryptRequestDuration);
            jSONObject.put("genReqTicket", this.genReqTicketDuration);
            jSONObject.put("checkReqTicket", this.checkReqTicketDuration);
            jSONObject.put("preCdnVerify", this.preCdnCacheVerifyDuration);
            jSONObject.put("postCdnVerify", this.postCdnCacheVerifyDuration);
            jSONObject.put("addClientKey", this.addClientKeyDuration);
            jSONObject.put("updateClientKey", this.updateClientKeyDuration);
            jSONObject.put("commandListener", this.commandListenerDuration);
            jSONObject.put("filterDupQuery", this.filterDupQueryDuration);
            jSONObject.put("queryFilter", this.queryFilterDuration);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject getInterceptorTimingInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.requestInterceptDuration.isEmpty()) {
                JSONObject jSONObject2 = new JSONObject();
                Iterator<Map.Entry<String, Long>> it = this.requestInterceptDuration.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                }
                jSONObject.put("request", jSONObject2);
            }
            if (!this.responseInterceptDuration.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                Iterator<Map.Entry<String, Long>> it2 = this.responseInterceptDuration.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject3.put((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry2.getValue());
                }
                jSONObject.put("response", jSONObject3);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private boolean validateAndSetTimingValue(JSONObject jSONObject, String str, long j, long j2, boolean z) {
        try {
            if (!z || j > j2) {
                jSONObject.put(str, -1);
                return false;
            }
            jSONObject.put(str, j2 - j);
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }
}
