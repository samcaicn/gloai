package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.framwork.core.e.a.k;
import com.bytedance.services.apm.api.IHttpService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SDKMonitor implements com.bytedance.framwork.core.e.b.b {
    private static final int BIT_API_ALL_SAMPLE = 1;
    private static final String KEY_DEBUG_UUID = "_debug_uuid";
    private static final String KEY_SELF_DEBUG_MESSAGE = "_debug_self";
    private static final int SDK_VERSION = 400;
    static AtomicLong atomicLong = new AtomicLong(0);
    private static long sid;
    private String mAid;
    private volatile JSONObject mAllowLogType;
    private volatile List<String> mAllowReportList;
    private volatile List<Pattern> mAllowReportPatterns;
    private volatile JSONObject mAllowService;
    private volatile List<String> mBlockReportList;
    private volatile List<Pattern> mBlockReportPatterns;
    private Map<String, String> mCommonParams;
    private Context mContext;
    private volatile int mDisableReportApiError;
    private volatile long mFetchSettingInterval;
    private volatile boolean mHasInit;
    private JSONObject mHeaderInfo;
    private volatile IHttpService mHttpService;
    private IGetExtendParams mIGetExtendParams;
    private boolean mOversea;
    private volatile int mReportCount;
    private volatile int mReportInterval;
    private volatile int mReportSLA;
    private volatile long mLastFetchSettingTime = 0;
    private List<String> mConfigUrls = new LinkedList();
    private volatile boolean mIsEncrypt = true;
    private volatile boolean mConfigExit = false;
    private com.bytedance.framwork.core.sdkmonitor.b mCacheData = new com.bytedance.framwork.core.sdkmonitor.b();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IGetExtendParams {
        Map<String, String> getCommonParams();

        String getSessionId();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        String a();
    }

    public void flushBuffer() {
    }

    public void flushBuffer(a aVar) {
    }

    static /* synthetic */ void access$000(SDKMonitor sDKMonitor, Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
        sDKMonitor.initMonitor((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), jSONObject, (IGetExtendParams) ZeusTransformUtils.wrapperContextForParams(iGetExtendParams, IGetExtendParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public SDKMonitor(String str) {
        this.mAid = str;
    }

    public boolean init(Context context, JSONObject jSONObject, b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 == null) {
            return init(context2, jSONObject, new IGetExtendParams() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public Map<String, String> getCommonParams() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public String getSessionId() {
                    return null;
                }
            });
        }
        return init(context2, jSONObject, new IGetExtendParams(this, bVar2) { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.4
            final /* synthetic */ b a;
            final /* synthetic */ SDKMonitor b;

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                return null;
            }

            {
                b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = bVar3;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return this.a.a();
            }
        });
    }

    public boolean init(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IGetExtendParams iGetExtendParams2 = (IGetExtendParams) ZeusTransformUtils.wrapperContextForParams(iGetExtendParams, IGetExtendParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mHasInit) {
            return true;
        }
        this.mHasInit = true;
        sid = System.currentTimeMillis();
        com.bytedance.framwork.core.e.a.c.d.a(com.bytedance.framwork.core.e.a.c.c.a());
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable(this, context2, jSONObject, iGetExtendParams2) { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.5
            final /* synthetic */ Context a;
            final /* synthetic */ JSONObject b;
            final /* synthetic */ IGetExtendParams c;
            final /* synthetic */ SDKMonitor d;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                IGetExtendParams iGetExtendParams3 = (IGetExtendParams) ZeusTransformUtils.wrapperContextForParams(iGetExtendParams2, IGetExtendParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.a = ZeusTransformUtils.wrapperContext(context3, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = jSONObject;
                this.c = iGetExtendParams3;
            }

            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.access$000(this.d, this.a, this.b, this.c);
                if (this.d.mConfigExit) {
                    this.d.mCacheData.a(this.d);
                }
            }
        }, 5000L);
        return true;
    }

    public boolean isHasInit() {
        return this.mHasInit;
    }

    private void initMonitor(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IGetExtendParams iGetExtendParams2 = (IGetExtendParams) ZeusTransformUtils.wrapperContextForParams(iGetExtendParams, IGetExtendParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || jSONObject == null) {
            return;
        }
        this.mHasInit = true;
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mHeaderInfo = jSONObject;
        try {
            jSONObject.put(Api.KEY_AID, this.mAid);
            this.mHeaderInfo.put("os", "Android");
            this.mHeaderInfo.put("device_platform", "android");
            this.mHeaderInfo.put("os_version", Build.VERSION.RELEASE);
            this.mHeaderInfo.put("os_api", Build.VERSION.SDK_INT);
            this.mHeaderInfo.put("device_model", Build.MODEL);
            this.mHeaderInfo.put("device_brand", Build.BRAND);
            this.mHeaderInfo.put("device_manufacturer", Build.MANUFACTURER);
            this.mHeaderInfo.put("sdkmonitor_version", "2.0.36-rc.4");
            this.mHeaderInfo.put("monitor_from", HotsoonAd.AdType.TYPE_SDK);
            if (TextUtils.isEmpty(this.mHeaderInfo.optString("package_name"))) {
                this.mHeaderInfo.put("package_name", context2.getPackageName());
            }
            PackageInfo packageInfo = null;
            if (TextUtils.isEmpty(this.mHeaderInfo.optString("version_name"))) {
                packageInfo = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0);
                this.mHeaderInfo.put("version_name", packageInfo.versionName);
            }
            if (TextUtils.isEmpty(this.mHeaderInfo.optString(Api.KEY_VERSION_CODE))) {
                if (packageInfo == null) {
                    packageInfo = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0);
                }
                this.mHeaderInfo.put(Api.KEY_VERSION_CODE, packageInfo.versionCode);
            }
            this.mIGetExtendParams = iGetExtendParams2;
            if (iGetExtendParams2 == null) {
                this.mIGetExtendParams = new IGetExtendParams() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.6
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public Map<String, String> getCommonParams() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public String getSessionId() {
                        return null;
                    }
                };
            }
            Map<String, String> commonParams = this.mIGetExtendParams.getCommonParams();
            this.mCommonParams = commonParams;
            if (commonParams == null) {
                this.mCommonParams = new HashMap();
            }
            this.mOversea = TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.mCommonParams.get("oversea"), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "1");
            this.mCommonParams.put(Api.KEY_AID, this.mAid);
            this.mCommonParams.put(Api.KEY_DEVICE_ID, this.mHeaderInfo.optString(Api.KEY_DEVICE_ID));
            this.mCommonParams.put("device_platform", "android");
            this.mCommonParams.put("package_name", this.mHeaderInfo.optString("package_name"));
            this.mCommonParams.put(Api.KEY_CHANNEL, this.mHeaderInfo.optString(Api.KEY_CHANNEL));
            this.mCommonParams.put(Api.KEY_APP_VERSION, this.mHeaderInfo.optString(Api.KEY_APP_VERSION));
            this.mCommonParams.put("sdkmonitor_version", "2.0.36-rc.4");
            this.mCommonParams.put("minor_version", "1");
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "initSDK:" + this.mAid + " " + this.mCommonParams);
            }
            k.a(context2);
            k.a(this.mCommonParams);
            k.a(this.mAid, com.bytedance.framwork.core.e.c.c.a(this.mHeaderInfo));
            this.mHttpService = (IHttpService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(IHttpService.class), IHttpService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            initConfig();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IHttpService getHttpService() {
        if (this.mHttpService == null) {
            this.mHttpService = (IHttpService) ZeusTransformUtils.preCheckCast(com.bytedance.news.common.service.manager.d.a(IHttpService.class), IHttpService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return this.mHttpService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetConfigUrls(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || com.bytedance.framwork.core.e.c.d.a(list2)) {
            return;
        }
        this.mConfigUrls.clear();
        this.mConfigUrls.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetReportUrls(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || com.bytedance.framwork.core.e.c.d.a(list2)) {
            return;
        }
        com.bytedance.framwork.core.e.a.d.a().a(this.mAid, list2);
    }

    private void initConfig() {
        SharedPreferences sp = getSp();
        String string = sp.getString("monitor_net_config", null);
        this.mLastFetchSettingTime = sp.getLong("monitor_configure_refresh_time", 0L);
        boolean z = sp.getInt("monitor_config_update", 0) == 1;
        com.bytedance.framwork.core.e.b.a.a().a(this);
        if (!TextUtils.isEmpty(string)) {
            try {
                this.mConfigExit = true;
                JSONObject jSONObject = new JSONObject(string);
                if (!z) {
                    jSONObject.remove("report_host_new");
                }
                updateConfig(jSONObject);
            } catch (Exception unused) {
                Log.e("monitor_config", "config error");
            }
        }
        updateConfigFromNet(false);
    }

    private SharedPreferences getSp() {
        String a2 = glide.a(this.mContext);
        return this.mContext.getSharedPreferences("monitor_config" + this.mAid + a2, 0);
    }

    void updateConfigFromNet(boolean z) {
        if (this.mFetchSettingInterval < 600) {
            this.mFetchSettingInterval = 600L;
        }
        if ((z || needUpdateConfigFromNet()) && g.a(this.mContext)) {
            final long j = this.mLastFetchSettingTime;
            synchronized (SDKMonitor.class) {
                this.mLastFetchSettingTime = System.currentTimeMillis();
            }
            try {
                com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.7
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (SDKMonitor.this.mCommonParams != null) {
                                Iterator it = SDKMonitor.this.mConfigUrls.iterator();
                                while (it.hasNext()) {
                                    StringBuilder addParamsToURL = SDKMonitor.this.addParamsToURL((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                                    addParamsToURL.append("&encrypt=close");
                                    addParamsToURL.append("&last_request_timestamp=" + j);
                                    String sb = addParamsToURL.toString();
                                    if (k.d()) {
                                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "url:" + sb);
                                    }
                                    try {
                                        byte[] b2 = SDKMonitor.this.getHttpService() != null ? SDKMonitor.this.getHttpService().doGet(sb, null).b() : g.a(sb, null, SDKMonitor.this.mIsEncrypt);
                                        if (b2 != null) {
                                            JSONObject jSONObject = new JSONObject(new String(b2));
                                            if (k.d()) {
                                                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "resultJSON:" + jSONObject);
                                            }
                                            SDKMonitor.this.updateToSP(jSONObject.optJSONObject("data"));
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            if (!SDKMonitor.this.mConfigExit) {
                                SDKMonitor.this.mConfigExit = true;
                                SDKMonitor.this.mCacheData.a(SDKMonitor.this);
                            }
                            th2.printStackTrace();
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    private boolean needUpdateConfigFromNet() {
        return (System.currentTimeMillis() - this.mLastFetchSettingTime) / 1000 > this.mFetchSettingInterval;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToSP(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            updateConfig(jSONObject);
            SharedPreferences.Editor edit = getSp().edit();
            edit.putLong("monitor_configure_refresh_time", System.currentTimeMillis());
            edit.putInt("monitor_config_update", 1);
            edit.putString("monitor_net_config", jSONObject.toString());
            edit.apply();
            if (this.mConfigExit) {
                return;
            }
            this.mConfigExit = true;
            this.mCacheData.a(this);
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "updateToSP", th);
        }
    }

    synchronized void updateConfig(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject a2 = com.bytedance.a.a.d.a(jSONObject, e.a, e.d);
        if (a2 != null) {
            JSONObject optJSONObject = a2.optJSONObject(e.f);
            if (optJSONObject != null) {
                this.mFetchSettingInterval = optJSONObject.optLong(e.g, 1200L);
            }
            if (this.mFetchSettingInterval < 600) {
                this.mFetchSettingInterval = 600L;
            }
            JSONObject optJSONObject2 = a2.optJSONObject(e.h);
            if (optJSONObject2 != null) {
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray optJSONArray = optJSONObject2.optJSONArray("hosts");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        int length = optJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String string = optJSONArray.getString(i);
                            if (this.mOversea && (string.contains(".snssdk.") || string.contains(".toutiao."))) {
                                arrayList.clear();
                                break;
                            }
                            if (!TextUtils.isEmpty(string) && string.indexOf(46) > 0) {
                                arrayList.add(string);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (!arrayList.isEmpty()) {
                    com.bytedance.framwork.core.e.a.d.a().a(this.mAid, arrayList);
                }
                int i2 = 60;
                this.mReportInterval = optJSONObject2.optInt("uploading_interval", 60);
                if (this.mReportInterval >= 0) {
                    i2 = this.mReportInterval;
                }
                this.mReportInterval = i2;
                com.bytedance.framwork.core.e.a.e.a().a(this.mReportInterval * 1000);
                int i3 = 100;
                this.mReportCount = optJSONObject2.optInt("once_max_count", 100);
                if (this.mReportCount >= 0) {
                    i3 = this.mReportCount;
                }
                this.mReportCount = i3;
                this.mIsEncrypt = optJSONObject2.optBoolean("enable_encrypt", true);
                com.bytedance.framwork.core.e.a.d.a().a(this.mAid, this.mIsEncrypt);
            }
        }
        if (jSONObject.length() <= 0) {
            return;
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject(e.b);
        if (optJSONObject3 != null) {
            this.mAllowService = optJSONObject3.optJSONObject("allow_service_name");
            this.mAllowLogType = optJSONObject3.optJSONObject("allow_log_type");
        }
        JSONObject a3 = com.bytedance.a.a.d.a(jSONObject, e.c, e.e);
        if (a3 != null) {
            this.mDisableReportApiError = a3.optInt("enable_api_error_upload", 0);
            this.mReportSLA = a3.optInt("enable_api_all_upload", 0);
            this.mBlockReportList = com.bytedance.framwork.core.e.c.d.a(a3, "api_block_list");
            this.mBlockReportPatterns = com.bytedance.framwork.core.e.c.d.b(a3, "api_block_list");
            this.mAllowReportList = com.bytedance.framwork.core.e.c.d.a(a3, "api_allow_list");
            this.mAllowReportPatterns = com.bytedance.framwork.core.e.c.d.b(a3, "api_allow_list");
        }
    }

    public boolean getServiceSwitch(String str) {
        return (this.mAllowService == null || TextUtils.isEmpty(str) || this.mAllowService.opt(str) == null) ? false : true;
    }

    public boolean getLogTypeSwitch(String str) {
        return (this.mAllowLogType == null || TextUtils.isEmpty(str) || this.mAllowLogType.opt(str) == null) ? false : true;
    }

    public int getNetWorkType() {
        return NetworkUtils.getNetworkType(this.mContext).getValue();
    }

    @Override // com.bytedance.framwork.core.e.b.b
    public void onTimeEvent(long j) {
        if (this.mFetchSettingInterval <= 0) {
            return;
        }
        updateConfigFromNet(false);
    }

    public JSONObject reportJsonHeaderInfo() {
        return this.mHeaderInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StringBuilder addParamsToURL(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isDigitsOnly(str) && this.mCommonParams != null) {
            if (!str.contains("?")) {
                sb.append("?");
            }
            appendUrlParam(sb, Api.KEY_SDK_VERSION, String.valueOf(400));
            Map<String, String> map = this.mCommonParams;
            if (map != null && map.size() > 0) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry.getKey() != null) {
                        appendUrlParam(sb, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                }
            }
        }
        return sb;
    }

    private StringBuilder appendUrlParam(StringBuilder sb, String str, String str2) {
        if (sb.charAt(sb.length() - 1) != '?') {
            sb.append("&");
        }
        sb.append(encode(str, "UTF-8"));
        sb.append('=');
        sb.append(encode(str2, "UTF-8"));
        return sb;
    }

    private static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private String getSessionId() {
        IGetExtendParams iGetExtendParams = this.mIGetExtendParams;
        if (iGetExtendParams != null) {
            return iGetExtendParams.getSessionId();
        }
        return null;
    }

    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new h(str, i, jSONObject, null, null, jSONObject2, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, i, jSONObject, null, null, jSONObject2, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        monitorStatusAndDuration(str, i, null, jSONObject);
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorStatusAndDuration(str, 0, jSONObject, jSONObject2);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new h(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new h(str, i, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, i, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorSLA(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new com.bytedance.framwork.core.sdkmonitor.a("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.8
                    @Override // java.lang.Runnable
                    public void run() {
                        SDKMonitor.this.handleNetSLA(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorApiError(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new com.bytedance.framwork.core.sdkmonitor.a("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.9
                    @Override // java.lang.Runnable
                    public void run() {
                        SDKMonitor.this.handleApiError(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    void monitorServiceAsync(final String str, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final JSONObject jSONObject4, final long j) {
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.10
            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.monitorService(str, i, jSONObject, jSONObject2, jSONObject3, jSONObject4, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void monitorService(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
        if (jSONObject4 == null) {
            try {
                jSONObject4 = new JSONObject();
            } catch (Throwable unused) {
                return;
            }
        }
        jSONObject4.put("log_type", "service_monitor");
        jSONObject4.put("service", str);
        jSONObject4.put("status", i);
        jSONObject4.put("network_type", getNetWorkType());
        jSONObject4.put("value", jSONObject);
        if (jSONObject2 != null) {
            jSONObject4.put(Api.COL_CAT, jSONObject2);
        }
        if (jSONObject3 != null) {
            jSONObject4.put("metric", jSONObject3);
        }
        if (jSONObject4.isNull("timestamp")) {
            jSONObject4.put("timestamp", j);
        }
        if (!TextUtils.isEmpty(getSessionId())) {
            jSONObject4.put(Api.KEY_SESSION_ID, getSessionId());
        }
        if (getServiceSwitch(str)) {
            addDebugMessage(jSONObject4);
            com.bytedance.framwork.core.e.a.h.a().a(Long.parseLong(this.mAid), jSONObject4);
        }
    }

    public void monitorCommonLog(String str, JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.a(new c(str, jSONObject, System.currentTimeMillis()));
            } else {
                monitorCommonLogAsync(str, jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void flushReport() {
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.11
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.framwork.core.e.a.e.a().c();
            }
        });
    }

    public void flushReport(a aVar) {
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable(this, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.2
            final /* synthetic */ a a;
            final /* synthetic */ SDKMonitor b;

            {
                a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(r4, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = aVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.framwork.core.e.a.e.a().c();
                } finally {
                    this.a.a(false);
                }
            }
        });
    }

    void monitorCommonLogAsync(final String str, final JSONObject jSONObject, final long j) {
        com.bytedance.framwork.core.e.b.a.a().a(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.monitorCommonLogInternal(str, jSONObject, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void monitorCommonLogInternal(String str, JSONObject jSONObject, long j) {
        try {
            jSONObject.put("log_type", str);
            jSONObject.put("network_type", getNetWorkType());
            if (!TextUtils.isEmpty(getSessionId())) {
                jSONObject.put(Api.KEY_SESSION_ID, getSessionId());
            }
            if (jSONObject.isNull("timestamp")) {
                jSONObject.put("timestamp", j);
            }
            if (getLogTypeSwitch(str)) {
                addDebugMessage(jSONObject);
                com.bytedance.framwork.core.e.a.h.a().a(Long.parseLong(this.mAid), jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    void handleNetSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        if (isMatchBlackURI(str) || !g.a(this.mContext)) {
            return;
        }
        JSONObject packLog = packLog("api_all", j, j2, str, str2, str3, i);
        combineJson(packLog, jSONObject);
        if ((packLog == null || !isMatchAllowURI(str)) && this.mReportSLA == 0) {
            return;
        }
        try {
            packLog.put("hit_rules", 1);
            addDebugMessage(packLog);
            com.bytedance.framwork.core.e.a.h.a().a(Long.parseLong(this.mAid), packLog);
        } catch (JSONException unused) {
        }
    }

    void handleApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
        if (this.mDisableReportApiError == 1 || isMatchBlackURI(str)) {
            return;
        }
        JSONObject packLog = packLog("api_error", j, j2, str, str2, str3, i);
        combineJson(packLog, jSONObject);
        if (packLog == null || packLog.length() <= 0) {
            return;
        }
        addDebugMessage(packLog);
        com.bytedance.framwork.core.e.a.h.a().a(Long.parseLong(this.mAid), packLog);
    }

    private boolean isMatchAllowURI(String str) {
        return isMatch(str, this.mAllowReportList, this.mAllowReportPatterns);
    }

    private boolean isMatchBlackURI(String str) {
        return isMatch(str, this.mBlockReportList, this.mBlockReportPatterns);
    }

    private boolean isMatch(String str, List<String> list, List<Pattern> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!com.bytedance.framwork.core.e.c.d.a(list3)) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (str.contains((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        try {
            String path = new URI(str).getPath();
            if (!com.bytedance.framwork.core.e.c.d.a(list4)) {
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    if (((Pattern) ZeusTransformUtils.preCheckCast(it2.next(), Pattern.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).matcher(path).matches()) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private void combineJson(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put(str, jSONObject2.get(str));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private JSONObject packLog(String str, long j, long j2, String str2, String str3, String str4, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", str);
            jSONObject.put(Api.KEY_DURATION, j);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(AppConstants.BUNDLE_URI, Uri.parse(str2));
            }
            if (j2 > 0) {
                jSONObject.put("timestamp", j2);
            }
            jSONObject.put("status", i);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("ip", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("trace_code", str4);
            } else {
                jSONObject.put("trace_code", "");
            }
            jSONObject.put("network_type", getNetWorkType());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private void addDebugMessage(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Api.KEY_AID, this.mAid);
            com.bytedance.framwork.core.e.c.a.a(jSONObject2);
            jSONObject2.put("process_name", com.bytedance.framwork.core.e.c.e.a(this.mContext));
            jSONObject2.put(KEY_DEBUG_UUID, sid + "_" + atomicLong.getAndAdd(1L));
            jSONObject.put(KEY_SELF_DEBUG_MESSAGE, jSONObject2);
        } catch (Exception unused) {
        }
    }
}
