package com.android.ttcjpaysdk.base.utils;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.SourceManager;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPaySettingService;
import com.android.ttcjpaysdk.base.service.bean.ReuseHostDomain;
import com.android.ttcjpaysdk.base.service.bean.WebViewCommonConfig;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayParamsUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum HostAPI {
        INTEGRATED,
        BDPAY;

        public static HostAPI valueOf(String str) {
            return (HostAPI) ZeusTransformUtils.preCheckCast(Enum.valueOf(HostAPI.class, str), HostAPI.class, "com.byted.broadcast.lite");
        }
    }

    public static JSONObject getCommonLogParams(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", str2);
            jSONObject.put("merchant_id", str);
            jSONObject.put("aid", CJPayHostInfo.aid);
            jSONObject.put("os_name", "Android" + Build.VERSION.RELEASE);
            jSONObject.put("app_platform", "native");
            jSONObject.put("params_for_special", "tppp");
            jSONObject.put("is_chaselight", 1);
            String source = SourceManager.getSource();
            if (TextUtils.isEmpty(source)) {
                source = "";
            }
            jSONObject.put("caijing_source", source);
            jSONObject.put("cjpay_sdk_version", CJPayBasicUtils.getRealVersion());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static Map<String, String> getHttpData(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("format", "JSON");
        hashMap.put("charset", "utf-8");
        hashMap.put(CJOuterPayManager.KEY_VERSION, "1.0");
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("method", str);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("app_id", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("biz_content", str2);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put("merchant_id", str4);
        }
        return hashMap;
    }

    public static String getIntegratedServerDomain() {
        if (isNeedReplaceIntegratedHostDomain()) {
            return CJPayHostInfo.integratedHostDomain;
        }
        return getInternalIntegratedServerDomain();
    }

    public static String getInternalIntegratedServerDomain() {
        return (CJPayHostInfo.serverType == 2 && !CJPayHostInfo.isUsingTTNet) ? CJPayConstant.TT_CJ_PAY_INTEGRATE_HOST_BOE : "https://tp-pay.snssdk.com";
    }

    public static String getIntegratedServerDomainAPI() {
        if (!isNeedReplaceIntegratedHostDomain()) {
            return (CJPayHostInfo.serverType == 2 && !CJPayHostInfo.isUsingTTNet) ? CJPayConstant.TT_CJ_PAY_INTEGRATE_HOST_API_BOE : CJPayConstant.TT_CJ_PAY_INTEGRATE_HOST_API_ONLINE;
        }
        return CJPayHostInfo.integratedHostDomain + "/gateway-u";
    }

    public static String getBDServerDomain() {
        return (CJPayHostInfo.serverType == 2 && !CJPayHostInfo.isUsingTTNet) ? CJPayConstant.TT_CJ_PAY_BD_HOST_BOE : CJPayConstant.TT_CJ_PAY_BD_HOST_ONLINE;
    }

    public static String getBDServerDomainAPI() {
        int i = CJPayHostInfo.serverType;
        String str = CJPayConstant.TT_CJ_PAY_BD_HOST_API_ONLINE;
        if (i == 2 && !CJPayHostInfo.isUsingTTNet) {
            str = CJPayConstant.TT_CJ_PAY_BD_HOST_API_BOE;
        }
        return reuseHostDomain(HostAPI.BDPAY, str);
    }

    public static String getHttpUrl(HostAPI hostAPI) {
        return getHttpUrl((String) null, hostAPI);
    }

    public static String getHttpUrl(String str, HostAPI hostAPI) {
        return getHttpUrl(str, hostAPI == HostAPI.INTEGRATED ? getIntegratedServerDomainAPI() : getBDServerDomainAPI());
    }

    public static String getHttpUrl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + "/" + str.replaceAll("\\.", "/");
    }

    public static String buildNewUrl(String str, String str2) {
        return str + "/" + str2.replaceAll("\\.", "/");
    }

    public static String buildCookieStrHeaderParams() {
        Map<String, String> loginToken = CJPayHostInfo.getLoginToken();
        String str = "";
        if (loginToken != null) {
            int i = 0;
            Iterator<Map.Entry<String, String>> it = loginToken.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                i++;
                if (i == loginToken.size()) {
                    str = str + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + "=" + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                } else {
                    str = str + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + "=" + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")) + ";";
                }
            }
        }
        return str;
    }

    public static Map<String, String> getNetHeaderData(String str, String str2, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("devinfo", buildDevInfoHeaderParams());
        hashMap.put("Cookie", buildCookieStrHeaderParams());
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return hashMap;
    }

    public static String buildDevInfoHeaderParams() {
        String str = "";
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "android");
            jSONObject.put("is_h5", false);
            jSONObject.put("cj_sdk_version", CJPayBasicUtils.getRealVersion());
            jSONObject.put("aid", CJPayHostInfo.aid);
            jSONObject.put("ua", CJPayBasicUtils.getUA(CJPayHostInfo.applicationContext));
            jSONObject.put("lang", "cn".equals(CJPayHostInfo.languageTypeStr) ? "zh-Hans" : CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE);
            jSONObject.put("device_id", CJPayHostInfo.did);
            if (CJPayBasicUtils.isSupportFingerPrint(CJPayHostInfo.applicationContext)) {
                jSONObject.put("bio_type", 1);
            }
            jSONObject.put("os_version", Build.VERSION.SDK_INT);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("net_type", CJPayBasicUtils.getNetworkState(CJPayHostInfo.applicationContext));
            jSONObject.put("app_version", CJPayBasicUtils.getAppVersionCode(CJPayHostInfo.applicationContext));
            jSONObject.put("app_name", CJPayBasicUtils.getAppName(CJPayHostInfo.applicationContext));
            try {
                str = URLEncoder.encode(jSONObject.toString(), "UTF-8");
                return str;
            } catch (Throwable th) {
                th.printStackTrace();
                return "";
            }
        } catch (JSONException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String buildSdkInfoHeaderParams() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CJOuterPayManager.KEY_VERSION, CJPayBasicUtils.getRealVersion());
            jSONObject.put("features", new JSONObject().put("login_sdk", "1"));
            try {
                return URLEncoder.encode(jSONObject.toString(), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private static String reuseHostDomain(HostAPI hostAPI, String str) {
        ICJPaySettingService iCJPaySettingService = (ICJPaySettingService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPaySettingService.class), ICJPaySettingService.class, "com.byted.broadcast.lite");
        if (iCJPaySettingService == null) {
            return str;
        }
        ReuseHostDomain hostDomain = iCJPaySettingService.getHostDomain("new_cjpay_host_domain");
        Uri parse = Uri.parse(str);
        return hostAPI == HostAPI.BDPAY ? !TextUtils.isEmpty(hostDomain.bd_host_domain) ? str.replaceFirst(parse.getHost(), hostDomain.bd_host_domain) : str : !TextUtils.isEmpty(hostDomain.integrated_host_domain) ? str.replaceFirst(parse.getHost(), hostDomain.integrated_host_domain) : str;
    }

    public static String getHostDomainInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tppay", getIntegratedServerDomain());
            jSONObject.put("ulpay", getBDServerDomain());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static boolean isNeedReplaceIntegratedHostDomain() {
        return !TextUtils.isEmpty(CJPayHostInfo.integratedHostDomain);
    }

    public static String replaceWebViewUrlDomain(String str) {
        try {
            return (!isNeedReplaceIntegratedHostDomain() || TextUtils.isEmpty(str)) ? str : str.startsWith("https://tp-pay.snssdk.com") ? !isUrlInBlockPathList(str) ? str.replaceFirst("https://tp-pay.snssdk.com", getIntegratedServerDomain()) : str : (str.startsWith(CJPayHostInfo.integratedHostDomain) && isUrlInBlockPathList(str)) ? str.replaceFirst(CJPayHostInfo.integratedHostDomain, getInternalIntegratedServerDomain()) : str;
        } catch (Exception unused) {
            return str;
        }
    }

    private static boolean isUrlInBlockPathList(String str) {
        ICJPaySettingService iCJPaySettingService;
        WebViewCommonConfig webViewCommonConfig;
        if (!TextUtils.isEmpty(str) && (iCJPaySettingService = (ICJPaySettingService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPaySettingService.class), ICJPaySettingService.class, "com.byted.broadcast.lite")) != null && (webViewCommonConfig = iCJPaySettingService.getWebViewCommonConfig()) != null) {
            Iterator<String> it = webViewCommonConfig.integrated_host_replace_block_list.iterator();
            while (it.hasNext()) {
                if (str.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
        }
        return false;
    }
}
