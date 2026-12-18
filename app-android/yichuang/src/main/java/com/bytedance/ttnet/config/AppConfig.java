package com.bytedance.ttnet.config;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionClassManager;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.frameworks.baselib.network.dispatcher.RequestQueue;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.commonparam.CommonParamConfig;
import com.bytedance.frameworks.baselib.network.http.commonparam.CommonParamManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetSsCallConfig;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.SsCronetHttpClient;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowApiHttpException;
import com.bytedance.frameworks.baselib.network.http.impl.CookieManagerWrap;
import com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3Builder;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine;
import com.bytedance.geckox.net.Api;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.c;
import com.bytedance.ttnet.f.c_;
import com.bytedance.ttnet.utils.TtnetUtil;
import com.bytedance.ttnet.utils.a;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AppConfig implements WeakHandler.IHandler, ConnectionClassManager.ConnectionClassStateChangeListener, NetworkParams.ApiRequestInterceptor, NetworkParams.CdnConnectionQualitySamplerHook, NetworkParams.ConnectionQualitySamplerHook, NetworkParams.CookieShareInterceptor, SsCronetHttpClient.ICronetBootFailureChecker, SsCronetHttpClient.ICronetHttpDnsConfig, c.InterfaceC0106c {
    static final int CONTINUOUS_FAILURES_TO_CLOSE_CRONET = 5;
    static final int CRONET_TRY_REBOOT_HOURS = 1;
    private static final int INVALID_VALUE = Integer.MIN_VALUE;
    static final String KEY_ADD_DEVICE_FINGERPRINT_OPEN = "add_device_fingerprint_open";
    static final String KEY_ADD_SS_QUERIES_HEADER_OPEN = "add_ss_queries_header_open";
    static final String KEY_ADD_SS_QUERIES_OPEN = "add_ss_queries_open";
    static final String KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN = "add_ss_queries_plaintext_open";
    static final String KEY_API_HTTP_HOST_LIST = "api_http_host_list";
    static final String KEY_CDN_SAMPLE_BAND_WIDTH_ENABLED = "cdn_sample_band_width_enabled";
    static final String KEY_CHROMIUM_BOOT_FAILURES = "chromium_boot_failures";
    static final String KEY_CHROMIUM_BOOT_FAILURES_TIMESTAMP = "chromium_boot_failures_timestamp";
    static final String KEY_COLLECT_RECENT_PAGE_INFO_ENABLE = "collect_recent_page_info_enable";
    static final String KEY_COMMON_PARAMS_CONFIG = "add_common_params";
    static final String KEY_CONCURRENT_REQUEST_CONFIG = "concurrent_request_config";
    static final String KEY_CRONET_SO_PATH = "cronet_so_path";
    static final String KEY_CRONET_VERSION = "cronet_version";
    static final String KEY_DETECT_NATIVE_PAGE = "detect_native_page";
    static final String KEY_DETECT_OPEN = "detect_open";
    static final String KEY_DISABLE_FRAMED_TRANSPORT = "disable_framed_transport";
    static final String KEY_DYNAMIC_ADJUST_THREADPOOL_SIZE_OPEN = "dynamic_adjust_threadpool_size_open";
    static final String KEY_ENCRYPT_SWITCH = "android_log_encrypt_switch";
    static final String KEY_HTTP_DNS_ENABLED = "http_dns_enabled";
    static final String KEY_HTTP_SHOW_HIJACK = "http_show_hijack";
    static final String KEY_HTTP_VERIFY_SIGN = "http_verify_sign";
    static final String KEY_IMAGE_TTNET_ENABLED = "image_ttnet_enabled";
    static final String KEY_OK_HTTP3_OPEN = "ok_http3_open";
    static final String KEY_OK_HTTP_OPEN = "ok_http_open";
    static final String KEY_SAMPLE_BAND_WIDTH_ENABLED = "sample_band_width_enabled";
    static final String KEY_SHARE_COOKIE_HOST_LIST = "share_cookie_host_list";
    static final String KEY_TNC_HOST_ARRAYS = "send_tnc_host_arrays";
    static final String KEY_TNC_UPDATE_INTERVAL = "tnc_update_interval";
    static final String KEY_USE_HTTP_DNS = "use_http_dns";
    static final String KEY_USE_HTTP_DNS_REFETCH_ON_EXPIRE = "use_http_dns_refetch_on_expire";
    static final int MSG_CONFIG_ERROR = 102;
    static final int MSG_CONFIG_OK = 101;
    static final int MSG_TNC_COLDSTART_DELAY = 104;
    static final int MSG_TNC_POLLING = 103;
    static final String SP_SS_APP_CONFIG = "ss_app_config";
    private static final String SYNC_MAIN_PROCESS_CONFIG_ACTION = "com.bytedance.ttnet.config.appconfig.SYNC_MAIN_PROCESS_CONFIG";
    static final String TAG = "AppConfig";
    private static AppConfig mInstance = null;
    private static ArrayList<String> sBlockModelList = null;
    static boolean sCronetUnsupportedModel = false;
    static boolean sDisableFallbackReasonBoot = false;
    static boolean sForceNotUseCronet = false;
    private static boolean sForceNotUseCronetHttpDns = false;
    private static String sPackageName = null;
    private static boolean sTestDeviceFingerPrint = false;
    private static boolean sTestSsQueries = false;
    private static int sUseHttpDns = -1;
    private static int sUseHttpDnsRefetchOnExpire = -1;
    private int mAddDeviceFingerprintOpen;
    private int mAddSsQueriesHeaderOpen;
    private int mAddSsQueriesOpen;
    private int mAddSsQueriesPlaintextOpen;
    private List<String> mApiHttpHostList;
    private int mCdnSampleBandWidthEnabled;
    private int mChromiumBootFailures;
    private long mChromiumBootFailuresTimestamp;
    private int mCollectRecentPageInfoEnable;
    private AtomicBoolean mConfigUpdating;
    private final Context mContext;
    private String mCronetSoPath;
    private int mCronetVersion;
    private int mDetectNativePage;
    private int mDetectOpen;
    private int mDynamicAdjustThreadPoolSizeOpen;
    private volatile int mEncryptSwitch;
    private volatile boolean mEncryptSwitchFromSP;
    private String mFrontierUrls;
    final WeakHandler mHandler;
    private int mHttpDnsEnabled;
    private int mImageTtnetEnabled;
    private final boolean mIsMainProcess;
    private AtomicLong mLastRefreshTime;
    private volatile boolean mLocalLoaded;
    private final Object mLock;
    private int mOkHttp3Open;
    private int mOkHttpOpen;
    private int mSampleBandWidthEnabled;
    private List<String> mShareCookieHostList;
    private String mTncEtag;
    private List<String> mTncHostArrays;
    private AtomicInteger mTncUpdateInterval;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends ThreadPlus {
        a(String str) {
            super(str);
        }

        @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
        public void run() {
            AppConfig.this.tryLoadDomainConfig4OtherProcess();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends ThreadPlus {
        final /* synthetic */ c.EnumC0108c a;
        final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, c.EnumC0108c enumC0108c, boolean z) {
            super(str);
            this.a = enumC0108c;
            this.b = z;
        }

        @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
        public void run() {
            AppConfig.this.updateConfig(this.a, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c extends ThreadPlus {
        final /* synthetic */ Map a;
        final /* synthetic */ AppConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AppConfig appConfig, String str, Map map) {
            super(str);
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = appConfig;
            this.a = map2;
        }

        @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
        public void run() {
            TTNetInit.getTTNetDepend().saveMapToProvider((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a);
            Intent intent = new Intent(AppConfig.SYNC_MAIN_PROCESS_CONFIG_ACTION);
            if (!TextUtils.isEmpty(AppConfig.sPackageName)) {
                intent.setPackage(AppConfig.sPackageName);
            }
            ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.mContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).sendBroadcast(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends PluginBroadcastReceiver {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        class a extends ThreadPlus {
            a(d dVar, String str) {
                super(str);
            }

            @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
            public void run() {
                glide.b().a();
            }
        }

        d() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent == null || !AppConfig.SYNC_MAIN_PROCESS_CONFIG_ACTION.equals(intent.getAction())) {
                return;
            }
            new a(this, "SyncMainProcessConfig").start();
        }
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        sBlockModelList = arrayList;
        sCronetUnsupportedModel = false;
        arrayList.add("MI PAD 2");
        sBlockModelList.add("YT3-X90L");
        sBlockModelList.add("YT3-X90F");
        sBlockModelList.add("GT-810");
        sForceNotUseCronetHttpDns = false;
        sTestSsQueries = false;
        sTestDeviceFingerPrint = false;
    }

    private AppConfig(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mLastRefreshTime = new AtomicLong(0L);
        this.mConfigUpdating = new AtomicBoolean(false);
        this.mLock = new Object();
        this.mLocalLoaded = false;
        this.mFrontierUrls = "";
        this.mOkHttpOpen = 0;
        this.mOkHttp3Open = 0;
        this.mChromiumBootFailures = 0;
        this.mChromiumBootFailuresTimestamp = 0L;
        this.mHttpDnsEnabled = 0;
        this.mDetectOpen = 0;
        this.mDetectNativePage = 1;
        this.mCollectRecentPageInfoEnable = 1;
        this.mAddSsQueriesOpen = 0;
        this.mAddSsQueriesHeaderOpen = 0;
        this.mAddSsQueriesPlaintextOpen = 1;
        this.mImageTtnetEnabled = 1;
        this.mSampleBandWidthEnabled = 1;
        this.mCdnSampleBandWidthEnabled = 1;
        this.mAddDeviceFingerprintOpen = 1;
        this.mDynamicAdjustThreadPoolSizeOpen = 1;
        this.mCronetSoPath = "";
        this.mShareCookieHostList = new CopyOnWriteArrayList();
        this.mCronetVersion = 0;
        this.mApiHttpHostList = new CopyOnWriteArrayList();
        this.mTncEtag = "";
        this.mTncUpdateInterval = new AtomicInteger(10800);
        this.mTncHostArrays = new CopyOnWriteArrayList();
        this.mHandler = new WeakHandler(Looper.getMainLooper(), this);
        this.mContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mIsMainProcess = z;
    }

    private void getEncryptSwitchFromSP() {
        if (this.mEncryptSwitchFromSP) {
            return;
        }
        this.mEncryptSwitch = this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0).getInt(KEY_ENCRYPT_SWITCH, 0);
        this.mEncryptSwitchFromSP = true;
    }

    @Deprecated
    public static boolean getHttpVerifySign() {
        return true;
    }

    @Deprecated
    public static boolean getHttpsRetryHttp() {
        return false;
    }

    @Deprecated
    public static boolean getHttpsShowHijack() {
        return true;
    }

    @Deprecated
    public static boolean getHttpsToHttp() {
        return false;
    }

    public static AppConfig getInstance(Context context) {
        AppConfig appConfig;
        NetworkParams.CookieShareInterceptor cookieShareInterceptor;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (AppConfig.class) {
            if (mInstance == null) {
                boolean isMainProcessByProcessFlag = ProcessUtils.isMainProcessByProcessFlag(context2);
                mInstance = new AppConfig((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), isMainProcessByProcessFlag);
                if (sBlockModelList.contains(Build.MODEL)) {
                    sCronetUnsupportedModel = true;
                }
                sPackageName = context2.getPackageName();
                if (isMainProcessByProcessFlag) {
                    SsCronetHttpClient.setCronetHttpDnsConfig(mInstance);
                    SsCronetHttpClient.setCronetBootFailureChecker(mInstance);
                    com.bytedance.ttnet.c.a(mInstance);
                    ConnectionClassManager.getInstance().register(mInstance);
                    NetworkParams.setConnectionQualitySamplerHook(mInstance);
                    NetworkParams.setCdnConnectionQualitySamplerHook(mInstance);
                    if (NetworkParams.getCookieShareInterceptor() == null) {
                        cookieShareInterceptor = mInstance;
                        NetworkParams.setCookieShareInterceptor(cookieShareInterceptor);
                    }
                    NetworkParams.setApiRequestInterceptor(mInstance);
                    com.bytedance.ttnet.config.c.a(context2);
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction(SYNC_MAIN_PROCESS_CONFIG_ACTION);
                    try {
                        ZeusTransformUtils.registerReceiver(context2, new d(), intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    f b2 = glide.b();
                    SsCronetHttpClient.setCronetHttpDnsConfig(b2);
                    SsCronetHttpClient.setCronetBootFailureChecker(b2);
                    com.bytedance.ttnet.c.a(b2);
                    if (NetworkParams.getCookieShareInterceptor() == null) {
                        cookieShareInterceptor = b2;
                        NetworkParams.setCookieShareInterceptor(cookieShareInterceptor);
                    }
                    NetworkParams.setApiRequestInterceptor(mInstance);
                    com.bytedance.ttnet.config.c.a(context2);
                }
            }
            appConfig = mInstance;
        }
        return appConfig;
    }

    public static boolean isCronetUnsupportedABI() {
        String str;
        try {
            str = Build.VERSION.SDK_INT < 21 ? Build.CPU_ABI : Build.SUPPORTED_ABIS[0];
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("x86".equalsIgnoreCase(str) || "x86_64".equalsIgnoreCase(str)) {
            if (com.bytedance.ttnet.d.a_.c()) {
                Logger.d(TAG, "x86 support");
                return false;
            }
            Logger.w(TAG, "Cronet unsupported CPU arch: " + str);
            SsOkHttp3Client.setFallbackReason(2);
            return true;
        }
        return false;
    }

    private boolean isDidEmpty() {
        List list;
        if (getConfigServers() != null && getConfigServers().length >= 1) {
            String str = getConfigServers()[0];
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String str2 = Api.SCHEMA_HTTPS + str + "/get_domains/v5/";
            String addCommonParams = NetworkParams.addCommonParams(str2, true);
            if (str2.equals(addCommonParams)) {
                return true;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                UrlUtils.parseUrlWithValueList(addCommonParams, linkedHashMap);
                if (!linkedHashMap.containsKey(com.bytedance.applog.server.Api.KEY_DEVICE_ID) || (list = (List) ZeusTransformUtils.preCheckCast(linkedHashMap.get(com.bytedance.applog.server.Api.KEY_DEVICE_ID), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals(Room.USER_FROM_TIMELINE)) {
                        return false;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private void reportShareCookieLog(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("return", str);
            jSONObject.put("CurrentShareCookieHostList", this.mShareCookieHostList.toString());
        } catch (JSONException unused) {
        }
        TTNetInit.getTTNetDepend().mobOnEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "handleResponse", "shareCookieHostList", jSONObject);
    }

    public static void setTestFingerPrint(boolean z) {
        sTestDeviceFingerPrint = z;
    }

    public static void setTestQuery(boolean z) {
        sTestSsQueries = z;
    }

    private void tryRefreshConfigInternal(c.EnumC0108c enumC0108c, boolean z) {
        if (this.mIsMainProcess) {
            doRefresh(enumC0108c, z);
        } else if (this.mLastRefreshTime.get() <= 0) {
            try {
                new a("LoadDomainConfig4Other-Thread").start();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.CdnConnectionQualitySamplerHook
    public boolean cdnShouldSampling(String str) {
        URI safeCreateUri;
        if (StringUtils.isEmpty(str) || this.mCdnSampleBandWidthEnabled <= 0) {
            return false;
        }
        try {
            safeCreateUri = URIUtils.safeCreateUri(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (safeCreateUri == null) {
            return false;
        }
        String host = safeCreateUri.getHost();
        if (StringUtils.isEmpty(host)) {
            return false;
        }
        return host.endsWith(com.bytedance.ttnet.b.a());
    }

    public boolean doRefresh(c.EnumC0108c enumC0108c, boolean z) {
        Logger.d("TNCManager", "doRefresh: updating state " + this.mConfigUpdating.get());
        if (this.mConfigUpdating.compareAndSet(false, true)) {
            new b("AppConfigThread", enumC0108c, z).start();
            return true;
        }
        Logger.d("TNCManager", "doRefresh, already running");
        return false;
    }

    @Deprecated
    public void enableNewCronetBootFallback(boolean z) {
    }

    public String filterUrl(String str) {
        return Looper.myLooper() == Looper.getMainLooper() ? filterUrlOnUIThread(str) : filterUrl(str, null);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    @Deprecated
    public String filterUrl(String str, BaseRequestContext baseRequestContext) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (this.mIsMainProcess) {
                tryLoadLocalConfig();
            } else {
                tryLoadDomainConfig4OtherProcess();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return str;
    }

    @Deprecated
    public String filterUrlOnUIThread(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            return com.bytedance.ttnet.f.c_.d().a(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    public String[] getConfigServers() {
        String[] configServers = TTNetInit.getTTNetDepend().getConfigServers();
        return (configServers == null || configServers.length <= 0) ? new String[0] : configServers;
    }

    public String getCronetSoPath() {
        return this.mCronetSoPath;
    }

    public synchronized int getCronetVersion() {
        if (this.mLocalLoaded) {
            return this.mCronetVersion;
        }
        return this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0).getInt(KEY_CRONET_VERSION, 0);
    }

    public boolean getEncryptSwitch() {
        getEncryptSwitchFromSP();
        return this.mEncryptSwitch == 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.CookieShareInterceptor
    public List<String> getShareCookie(CookieManager cookieManager, CookieManagerWrap cookieManagerWrap, URI uri) {
        String str;
        if (uri == null) {
            return null;
        }
        if (cookieManager == null && cookieManagerWrap == null) {
            return null;
        }
        try {
            str = uri.getHost();
        } catch (Exception unused) {
            str = null;
        }
        if (StringUtils.isEmpty(str) || !TtnetUtil.inCookieHostList(str, this.mShareCookieHostList) || StringUtils.isEmpty(TTNetInit.getTTNetDepend().getShareCookieMainDomain())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (cookieManager != null) {
            String cookie = cookieManager.getCookie(uri.getScheme() + "://" + TTNetInit.getTTNetDepend().getShareCookieMainDomain());
            if (!StringUtils.isEmpty(cookie)) {
                arrayList.add(cookie);
                return arrayList;
            }
        }
        if (!Lists.isEmpty(arrayList) || cookieManagerWrap == null) {
            return arrayList;
        }
        try {
            Map<String, List<String>> map = cookieManagerWrap.get(URI.create(uri.getScheme() + "://" + TTNetInit.getTTNetDepend().getShareCookieMainDomain()), new LinkedHashMap());
            return (map == null || map.isEmpty()) ? arrayList : (List) ZeusTransformUtils.preCheckCast(map.get(SSCookieHandler.COOKIE), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            th.printStackTrace();
            return arrayList;
        }
    }

    public List<String> getShareCookieHostList() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.mShareCookieHostList.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.CookieShareInterceptor
    public List<String> getShareCookieHostList(String str) {
        if (TtnetUtil.inCookieHostList(str, this.mShareCookieHostList)) {
            return this.mShareCookieHostList;
        }
        return null;
    }

    public List<String> getTncHostArrays() {
        return this.mTncHostArrays;
    }

    public void handleConfigUpdate(String str) {
        boolean z;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        try {
            z = handleResponse(str, c.EnumC0108c.TTCRONET, System.currentTimeMillis());
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        int i = z ? 101 : 102;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "cronet");
            TTNetInit.getTTNetDepend().onAppConfigUpdated(this.mContext, jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.mHandler.sendEmptyMessage(i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        String str;
        c.EnumC0108c enumC0108c;
        switch (message.what) {
            case 101:
                this.mLastRefreshTime.set(System.currentTimeMillis());
                if (Logger.debug()) {
                    str = "doRefresh, succ";
                    Logger.d("TNCManager", str);
                }
                this.mConfigUpdating.set(false);
                return;
            case 102:
                if (Logger.debug()) {
                    str = "doRefresh, error";
                    Logger.d("TNCManager", str);
                }
                this.mConfigUpdating.set(false);
                return;
            case 103:
                if (Logger.debug()) {
                    Logger.d("TNCManager", "do tnc polling");
                }
                enumC0108c = c.EnumC0108c.TTPOLL;
                tryRefreshConfig(enumC0108c);
                return;
            case 104:
                if (Logger.debug()) {
                    Logger.d("TNCManager", "did is empty, delay request tnc");
                }
                enumC0108c = c.EnumC0108c.TTSERVER;
                tryRefreshConfig(enumC0108c);
                return;
            default:
                return;
        }
    }

    public boolean handleResponse(Object obj, c.EnumC0108c enumC0108c, long j) throws Exception {
        JSONObject jSONObject;
        int i;
        int i2;
        int i3;
        String str;
        JSONObject jSONObject2;
        String[] strArr;
        JSONObject jSONObject3;
        String str2;
        JSONObject jSONObject4 = new JSONObject();
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (StringUtils.isEmpty(str3)) {
                str2 = "empty response.";
                reportShareCookieLog(jSONObject4, str2);
                return false;
            }
            jSONObject = new JSONObject(str3);
        } else {
            jSONObject = ZeusTransformUtils.instanceOf(obj, JSONObject.class) ? (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        }
        if (jSONObject == null) {
            str2 = "object is null.";
            reportShareCookieLog(jSONObject4, str2);
            return false;
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("data");
        g.a(this.mContext).a(jSONObject5);
        sUseHttpDns = jSONObject5.optInt(KEY_USE_HTTP_DNS, -1);
        sUseHttpDnsRefetchOnExpire = jSONObject5.optInt(KEY_COLLECT_RECENT_PAGE_INFO_ENABLE, -1);
        int optInt = jSONObject5.optInt(KEY_OK_HTTP_OPEN, 0);
        int optInt2 = jSONObject5.optInt(KEY_OK_HTTP3_OPEN, 0);
        int optInt3 = jSONObject5.optInt(KEY_CRONET_VERSION, 0);
        int optInt4 = jSONObject5.optInt(KEY_HTTP_DNS_ENABLED, 0);
        int optInt5 = jSONObject5.optInt(KEY_DETECT_OPEN, 0);
        int optInt6 = jSONObject5.optInt(KEY_DETECT_NATIVE_PAGE, 1);
        int optInt7 = jSONObject5.optInt(KEY_COLLECT_RECENT_PAGE_INFO_ENABLE, 1);
        int optInt8 = jSONObject5.optInt(KEY_ADD_SS_QUERIES_OPEN, 0);
        int optInt9 = jSONObject5.optInt(KEY_ADD_SS_QUERIES_HEADER_OPEN, 0);
        int optInt10 = jSONObject5.optInt(KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN, 1);
        int optInt11 = jSONObject5.optInt(KEY_ADD_DEVICE_FINGERPRINT_OPEN, 1);
        int optInt12 = jSONObject5.optInt(KEY_IMAGE_TTNET_ENABLED, 1);
        int optInt13 = jSONObject5.optInt(KEY_SAMPLE_BAND_WIDTH_ENABLED, 1);
        int optInt14 = jSONObject5.optInt(KEY_CDN_SAMPLE_BAND_WIDTH_ENABLED, 1);
        int optInt15 = jSONObject5.optInt(KEY_DYNAMIC_ADJUST_THREADPOOL_SIZE_OPEN, 1);
        int optInt16 = jSONObject5.optInt(KEY_HTTP_SHOW_HIJACK, 1);
        int optInt17 = jSONObject5.optInt(KEY_HTTP_VERIFY_SIGN, 1);
        int optInt18 = jSONObject5.optInt(KEY_TNC_UPDATE_INTERVAL, -1);
        if (optInt18 > 0) {
            this.mTncUpdateInterval.set(optInt18);
        }
        JSONArray optJSONArray = jSONObject5.optJSONArray(KEY_TNC_HOST_ARRAYS);
        if (optJSONArray != null) {
            this.mTncHostArrays.clear();
            i = optInt17;
            int i4 = 0;
            while (i4 < optJSONArray.length()) {
                if (TextUtils.isEmpty(optJSONArray.optString(i4))) {
                    jSONObject3 = jSONObject5;
                } else {
                    jSONObject3 = jSONObject5;
                    this.mTncHostArrays.add(optJSONArray.optString(i4));
                }
                i4++;
                jSONObject5 = jSONObject3;
            }
        } else {
            i = optInt17;
        }
        JSONObject jSONObject6 = jSONObject5;
        synchronized (this) {
            this.mOkHttpOpen = optInt;
            this.mOkHttp3Open = optInt2;
            this.mCronetVersion = optInt3;
            this.mHttpDnsEnabled = optInt4;
            this.mDetectOpen = optInt5;
            this.mDetectNativePage = optInt6;
            this.mCollectRecentPageInfoEnable = optInt7;
            this.mAddSsQueriesOpen = optInt8;
            this.mAddSsQueriesHeaderOpen = optInt9;
            this.mAddSsQueriesPlaintextOpen = optInt10;
            this.mAddDeviceFingerprintOpen = optInt11;
            this.mDynamicAdjustThreadPoolSizeOpen = optInt15;
            this.mImageTtnetEnabled = optInt12;
            this.mSampleBandWidthEnabled = optInt13;
            this.mCdnSampleBandWidthEnabled = optInt14;
        }
        RequestQueue.setDynamicAdjustThreadPoolSizeOpen(optInt15 > 0);
        com.bytedance.ttnet.utils.c.a(jSONObject6.optInt("enable_req_ticket", 1) > 0);
        a.C0109a a2 = com.bytedance.ttnet.utils.a.a(jSONObject6);
        if (this.mAddSsQueriesOpen > 0 || this.mAddSsQueriesHeaderOpen > 0) {
            com.bytedance.ttnet.retrofit.b.a(true);
        }
        StreamParser.onServerConfigUpdate(jSONObject6);
        SsCronetHttpClient.onServerConfigUpdate(jSONObject6);
        String optString = jSONObject6.optString("frontier_urls", "");
        String optString2 = jSONObject6.optString(KEY_SHARE_COOKIE_HOST_LIST, "");
        TTNetInit.getTTNetDepend().onShareCookieConfigUpdated(optString2);
        String optString3 = jSONObject6.optString(KEY_API_HTTP_HOST_LIST, "");
        String optString4 = jSONObject6.optString(KEY_CONCURRENT_REQUEST_CONFIG, "");
        CronetSsCallConfig.inst().onNetConfigChanged(optString4);
        String optString5 = jSONObject6.optString(KEY_COMMON_PARAMS_CONFIG, "");
        CommonParamConfig commonParamConfig = CommonParamManager.inst().getCommonParamConfig();
        if (commonParamConfig != null) {
            commonParamConfig.onNetConfigChanged(optString5);
        }
        String optString6 = jSONObject6.optString(QueryFilterEngine.KEY_L0_PARAMS, "");
        QueryFilterEngine.inst().parseL0ParamsString(optString6);
        int optInt19 = jSONObject6.optInt(QueryFilterEngine.KEY_QUERY_FILTER_ENABLED, INVALID_VALUE);
        String optString7 = jSONObject6.optString(QueryFilterEngine.KEY_QUERY_FILTER_CONFIG);
        if (optInt19 != INVALID_VALUE) {
            QueryFilterEngine.inst().enableQueryFilterEngine(optInt19 > 0);
            QueryFilterEngine.inst().onNetConfigChanged(optString7);
        }
        StoreRegionManager.inst().disableStoreRegionByTnc(jSONObject6.optInt("disable_store_region_v2", 0) > 0);
        this.mEncryptSwitch = jSONObject6.optInt("disable_encrypt_switch", 0);
        this.mCronetSoPath = jSONObject6.optString(KEY_CRONET_SO_PATH, "");
        if (this.mEncryptSwitch == 2) {
            i2 = optInt19;
            i3 = 0;
            SharedPreferences.Editor edit = this.mContext.getSharedPreferences("app_log_encrypt_switch_count", 0).edit();
            edit.putInt("app_log_encrypt_faild_count", 0);
            SharedPrefsEditorCompat.apply(edit);
        } else {
            i2 = optInt19;
            i3 = 0;
        }
        int optInt20 = jSONObject6.optInt(KEY_DISABLE_FRAMED_TRANSPORT, i3);
        if (optInt20 > 0) {
            try {
                OkHttp3Builder.disableFramedTransport(optInt20);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        synchronized (this) {
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0);
            String string = sharedPreferences.getString(KEY_SHARE_COOKIE_HOST_LIST, "");
            SharedPreferences.Editor edit2 = sharedPreferences.edit();
            edit2.putString("ttnet_response_verify", a2.b);
            edit2.putInt("ttnet_response_verify_enabled", a2.a);
            StreamParser.onSaveConfigToSP(edit2);
            SsCronetHttpClient.onSaveConfigToSP(edit2);
            edit2.putInt(KEY_OK_HTTP_OPEN, optInt);
            edit2.putInt(KEY_OK_HTTP3_OPEN, optInt2);
            edit2.putInt(KEY_CRONET_VERSION, optInt3);
            edit2.putInt(KEY_HTTP_DNS_ENABLED, optInt4);
            edit2.putInt(KEY_DETECT_OPEN, optInt5);
            edit2.putInt(KEY_DETECT_NATIVE_PAGE, optInt6);
            edit2.putInt(KEY_COLLECT_RECENT_PAGE_INFO_ENABLE, optInt7);
            edit2.putInt(KEY_ADD_SS_QUERIES_OPEN, optInt8);
            edit2.putInt(KEY_ADD_SS_QUERIES_HEADER_OPEN, optInt9);
            edit2.putInt(KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN, optInt10);
            edit2.putInt(KEY_ADD_DEVICE_FINGERPRINT_OPEN, optInt11);
            edit2.putInt(KEY_DYNAMIC_ADJUST_THREADPOOL_SIZE_OPEN, optInt15);
            edit2.putInt(KEY_IMAGE_TTNET_ENABLED, optInt12);
            edit2.putInt(KEY_USE_HTTP_DNS, sUseHttpDns);
            edit2.putInt(KEY_USE_HTTP_DNS_REFETCH_ON_EXPIRE, sUseHttpDnsRefetchOnExpire);
            edit2.putInt(KEY_HTTP_SHOW_HIJACK, optInt16);
            edit2.putInt(KEY_HTTP_VERIFY_SIGN, i);
            edit2.putString("frontier_urls", optString);
            edit2.putString(KEY_CRONET_SO_PATH, this.mCronetSoPath);
            edit2.putString(KEY_SHARE_COOKIE_HOST_LIST, optString2);
            jSONObject4.put("oldShareCookieHosts", string);
            jSONObject4.put("newShareCookieHosts", optString2);
            if (!TextUtils.isEmpty(optString2)) {
                this.mShareCookieHostList.clear();
                TtnetUtil.parseShareCookieHostList(optString2, this.mShareCookieHostList);
            }
            String shareCookieMainDomain = TTNetInit.getTTNetDepend().getShareCookieMainDomain();
            if (!StringUtils.isEmpty(shareCookieMainDomain) && !TtnetUtil.inCookieHostList(shareCookieMainDomain, this.mShareCookieHostList)) {
                this.mShareCookieHostList.add(shareCookieMainDomain);
            }
            edit2.putString(KEY_API_HTTP_HOST_LIST, optString3);
            edit2.putString(KEY_CONCURRENT_REQUEST_CONFIG, optString4);
            edit2.putString(KEY_COMMON_PARAMS_CONFIG, optString5);
            edit2.putString(QueryFilterEngine.KEY_QUERY_FILTER_CONFIG, optString7);
            edit2.putString(QueryFilterEngine.KEY_L0_PARAMS, optString6);
            int i5 = i2;
            edit2.putInt(QueryFilterEngine.KEY_QUERY_FILTER_ENABLED, i5);
            String[] split = optString3.split(",");
            int length = split.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = length;
                String str4 = split[i6];
                if (StringUtils.isEmpty(str4)) {
                    strArr = split;
                } else {
                    strArr = split;
                    if (!TtnetUtil.inCookieHostList(str4, this.mApiHttpHostList)) {
                        this.mApiHttpHostList.add(str4.trim());
                    }
                }
                i6++;
                split = strArr;
                length = i7;
            }
            edit2.putInt(KEY_ENCRYPT_SWITCH, this.mEncryptSwitch);
            edit2.putInt(KEY_IMAGE_TTNET_ENABLED, this.mImageTtnetEnabled);
            edit2.putInt(KEY_SAMPLE_BAND_WIDTH_ENABLED, this.mSampleBandWidthEnabled);
            edit2.putInt(KEY_CDN_SAMPLE_BAND_WIDTH_ENABLED, this.mCdnSampleBandWidthEnabled);
            edit2.putInt(KEY_DISABLE_FRAMED_TRANSPORT, optInt20);
            edit2.putInt(KEY_TNC_UPDATE_INTERVAL, this.mTncUpdateInterval.get());
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            while (i8 < this.mTncHostArrays.size()) {
                String str5 = string;
                int i9 = i5;
                sb.append((String) ZeusTransformUtils.preCheckCast(this.mTncHostArrays.get(i8), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (i8 != this.mTncHostArrays.size()) {
                    sb.append(',');
                }
                i8++;
                string = str5;
                i5 = i9;
            }
            str = string;
            int i10 = i5;
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                edit2.putString(KEY_TNC_HOST_ARRAYS, sb2);
            }
            SharedPrefsEditorCompat.apply(edit2);
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!StringUtils.isEmpty(optString) && !optString.equals(this.mFrontierUrls)) {
                    this.mFrontierUrls = optString;
                    linkedHashMap.put("frontier_urls", optString);
                }
                linkedHashMap.put(KEY_HTTP_DNS_ENABLED, Integer.valueOf(optInt4));
                linkedHashMap.put(KEY_ADD_SS_QUERIES_OPEN, Integer.valueOf(optInt8));
                linkedHashMap.put(KEY_ADD_SS_QUERIES_HEADER_OPEN, Integer.valueOf(optInt9));
                linkedHashMap.put(KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN, Integer.valueOf(optInt10));
                linkedHashMap.put(KEY_SHARE_COOKIE_HOST_LIST, optString2);
                linkedHashMap.put(KEY_DISABLE_FRAMED_TRANSPORT, Integer.valueOf(optInt20));
                linkedHashMap.put(QueryFilterEngine.KEY_QUERY_FILTER_CONFIG, optString7);
                linkedHashMap.put(QueryFilterEngine.KEY_L0_PARAMS, optString6);
                linkedHashMap.put(QueryFilterEngine.KEY_QUERY_FILTER_ENABLED, Integer.valueOf(i10));
                TTNetInit.getTTNetDepend().saveMapToProvider(this.mContext, linkedHashMap);
                Intent intent = new Intent(SYNC_MAIN_PROCESS_CONFIG_ACTION);
                if (!TextUtils.isEmpty(sPackageName)) {
                    intent.setPackage(sPackageName);
                }
                this.mContext.sendBroadcast(intent);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (!StringUtils.isEmpty(optString2)) {
            e.a().a(str, optString2);
        }
        if (com.bytedance.ttnet.config.c.a() != null) {
            jSONObject2 = jSONObject6;
            com.bytedance.ttnet.config.c.a().a(jSONObject2);
        } else {
            jSONObject2 = jSONObject6;
        }
        if (com.bytedance.ttnet.f.c_.d().b() != null) {
            com.bytedance.ttnet.f.c_.d().b().a(jSONObject2, enumC0108c, this.mTncEtag, "", j);
        }
        reportShareCookieLog(jSONObject4, "return true");
        return true;
    }

    @Override // com.bytedance.ttnet.c.InterfaceC0106c
    public boolean isChromiumOpen() {
        if (sForceNotUseCronet) {
            SsOkHttp3Client.setFallbackReason(0);
            return false;
        }
        if (sCronetUnsupportedModel) {
            SsOkHttp3Client.setFallbackReason(8);
            return false;
        }
        if (isCronetUnsupportedABI()) {
            return false;
        }
        if (!sDisableFallbackReasonBoot && this.mChromiumBootFailures > 5) {
            SsOkHttp3Client.setFallbackReason(3);
            Logger.e(TAG, "After five consecutive crashes of cronet, you must reinstall app to enable cronet, or wait until several hours");
            return false;
        }
        if (TTNetInit.getTTNetDepend().isCronetPluginInstalled()) {
            return true;
        }
        SsOkHttp3Client.setFallbackReason(6);
        return false;
    }

    public boolean isCollectRecentPageInfoEnable() {
        return this.mCollectRecentPageInfoEnable > 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.impl.SsCronetHttpClient.ICronetBootFailureChecker
    public boolean isCronetBootFailureExpected() {
        if (Logger.debug()) {
            Logger.d(TAG, "isCronetBootFailureExpected...");
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0);
        this.mChromiumBootFailures = sharedPreferences.getInt(KEY_CHROMIUM_BOOT_FAILURES, 0);
        this.mChromiumBootFailuresTimestamp = sharedPreferences.getLong(KEY_CHROMIUM_BOOT_FAILURES_TIMESTAMP, 0L);
        if (this.mChromiumBootFailures > 5 && System.currentTimeMillis() - this.mChromiumBootFailuresTimestamp > TimeUnit.HOURS.toMillis(1L)) {
            this.mChromiumBootFailures = 5;
        }
        if (!isChromiumOpen()) {
            return false;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt(KEY_CHROMIUM_BOOT_FAILURES, this.mChromiumBootFailures + 1);
        edit.putLong(KEY_CHROMIUM_BOOT_FAILURES_TIMESTAMP, System.currentTimeMillis());
        if (Logger.debug()) {
            Logger.d(TAG, "KEY_CHROMIUM_BOOT_FAILURES inc...");
        }
        SharedPrefsEditorCompat.apply(edit);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(KEY_CHROMIUM_BOOT_FAILURES, Integer.valueOf(this.mChromiumBootFailures + 1));
        TTNetInit.getTTNetDepend().saveMapToProvider(this.mContext, linkedHashMap);
        return true;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.impl.SsCronetHttpClient.ICronetHttpDnsConfig
    public boolean isCronetHttpDnsOpen() {
        return !sForceNotUseCronetHttpDns && this.mHttpDnsEnabled > 0;
    }

    public boolean isDetectNativePage() {
        return this.mDetectNativePage > 0;
    }

    public boolean isDetectOpen() {
        return this.mDetectOpen > 0;
    }

    public boolean isDeviceFingerPrintOpen() {
        return sTestDeviceFingerPrint || this.mAddDeviceFingerprintOpen > 0;
    }

    public boolean isImageTtnetEnabled() {
        return this.mImageTtnetEnabled > 0;
    }

    public boolean isNeedHttpDnsRefetchOnExpire() {
        return sUseHttpDnsRefetchOnExpire > 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public boolean isOkHttp3Open() {
        return Logger.debug() || this.mOkHttp3Open > 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public boolean isOkHttpOpen() {
        return this.mOkHttpOpen > 0;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public void monitorApiHttp(String str, String str2, boolean z) throws IOException {
        if (this.mApiHttpHostList.isEmpty()) {
            return;
        }
        Iterator<String> it = this.mApiHttpHostList.iterator();
        while (it.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!StringUtils.isEmpty(str3) && str.endsWith(str3)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", str + str2);
                    jSONObject.put("replace", z);
                    TTNetInit.monitorLogSend("api_http", jSONObject);
                } catch (Throwable unused) {
                }
                if (TTNetInit.apiHttpInterceptEnabled() && !z) {
                    throw new NotAllowApiHttpException("Api http request is not allowed to be executed");
                }
                return;
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.connectionclass.ConnectionClassManager.ConnectionClassStateChangeListener
    public void onBandwidthStateChange(ConnectionQuality connectionQuality) {
        if (!Logger.debug() || connectionQuality == null) {
            return;
        }
        Logger.d(TAG, "onBandwidthStateChange bandwidthState = " + connectionQuality);
    }

    public void resetCronetBootSucceed() {
        try {
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putInt(KEY_CHROMIUM_BOOT_FAILURES, 0);
            if (Logger.debug()) {
                Logger.d(TAG, "KEY_CHROMIUM_BOOT_FAILURES set 0");
            }
            SharedPrefsEditorCompat.apply(edit);
            this.mChromiumBootFailures = sharedPreferences.getInt(KEY_CHROMIUM_BOOT_FAILURES, 0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(KEY_CHROMIUM_BOOT_FAILURES, Integer.valueOf(this.mChromiumBootFailures));
            TTNetInit.getTTNetDepend().saveMapToProvider(this.mContext, linkedHashMap);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    @Deprecated
    public List<InetAddress> resolveInetAddresses(String str) {
        if (StringUtils.isEmpty(str) || !this.mIsMainProcess) {
            return null;
        }
        return resolveInetAddressesFromHttpDns(str);
    }

    @Deprecated
    public List<InetAddress> resolveInetAddressesFromHttpDns(String str) {
        return null;
    }

    @Deprecated
    public void setCronetTryRebootHours(int i) {
    }

    public void setDisableFallbackReasonBoot(boolean z) {
        sDisableFallbackReasonBoot = z;
    }

    public void setEncryptSwitch(int i) {
        if (this.mEncryptSwitch != i) {
            this.mEncryptSwitch = i;
        }
    }

    public void setForceNotUseCronet(boolean z) {
        sForceNotUseCronet = z;
    }

    public void setForceNotUseCronetHttpDns(boolean z) {
        sForceNotUseCronetHttpDns = z;
    }

    @Deprecated
    public void setForceSwitch(boolean z) {
    }

    @Deprecated
    public void setForceUseCronet(boolean z) {
    }

    @Deprecated
    public void setForceUseCronetOn4X(boolean z) {
    }

    public void setShareCookieHostList(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!StringUtils.isEmpty(str) && !TtnetUtil.inCookieHostList(str, this.mShareCookieHostList)) {
                this.mShareCookieHostList.add(str.trim());
            }
        }
    }

    public void setTncEtag(String str) {
        this.mTncEtag = str;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ConnectionQualitySamplerHook
    public boolean shouldSampling(String str) {
        URI safeCreateUri;
        if (StringUtils.isEmpty(str) || this.mSampleBandWidthEnabled <= 0) {
            return false;
        }
        try {
            safeCreateUri = URIUtils.safeCreateUri(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (safeCreateUri == null) {
            return false;
        }
        String host = safeCreateUri.getHost();
        if (StringUtils.isEmpty(host)) {
            return false;
        }
        return host.endsWith(com.bytedance.ttnet.b.b());
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public String tryDnsMapping(String str, String[] strArr) {
        return str;
    }

    synchronized void tryLoadDomainConfig4OtherProcess() {
        if (System.currentTimeMillis() - this.mLastRefreshTime.get() > this.mTncUpdateInterval.get() * 1000) {
            this.mLastRefreshTime.set(System.currentTimeMillis());
            try {
                int providerInt = TTNetInit.getTTNetDepend().getProviderInt(this.mContext, KEY_DISABLE_FRAMED_TRANSPORT, 0);
                if (providerInt > 0) {
                    try {
                        OkHttp3Builder.disableFramedTransport(providerInt);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (com.bytedance.ttnet.f.c_.d().b() != null) {
                    com.bytedance.ttnet.f.c_.d().b().b(this.mLastRefreshTime.get());
                }
            } catch (Exception unused) {
            }
        }
    }

    public void tryLoadLocalConfig() {
        synchronized (this.mLock) {
            if (this.mLocalLoaded) {
                return;
            }
            this.mLocalLoaded = true;
            g.a(this.mContext).a();
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(SP_SS_APP_CONFIG, 0);
            this.mOkHttpOpen = sharedPreferences.getInt(KEY_OK_HTTP_OPEN, 0);
            this.mOkHttp3Open = sharedPreferences.getInt(KEY_OK_HTTP3_OPEN, 0);
            this.mCronetVersion = sharedPreferences.getInt(KEY_CRONET_VERSION, 0);
            this.mHttpDnsEnabled = sharedPreferences.getInt(KEY_HTTP_DNS_ENABLED, 0);
            this.mDetectOpen = sharedPreferences.getInt(KEY_DETECT_OPEN, 0);
            this.mDetectNativePage = sharedPreferences.getInt(KEY_DETECT_NATIVE_PAGE, 1);
            this.mCollectRecentPageInfoEnable = sharedPreferences.getInt(KEY_COLLECT_RECENT_PAGE_INFO_ENABLE, 1);
            this.mAddSsQueriesOpen = sharedPreferences.getInt(KEY_ADD_SS_QUERIES_OPEN, 0);
            this.mAddSsQueriesHeaderOpen = sharedPreferences.getInt(KEY_ADD_SS_QUERIES_HEADER_OPEN, 0);
            this.mAddSsQueriesPlaintextOpen = sharedPreferences.getInt(KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN, 1);
            this.mAddDeviceFingerprintOpen = sharedPreferences.getInt(KEY_ADD_DEVICE_FINGERPRINT_OPEN, 1);
            this.mDynamicAdjustThreadPoolSizeOpen = sharedPreferences.getInt(KEY_DYNAMIC_ADJUST_THREADPOOL_SIZE_OPEN, 1);
            this.mChromiumBootFailures = sharedPreferences.getInt(KEY_CHROMIUM_BOOT_FAILURES, 0);
            RequestQueue.setDynamicAdjustThreadPoolSizeOpen(this.mDynamicAdjustThreadPoolSizeOpen > 0);
            this.mImageTtnetEnabled = sharedPreferences.getInt(KEY_IMAGE_TTNET_ENABLED, 1);
            this.mSampleBandWidthEnabled = sharedPreferences.getInt(KEY_SAMPLE_BAND_WIDTH_ENABLED, 1);
            this.mCdnSampleBandWidthEnabled = sharedPreferences.getInt(KEY_CDN_SAMPLE_BAND_WIDTH_ENABLED, 1);
            sUseHttpDns = sharedPreferences.getInt(KEY_USE_HTTP_DNS, -1);
            sUseHttpDnsRefetchOnExpire = sharedPreferences.getInt(KEY_USE_HTTP_DNS_REFETCH_ON_EXPIRE, -1);
            StreamParser.onConfigUpdate(sharedPreferences);
            SsCronetHttpClient.onConfigUpdate(sharedPreferences);
            com.bytedance.ttnet.utils.a.a(sharedPreferences);
            if (this.mAddSsQueriesOpen > 0 || this.mAddSsQueriesHeaderOpen > 0) {
                com.bytedance.ttnet.retrofit.b.a(true);
            }
            this.mFrontierUrls = sharedPreferences.getString("frontier_urls", "");
            this.mCronetSoPath = sharedPreferences.getString(KEY_CRONET_SO_PATH, "");
            String string = sharedPreferences.getString(KEY_API_HTTP_HOST_LIST, "");
            if (!StringUtils.isEmpty(string)) {
                for (String str : string.split(",")) {
                    if (!StringUtils.isEmpty(str)) {
                        this.mApiHttpHostList.add(str.trim());
                    }
                }
            }
            CronetSsCallConfig.inst().onNetConfigChanged(sharedPreferences.getString(KEY_CONCURRENT_REQUEST_CONFIG, ""));
            String string2 = sharedPreferences.getString(KEY_COMMON_PARAMS_CONFIG, "");
            CommonParamConfig commonParamConfig = CommonParamManager.inst().getCommonParamConfig();
            if (commonParamConfig != null) {
                commonParamConfig.onNetConfigChanged(string2);
            }
            QueryFilterEngine.inst().parseL0ParamsString(sharedPreferences.getString(QueryFilterEngine.KEY_L0_PARAMS, ""));
            int i = sharedPreferences.getInt(QueryFilterEngine.KEY_QUERY_FILTER_ENABLED, INVALID_VALUE);
            String string3 = sharedPreferences.getString(QueryFilterEngine.KEY_QUERY_FILTER_CONFIG, "");
            if (i != INVALID_VALUE) {
                QueryFilterEngine.inst().enableQueryFilterEngine(i > 0);
                QueryFilterEngine.inst().onNetConfigChanged(string3);
            }
            String string4 = sharedPreferences.getString(KEY_SHARE_COOKIE_HOST_LIST, "");
            TtnetUtil.parseShareCookieHostList(string4, this.mShareCookieHostList);
            String shareCookieMainDomain = TTNetInit.getTTNetDepend().getShareCookieMainDomain();
            if (!StringUtils.isEmpty(shareCookieMainDomain) && !TtnetUtil.inCookieHostList(shareCookieMainDomain, this.mShareCookieHostList)) {
                this.mShareCookieHostList.add(shareCookieMainDomain);
            }
            this.mTncUpdateInterval.set(sharedPreferences.getInt(KEY_TNC_UPDATE_INTERVAL, 10800));
            String string5 = sharedPreferences.getString(KEY_TNC_HOST_ARRAYS, "");
            if (!TextUtils.isEmpty(string5)) {
                String[] split = string5.split(",");
                this.mTncHostArrays.clear();
                this.mTncHostArrays.addAll(Arrays.asList(split));
            }
            if (com.bytedance.ttnet.f.c_.d().b() != null) {
                com.bytedance.ttnet.f.c_.d().b().a(this.mLastRefreshTime.get());
            }
            int i2 = sharedPreferences.getInt(KEY_DISABLE_FRAMED_TRANSPORT, 0);
            if (i2 > 0) {
                try {
                    OkHttp3Builder.disableFramedTransport(i2);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (this.mIsMainProcess) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (!StringUtils.isEmpty(this.mFrontierUrls)) {
                        linkedHashMap.put("frontier_urls", this.mFrontierUrls);
                    }
                    linkedHashMap.put(KEY_HTTP_DNS_ENABLED, Integer.valueOf(this.mHttpDnsEnabled));
                    linkedHashMap.put(KEY_ADD_SS_QUERIES_OPEN, Integer.valueOf(this.mAddSsQueriesOpen));
                    linkedHashMap.put(KEY_ADD_SS_QUERIES_HEADER_OPEN, Integer.valueOf(this.mAddSsQueriesHeaderOpen));
                    linkedHashMap.put(KEY_ADD_SS_QUERIES_PLAINTEXT_OPEN, Integer.valueOf(this.mAddSsQueriesPlaintextOpen));
                    linkedHashMap.put(KEY_CHROMIUM_BOOT_FAILURES, Integer.valueOf(this.mChromiumBootFailures));
                    linkedHashMap.put(KEY_SHARE_COOKIE_HOST_LIST, string4);
                    linkedHashMap.put(KEY_DISABLE_FRAMED_TRANSPORT, Integer.valueOf(i2));
                    new c(this, "SaveMapToProvider-Thread", linkedHashMap).start();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    public void tryRefreshConfig(c.EnumC0108c enumC0108c) {
        tryRefreshConfig(enumC0108c, false);
    }

    public void tryRefreshConfig(c.EnumC0108c enumC0108c, boolean z) {
        tryRefreshConfigInternal(enumC0108c, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (com.bytedance.ttnet.f.c_.a(r3.mContext, false, com.bytedance.ttnet.f.c_.EnumC0108c.i) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void updateConfig(com.bytedance.ttnet.f.c_.EnumC0108c r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = com.bytedance.common.utility.Logger.debug()
            java.lang.String r1 = "TNCManager"
            if (r0 == 0) goto Ld
            java.lang.String r0 = "doRefresh, actual request"
            com.bytedance.common.utility.Logger.d(r1, r0)
        Ld:
            android.content.Context r0 = r3.mContext
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto L16
            return
        L16:
            r3.tryLoadLocalConfig()
            boolean r0 = r3.isChromiumOpen()
            r2 = 0
            if (r0 == 0) goto L26
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.mConfigUpdating
            r4.set(r2)
            return
        L26:
            if (r5 == 0) goto L42
            boolean r5 = r3.isDidEmpty()
            if (r5 == 0) goto L42
            java.lang.String r4 = "did is empty, delay 5s send tnc again"
            com.bytedance.common.utility.Logger.d(r1, r4)
            com.bytedance.common.utility.collection.WeakHandler r4 = r3.mHandler
            r5 = 104(0x68, float:1.46E-43)
            r0 = 5000(0x1388, double:2.4703E-320)
            r4.sendEmptyMessageDelayed(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.mConfigUpdating
            r4.set(r2)
            return
        L42:
            r5 = 102(0x66, float:1.43E-43)
            android.content.Context r0 = r3.mContext
            r1 = 1
            boolean r4 = com.bytedance.ttnet.f.c_.a(r0, r1, r4)
            if (r4 == 0) goto L4e
            goto L5f
        L4e:
            java.lang.String r4 = "AppConfig"
            java.lang.String r0 = "tnc reqeust through okhttp failed, fallback to HttpUrlConnection"
            com.bytedance.common.utility.Logger.d(r4, r0)
            android.content.Context r4 = r3.mContext
            com.bytedance.ttnet.f.c$c r0 = com.bytedance.ttnet.f.c_.EnumC0108c.PORTRETRY
            boolean r4 = com.bytedance.ttnet.f.c_.a(r4, r2, r0)
            if (r4 == 0) goto L61
        L5f:
            r5 = 101(0x65, float:1.42E-43)
        L61:
            com.bytedance.common.utility.collection.WeakHandler r4 = r3.mHandler
            r4.sendEmptyMessage(r5)
            com.bytedance.common.utility.collection.WeakHandler r4 = r3.mHandler
            r5 = 103(0x67, float:1.44E-43)
            r4.removeMessages(r5)
            com.bytedance.common.utility.collection.WeakHandler r4 = r3.mHandler
            java.util.concurrent.atomic.AtomicInteger r0 = r3.mTncUpdateInterval
            int r0 = r0.get()
            int r0 = r0 * 1000
            long r0 = (long) r0
            r4.sendEmptyMessageDelayed(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.config.AppConfig.updateConfig(com.bytedance.ttnet.f.c$c, boolean):void");
    }
}
