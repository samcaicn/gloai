package com.android.ttcjpaysdk.base.settings;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.log.CJLogger;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayCallback;
import com.android.ttcjpaysdk.base.service.bean.ReuseHostDomain;
import com.android.ttcjpaysdk.base.service.bean.WebViewCommonConfig;
import com.android.ttcjpaysdk.base.settings.bean.BrandPromotion;
import com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayThreadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPaySettingsManager {
    private static final String FILE = "cj_pay_new_settings";
    private static final String SETTINGS_FLAG = "settings_flag";
    private static final String SETTINGS_FLAG_VALUE = "true";
    private static BrandPromotion brandPromotion;
    private static ReuseHostDomain reuseHostDomain;
    private static CJPaySettingsManager sInstance;
    private static SharedPreferences sSharedPreferences;
    private static WebViewCommonConfig webViewCommonConfig;

    public static CJPaySettingsManager getInstance() {
        if (sInstance == null) {
            synchronized (CJPaySettingsManager.class) {
                if (sInstance == null) {
                    sInstance = new CJPaySettingsManager();
                    if (CJPayHostInfo.applicationContext != null) {
                        try {
                            sSharedPreferences = CJPayHostInfo.applicationContext.getSharedPreferences(FILE, 0);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        return sInstance;
    }

    public void fetchNewSettings(String str, String str2, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.base.settings");
        StringBuffer stringBuffer = new StringBuffer("https://is.snssdk.com/service/settings/v3/?");
        setParameter(stringBuffer, "caller_name", str);
        setParameter(stringBuffer, "device_id", CJPayHostInfo.did);
        setParameter(stringBuffer, "app_id", CJPayHostInfo.aid);
        setParameter(stringBuffer, "version_code", String.valueOf(CJPayBasicUtils.getAppVersionCode(CJPayHostInfo.applicationContext)));
        setParameter(stringBuffer, "device_platform", "android");
        setParameter(stringBuffer, "os_version", String.valueOf(Build.VERSION.RELEASE));
        setParameter(stringBuffer, "os_api", String.valueOf(Build.VERSION.SDK_INT));
        setParameter(stringBuffer, "device_model", String.valueOf(Build.MODEL));
        setParameter(stringBuffer, "sdk_version_code", str2);
        setParameter(stringBuffer, "device_brand", Build.MANUFACTURER.toLowerCase());
        String settingsInfo = getSettingsInfo("settings_time");
        try {
            if (!TextUtils.isEmpty(settingsInfo) && Long.parseLong(settingsInfo) > 0) {
                setParameter(stringBuffer, "settings_time", settingsInfo);
            } else {
                setParameter(stringBuffer, "settings_time", "0");
            }
        } catch (Exception unused) {
            setParameter(stringBuffer, "settings_time", "0");
        }
        if (map2 != null && map2.size() > 0) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(entry.getKey(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    setParameter(stringBuffer, (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
        }
        ICJPayCallback iCJPayCallback = new ICJPayCallback() { // from class: com.android.ttcjpaysdk.base.settings.CJPaySettingsManager.1
            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onResponse(final JSONObject jSONObject) {
                CJPayThreadUtils.getInstance().runOnWorkThread(new Runnable() { // from class: com.android.ttcjpaysdk.base.settings.CJPaySettingsManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            CJPaySettingsManager.this.settingsDiff(jSONObject);
                            CJPaySettingsManager.this.parseSettings(jSONObject);
                            CJPaySettingsManager.this.setSettingsInfo(CJPaySettingsManager.SETTINGS_FLAG, CJPaySettingsManager.SETTINGS_FLAG_VALUE);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("is_successful", "0");
                            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_settings_common_fetch", jSONObject2);
                        } catch (Exception unused2) {
                        }
                    }
                });
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onFailure(JSONObject jSONObject) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("is_successful", "1");
                    if (CJPaySettingsManager.SETTINGS_FLAG_VALUE.equals(CJPaySettingsManager.this.getSettingsInfo(CJPaySettingsManager.SETTINGS_FLAG))) {
                        jSONObject2.put("is_cache", "1");
                    } else {
                        jSONObject2.put("is_cache", "0");
                    }
                } catch (Exception unused2) {
                }
                CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_settings_common_fetch", jSONObject2);
            }
        };
        CJPayNetworkManager.get(stringBuffer.toString(), new HashMap(), iCJPayCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void settingsDiff(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject optJSONObject;
        if (SETTINGS_FLAG_VALUE.equals(getSettingsInfo(SETTINGS_FLAG))) {
            ArrayList<String> arrayList = new ArrayList<>();
            try {
                jSONObject2 = jSONObject.getJSONObject("data");
            } catch (Throwable unused) {
            }
            if (jSONObject2 == null || (optJSONObject = jSONObject2.optJSONObject("settings")) == null) {
                return;
            }
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                if (!getSettingsInfo(str).equals(optJSONObject.opt(str).toString())) {
                    arrayList.add(str);
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                Collections.sort(arrayList);
                monitorSettingsDiff(arrayList, size);
                logSettingsDiff(arrayList);
            }
        }
    }

    private void monitorSettingsDiff(ArrayList<String> arrayList, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("newcjpaysdk_settings_diff_keys", arrayList.toString());
            jSONObject2.put("newcjpaysdk_settings_diff_count", i);
            CJPayCallBackCenter.getInstance().onMonitor("settings_diff_monitor", jSONObject, jSONObject2, new JSONObject());
        } catch (Exception unused) {
        }
    }

    private void logSettingsDiff(ArrayList<String> arrayList) {
        CJLogger.i("newcjpaysdk_settings_diff_keys_" + String.valueOf(CJPayBasicUtils.getAppVersionCode(CJPayHostInfo.applicationContext)), arrayList.toString(), false);
    }

    private void setParameter(StringBuffer stringBuffer, String str, String str2) {
        stringBuffer.append("&");
        stringBuffer.append(str);
        stringBuffer.append("=");
        stringBuffer.append(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void parseSettings(JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = jSONObject.getJSONObject("data");
        } catch (Exception unused) {
        }
        if (jSONObject2 == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject2.optJSONObject("settings");
        if (optJSONObject == null) {
            return;
        }
        setSettingsInfo("settings_time", jSONObject2.optString("settings_time", ""));
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object opt = optJSONObject.opt(str);
            if (opt != null) {
                setSettingsInfo(str, opt.toString());
            }
        }
    }

    private SharedPreferences getSp() {
        if (sSharedPreferences == null && CJPayHostInfo.applicationContext != null) {
            try {
                SharedPreferences sharedPreferences = CJPayHostInfo.applicationContext.getSharedPreferences(FILE, 0);
                sSharedPreferences = sharedPreferences;
                return sharedPreferences;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return sSharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setSettingsInfo(String str, String str2) {
        if (getSp() != null) {
            getSp().edit().putString(str, str2).apply();
        }
    }

    public synchronized String getSettingsInfo(String str) {
        return getSp() != null ? getSp().getString(str, "") : "";
    }

    public void setHostDomain(String str) {
        if (getSp() != null) {
            getSp().edit().putString("host_domain", str).apply();
        }
    }

    public String getHostDomain() {
        return getSp() != null ? getSp().getString("cjpay_host_domain", "") : "";
    }

    private String getFastPaySettings() {
        return getSp() != null ? getSp().getString("fast_pay", "") : "";
    }

    public int getFastPayTimeout() {
        try {
            return new JSONObject(getFastPaySettings()).optInt("time_out", -1);
        } catch (JSONException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int getFastPayQueryMaxTimes() {
        try {
            return new JSONObject(getFastPaySettings()).optInt("query_max_times", 2);
        } catch (JSONException e) {
            e.printStackTrace();
            return 2;
        }
    }

    public String getABSettings() {
        return getInstance().getSettingsInfo("ab_settings");
    }

    private String getABSettingsLibra() {
        return getInstance().getSettingsInfo("ab_settings_libra");
    }

    public JSONObject getLibraConfigFromSettings() {
        JSONObject jSONObject = new JSONObject();
        try {
            return new JSONObject(getABSettingsLibra());
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public InsuranceConfiguration getInsuranceConfig() {
        InsuranceConfiguration insuranceConfiguration = new InsuranceConfiguration();
        try {
            return (InsuranceConfiguration) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(new JSONObject(getABSettings()).optJSONObject("ab_account_insurance"), InsuranceConfiguration.class), InsuranceConfiguration.class, "com.byted.broadcast.lite");
        } catch (JSONException e) {
            e.printStackTrace();
            return insuranceConfiguration;
        }
    }

    public BrandPromotion getBrandPromotion() {
        if (brandPromotion == null) {
            brandPromotion = new BrandPromotion();
            try {
                brandPromotion = (BrandPromotion) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(new JSONObject(getABSettings()).optJSONObject("ab_brand_promotion"), BrandPromotion.class), BrandPromotion.class, "com.byted.broadcast.lite");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return brandPromotion;
    }

    public ReuseHostDomain getHostDomainInfo() {
        if (reuseHostDomain == null) {
            reuseHostDomain = new ReuseHostDomain();
            try {
                reuseHostDomain = ReuseHostDomain.fromJson(getInstance().getSettingsInfo("new_cjpay_host_domain"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return reuseHostDomain;
    }

    public WebViewCommonConfig getWebViewCommonConfig() {
        if (webViewCommonConfig == null) {
            webViewCommonConfig = new WebViewCommonConfig();
            try {
                webViewCommonConfig = WebViewCommonConfig.fromJson(getInstance().getSettingsInfo("webview_common_config"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return webViewCommonConfig;
    }
}
