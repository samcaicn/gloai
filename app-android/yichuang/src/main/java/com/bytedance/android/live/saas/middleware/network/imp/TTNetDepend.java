package com.bytedance.android.live.saas.middleware.network.imp;

import android.content.Context;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.utils.CornetPlugin;
import com.bytedance.common.utility.Logger;
import com.bytedance.sdk.account.utils.NetworkUtils;
import com.bytedance.ttnet.ITTNetDepend;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TTNetDepend implements ITTNetDepend {
    public static final String API_HOST_API = "api.snssdk.com";
    public static final String API_HOST_FEEDBACK = "xgfe.snssdk.com";
    public static final String API_HOST_I = "ib.snssdk.com";
    public static final String API_HOST_I2 = "i.snssdk.com";
    public static final String API_HOST_ISUB = "isub.snssdk.com";
    public static final String API_HOST_LOG = "log.snssdk.com";
    public static final String API_HOST_MON = "mon.snssdk.com";
    public static final String API_HOST_SI = "security.snssdk.com";
    public static final String API_HOST_SRV = "ichannel.snssdk.com";
    public static final String API_HOST_WEBCAST = "webcast.ixigua.com";
    public static final String API_HOST_XGADMIN = "xigua-admin.bytedance.net";
    public static final String DOMAIN_HTTPDNS_KEY = "httpdns";
    public static final String DOMAIN_NETLOG_KEY = "netlog";
    private static volatile TTNetDepend sInstance;

    public int checkHttpRequestException(Throwable th, String[] strArr) {
        return 1;
    }

    public String getApiIHostPrefix() {
        return "ib";
    }

    public String getCdnHostSuffix() {
        return ".pstatp.com";
    }

    public ArrayList<String> getCookieFlushPathList() {
        return null;
    }

    public String getHostSuffix() {
        return ".snssdk.com";
    }

    public int getProviderInt(Context context, String str, int i) {
        return i;
    }

    public String getProviderString(Context context, String str, String str2) {
        return str2;
    }

    public String getShareCookieMainDomain() {
        return ".snssdk.com";
    }

    public boolean isPrivateApiAccessEnabled() {
        return false;
    }

    public void mobOnEvent(Context context, String str, String str2, JSONObject jSONObject) {
    }

    public void monitorLogSend(String str, JSONObject jSONObject) {
    }

    public void onColdStartFinish() {
    }

    public void onNetConfigUpdate(JSONObject jSONObject, boolean z) {
    }

    public void onShareCookieConfigUpdated(String str) {
    }

    public void saveMapToProvider(Context context, Map<String, ?> map) {
    }

    public static TTNetDepend inst() {
        if (sInstance == null) {
            synchronized (TTNetDepend.class) {
                if (sInstance == null) {
                    sInstance = new TTNetDepend();
                }
            }
        }
        return sInstance;
    }

    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }

    public boolean isCronetPluginInstalled() {
        return CornetPlugin.INSTANCE.isCornetSoInstalled((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public void onAppConfigUpdated(Context context, JSONObject jSONObject) {
        if (Logger.debug()) {
            Logger.d("AppConfig", "TTNetDepend.onAppConfigUpdated:" + jSONObject);
        }
    }

    public String executeGet(int i, String str) throws Exception {
        return NetworkUtils.executeGet(-1, str);
    }

    public String[] getConfigServers() {
        if ("local_test".equalsIgnoreCase(BDLiveSdk.getAppInfo().channel())) {
            return null;
        }
        return new String[]{"dm.toutiao.com", "dm.bytedance.com", "dm-hl.toutiao.com"};
    }

    public Map<String, String> getHostReverseMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(API_HOST_I, "i");
        linkedHashMap.put(API_HOST_SI, "si");
        linkedHashMap.put(API_HOST_ISUB, "isub");
        linkedHashMap.put(API_HOST_SRV, "ichannel");
        linkedHashMap.put(API_HOST_LOG, "log");
        linkedHashMap.put(API_HOST_MON, "mon");
        return linkedHashMap;
    }

    public int getAppId() {
        return BDLiveSdk.getAppInfo().appId();
    }

    public Map<String, String> getTTNetServiceDomainMap() {
        HashMap hashMap = new HashMap();
        hashMap.put(DOMAIN_HTTPDNS_KEY, "dig.bdurl.net");
        hashMap.put(DOMAIN_NETLOG_KEY, "crash.snssdk.com");
        hashMap.put("boe", ".boe-gateway.byted.org");
        return hashMap;
    }
}
