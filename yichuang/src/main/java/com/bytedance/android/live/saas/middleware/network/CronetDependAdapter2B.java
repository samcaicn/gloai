package com.bytedance.android.live.saas.middleware.network;

import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.applog.AppLog;
import com.bytedance.common.utility.Logger;
import com.bytedance.ttnet.cronet.AbsCronetDependAdapter;
import java.util.ArrayList;
import org.chromium.CronetAppProviderManager;
import org.chromium.CronetDependManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CronetDependAdapter2B extends AbsCronetDependAdapter {
    public static CronetDependAdapter2B INSTANCE = new CronetDependAdapter2B();
    private static final String TAG = "CronetDependAdapter";
    private static volatile boolean sIsInjectSuccess = false;

    public void doLoadLibrary(String str) {
    }

    public String getAbClient() {
        return "";
    }

    public String getAbFeature() {
        return "";
    }

    public String getAbFlag() {
        return "";
    }

    public String getAbVersion() {
        return null;
    }

    public String getManifestVersionCode() {
        return null;
    }

    public String getSdkAppId() {
        return "4207";
    }

    public boolean needCustomLoadLibrary() {
        return false;
    }

    public void onEffectiveConnectionTypeChanged(int i) {
    }

    public static boolean isInjected() {
        return sIsInjectSuccess;
    }

    private CronetDependAdapter2B() {
    }

    public static void tryInject() {
        try {
            CronetDependManager.inst().setAdapter(INSTANCE);
            CronetAppProviderManager.inst().setAdapter(INSTANCE);
        } catch (Throwable th) {
            Logger.e(TAG, "[tryInit] load CronetDependManager exception: ", th);
        }
    }

    public void sendAppMonitorEvent(String str, String str2) {
        try {
            if (Logger.debug()) {
                Logger.d(TAG, "Get monitor json = " + str + " logType = " + str2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean loggerDebug() {
        return Logger.debug() || "local_test".equalsIgnoreCase(BDLiveSdk.getAppInfo().channel());
    }

    public String getIId() {
        return BDLiveSdk.appLog().getInstallId();
    }

    public String getDeviceId() {
        return BDLiveSdk.appLog().getDid();
    }

    public String getUserId() {
        return AppLog.getUserID();
    }

    public String getAppId() {
        return String.valueOf(BDLiveSdk.getAppInfo().appId());
    }

    public String getAppName() {
        return BDLiveSdk.getAppInfo().appName();
    }

    public String getSdkVersion() {
        return BDLiveSdk.getAppInfo().sdkVersion() + "";
    }

    public String getChannel() {
        return BDLiveSdk.getAppInfo().channel();
    }

    public String getVersionCode() {
        return BDLiveSdk.getAppInfo().versionCode() + "";
    }

    public String getVersionName() {
        return BDLiveSdk.getAppInfo().versionName();
    }

    public String getUpdateVersionCode() {
        return String.valueOf(BDLiveSdk.getAppInfo().updateVersionCode());
    }

    public String getUUID() {
        return BDLiveSdk.appLog().getDid();
    }

    public String getOpenUdid() {
        return AppLog.getOpenUdid();
    }

    public String getBypassBOEJSON() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put("pay-boe.snssdk.com");
            jSONArray.put("103.25.21.46");
            jSONObject.put("bypass_boe_host_list", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public ArrayList<byte[]> getOpaqueData() {
        if (BDLiveSdk.getAppInfo().isDebug()) {
            return null;
        }
        ArrayList<byte[]> opaqueDataList = OpaqueData.INSTANCE.getOpaqueDataList();
        OpaqueData.INSTANCE.setHttpURLConnectionSelfCAPolicy(opaqueDataList);
        return opaqueDataList;
    }

    public String getGetDomainDefaultJSON() {
        return "{\n    \"data\": {\n         \"opaque_data_enabled\":1,\n         \"chromium_open\": 1,\n         \"ttnet_enable_cronet_request_report\": 1,\n         \"ttnet_request_retry_delay_interval_ms\": 200,\n         \"ttnet_request_retry_max_attempts\": 20,\n         \"ttnet_http_dns_enabled\": 0,\n         \"ttnet_quic_enabled\": 1,\n         \"ttnet_local_dns_time_out\":120,\n         \"ttnet_h2_enabled\": 1,\n         \"ttnet_socket_pool_param\": {\n             \"max_sockets_per_group\": 20\n         },\n         \"ttnet_preconnect_urls\": {\n             \"" + BDLiveSdk.getAppInfo().apiHost() + "\": 1\n         },\n         \"ttnet_buffer_config\": {\n             \"ttnet_request_body_buffer_size\": 1048576\n         }\n    },\n    \"message\":\"success\"\n}";
    }
}
