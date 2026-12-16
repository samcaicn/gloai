package com.bytedance.frameworks.baselib.network.http;

import android.os.Looper;
import android.webkit.CookieManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.impl.CookieManagerWrap;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NetworkParams {
    public static final String BDTURING_VERIFY_HEADER = "bdturing-verify";
    public static final int CONNECT_TIMEOUT = 15000;
    public static final int IO_TIMEOUT = 15000;
    public static final String PNAME_REMOTE_ADDRESS = "x-net-info.remoteaddr";
    private static final int WAIT_COOKIE_INIT_TIME = 5000;
    private static volatile addResponseHeadersCallback sAddResponseHeadersCallback;
    private static AddSecurityFactorProcessCallback sAddSecurityFactorProcessCallback;
    private static ApiRequestInterceptor sApiInterceptor;
    private static ApiProcessHook sApiProcessHook;
    private static AppCookieStore sAppCookieStore;
    private static CdnConnectionQualitySamplerHook sCdnConnectionQualitySamplerHook;
    private static CommandListener sCommandListener;
    private static ConnectionQualitySamplerHook sConnectionQualitySamplerHook;
    private static CookieShareInterceptor sCookieShareInterceptor;
    private static MonitorProcessHook sMonitorProcessHook;
    private static OldMonitorProcessHook sOldMonitorProcessHook;
    private static StreamProcessor sStreamProcessor;
    private static String sUserAgent;
    private static volatile AtomicBoolean sCookieMgrInited = new AtomicBoolean(false);
    private static final Object sCookieLock = new Object();
    private static CountDownLatch sCookieInitedCountDown = new CountDownLatch(1);
    private static volatile int sUseDnsMapping = -1;
    private static volatile boolean sNewCookieBlockPositionEnabled = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface AddSecurityFactorProcessCallback {
        Map<String, String> onCallToAddSecurityFactor(String str, Map<String, List<String>> map);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ApiProcessHook<T extends BaseHttpRequestInfo> {
        String addCommonParams(String str, boolean z);

        String addRequestVertifyParams(String str, boolean z, Object... objArr);

        Map<String, String> getCommonParamsByLevel(int i);

        @Deprecated
        void handleApiError(String str, Throwable th, long j, T t);

        @Deprecated
        void handleApiOk(String str, long j, T t);

        void onTryInit();

        void putCommonParams(Map<String, String> map, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ApiRequestInterceptor<T extends BaseRequestContext> {
        String filterUrl(String str, T t);

        boolean isOkHttp3Open();

        boolean isOkHttpOpen();

        void monitorApiHttp(String str, String str2, boolean z) throws IOException;

        @Deprecated
        List<InetAddress> resolveInetAddresses(String str);

        @Deprecated
        String tryDnsMapping(String str, String[] strArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface AppCookieStore {
        Map<String, List<String>> get(URI uri, Map<String, List<String>> map);

        void put(URI uri, Map<String, List<String>> map);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CdnConnectionQualitySamplerHook {
        boolean cdnShouldSampling(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CommandListener {
        String getHeaderKey();

        void onCommandReceived(List<String> list);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ConnectionQualitySamplerHook {
        boolean shouldSampling(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface CookieShareInterceptor {
        List<String> getShareCookie(CookieManager cookieManager, CookieManagerWrap cookieManagerWrap, URI uri);

        List<String> getShareCookieHostList(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface MonitorProcessHook<T extends BaseHttpRequestInfo> {
        void monitorApiError(long j, long j2, String str, String str2, T t, Throwable th);

        void monitorApiOk(long j, long j2, String str, String str2, T t);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OldMonitorProcessHook {
        boolean getOldmonitorSwitch();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface StreamProcessor {
        InputStream processInputStream(InputStream inputStream, Map<String, List<String>> map, RetrofitMetrics retrofitMetrics);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface addResponseHeadersCallback {
        boolean onCallToRetryRequestByTuringHeader(Map<String, List<String>> map);
    }

    public static String addCommonParams(String str, boolean z) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        return apiProcessHook != null ? apiProcessHook.addCommonParams(str, z) : str;
    }

    private static void cookieInitedCountDown() {
        CountDownLatch countDownLatch = sCookieInitedCountDown;
        if (countDownLatch == null || countDownLatch.getCount() <= 0) {
            return;
        }
        sCookieInitedCountDown.countDown();
    }

    public static String filterUrl(String str) {
        return filterUrl(str, null);
    }

    public static String filterUrl(String str, BaseRequestContext baseRequestContext) {
        ApiRequestInterceptor apiRequestInterceptor;
        return (StringUtils.isEmpty(str) || (apiRequestInterceptor = sApiInterceptor) == null) ? str : apiRequestInterceptor.filterUrl(str, baseRequestContext);
    }

    public static ApiRequestInterceptor getApiRequestInterceptor() {
        return sApiInterceptor;
    }

    public static AppCookieStore getAppCookieStore() {
        return sAppCookieStore;
    }

    public static CdnConnectionQualitySamplerHook getCdnConnectionQualitySamplerHook() {
        return sCdnConnectionQualitySamplerHook;
    }

    public static CommandListener getCommandListener() {
        return sCommandListener;
    }

    public static Map<String, String> getCommonParamsByLevel(int i) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            return apiProcessHook.getCommonParamsByLevel(i);
        }
        return null;
    }

    public static int getConnectTimeout() {
        return 15000;
    }

    public static ConnectionQualitySamplerHook getConnectionQualitySamplerHook() {
        return sConnectionQualitySamplerHook;
    }

    public static CookieShareInterceptor getCookieShareInterceptor() {
        return sCookieShareInterceptor;
    }

    public static int getIoTimeout() {
        return 15000;
    }

    public static StreamProcessor getStreamProcessor() {
        return sStreamProcessor;
    }

    @Deprecated
    public static boolean getUseDnsMapping() {
        return sUseDnsMapping != 0;
    }

    public static String getUserAgent() {
        return sUserAgent;
    }

    public static void handleApiError(String str, Throwable th, long j, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (StringUtils.isEmpty(str) || th == null) {
            return;
        }
        ApiProcessHook apiProcessHook = sApiProcessHook;
        OldMonitorProcessHook oldMonitorProcessHook = sOldMonitorProcessHook;
        if (apiProcessHook == null || oldMonitorProcessHook == null || !oldMonitorProcessHook.getOldmonitorSwitch()) {
            return;
        }
        apiProcessHook.handleApiError(str, th, j, baseHttpRequestInfo);
    }

    public static void handleApiOk(String str, long j, BaseHttpRequestInfo baseHttpRequestInfo) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        OldMonitorProcessHook oldMonitorProcessHook = sOldMonitorProcessHook;
        if (StringUtils.isEmpty(str) || j <= 0 || apiProcessHook == null || oldMonitorProcessHook == null || !oldMonitorProcessHook.getOldmonitorSwitch()) {
            return;
        }
        apiProcessHook.handleApiOk(str, j, baseHttpRequestInfo);
    }

    public static void monitorApiError(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo, Throwable th) {
        MonitorProcessHook monitorProcessHook;
        if (StringUtils.isEmpty(str) || th == null || (monitorProcessHook = sMonitorProcessHook) == null) {
            return;
        }
        if (baseHttpRequestInfo.downloadFile) {
            baseHttpRequestInfo.hasReportStreamingApiAll.set(true);
        }
        monitorProcessHook.monitorApiError(j, j2, str, str2, baseHttpRequestInfo, th);
    }

    public static void monitorApiHttp(String str, String str2, boolean z) throws IOException {
        ApiRequestInterceptor apiRequestInterceptor;
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2) || (apiRequestInterceptor = sApiInterceptor) == null) {
            return;
        }
        apiRequestInterceptor.monitorApiHttp(str, str2, z);
    }

    public static void monitorApiSample(long j, long j2, String str, String str2, BaseHttpRequestInfo baseHttpRequestInfo) {
        MonitorProcessHook monitorProcessHook = sMonitorProcessHook;
        if (StringUtils.isEmpty(str) || j <= 0 || monitorProcessHook == null) {
            return;
        }
        if (baseHttpRequestInfo.downloadFile && baseHttpRequestInfo.hasReportStreamingApiAll.get()) {
            return;
        }
        if (baseHttpRequestInfo.downloadFile) {
            baseHttpRequestInfo.hasReportStreamingApiAll.set(true);
        }
        monitorProcessHook.monitorApiOk(j, j2, str, str2, baseHttpRequestInfo);
    }

    public static boolean newCookieBlockPositionEnabled() {
        return sNewCookieBlockPositionEnabled;
    }

    public static boolean onCallToResponseCallback(Map<String, List<String>> map) {
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (sAddResponseHeadersCallback == null) {
            return false;
        }
        boolean onCallToRetryRequestByTuringHeader = sAddResponseHeadersCallback.onCallToRetryRequestByTuringHeader(map2);
        map2.remove(BDTURING_VERIFY_HEADER);
        return onCallToRetryRequestByTuringHeader;
    }

    public static void putCommonParams(Map<String, String> map, boolean z) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            apiProcessHook.putCommonParams(map2, z);
        }
    }

    public static synchronized void setAddResponseHeadersCallback(addResponseHeadersCallback addresponseheaderscallback) {
        synchronized (NetworkParams.class) {
            sAddResponseHeadersCallback = (addResponseHeadersCallback) ZeusTransformUtils.wrapperContextForParams(addresponseheaderscallback, addResponseHeadersCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static void setAddSecurityFactorProcessCallback(AddSecurityFactorProcessCallback addSecurityFactorProcessCallback) {
        sAddSecurityFactorProcessCallback = (AddSecurityFactorProcessCallback) ZeusTransformUtils.wrapperContextForParams(addSecurityFactorProcessCallback, AddSecurityFactorProcessCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setApiProcessHook(ApiProcessHook apiProcessHook) {
        sApiProcessHook = (ApiProcessHook) ZeusTransformUtils.wrapperContextForParams(apiProcessHook, ApiProcessHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setApiRequestInterceptor(ApiRequestInterceptor apiRequestInterceptor) {
        sApiInterceptor = (ApiRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(apiRequestInterceptor, ApiRequestInterceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setAppCookieStore(AppCookieStore appCookieStore) {
        sAppCookieStore = (AppCookieStore) ZeusTransformUtils.wrapperContextForParams(appCookieStore, AppCookieStore.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setCdnConnectionQualitySamplerHook(CdnConnectionQualitySamplerHook cdnConnectionQualitySamplerHook) {
        sCdnConnectionQualitySamplerHook = (CdnConnectionQualitySamplerHook) ZeusTransformUtils.wrapperContextForParams(cdnConnectionQualitySamplerHook, CdnConnectionQualitySamplerHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setCommandListener(CommandListener commandListener) {
        sCommandListener = (CommandListener) ZeusTransformUtils.wrapperContextForParams(commandListener, CommandListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setConnectionQualitySamplerHook(ConnectionQualitySamplerHook connectionQualitySamplerHook) {
        sConnectionQualitySamplerHook = (ConnectionQualitySamplerHook) ZeusTransformUtils.wrapperContextForParams(connectionQualitySamplerHook, ConnectionQualitySamplerHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setCookieMgrInited(boolean z) {
        if (sCookieMgrInited.get() == z) {
            return;
        }
        sCookieMgrInited.getAndSet(z);
        cookieInitedCountDown();
        if (z) {
            return;
        }
        sCookieInitedCountDown = new CountDownLatch(1);
    }

    public static void setCookieShareInterceptor(CookieShareInterceptor cookieShareInterceptor) {
        sCookieShareInterceptor = (CookieShareInterceptor) ZeusTransformUtils.wrapperContextForParams(cookieShareInterceptor, CookieShareInterceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setDefaultUserAgent(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    char[] charArray = str.toCharArray();
                    int length = charArray.length;
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        if (charArray[i] < ' ' || charArray[i] > '~') {
                            charArray[i] = '?';
                            z = true;
                        }
                    }
                    if (z) {
                        str = new String(charArray);
                    }
                }
            } catch (Exception unused) {
            }
        }
        sUserAgent = str;
    }

    @Deprecated
    public static void setDynamicTimeOutEnable(boolean z) {
    }

    public static void setMonitorProcessHook(MonitorProcessHook monitorProcessHook) {
        sMonitorProcessHook = (MonitorProcessHook) ZeusTransformUtils.wrapperContextForParams(monitorProcessHook, MonitorProcessHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setNewCookieBlockPositionEnabled(boolean z) {
        sNewCookieBlockPositionEnabled = z;
    }

    public static void setOldMonitorProcessHook(OldMonitorProcessHook oldMonitorProcessHook) {
        sOldMonitorProcessHook = (OldMonitorProcessHook) ZeusTransformUtils.wrapperContextForParams(oldMonitorProcessHook, OldMonitorProcessHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setStreamProcessor(StreamProcessor streamProcessor) {
        sStreamProcessor = (StreamProcessor) ZeusTransformUtils.wrapperContextForParams(streamProcessor, StreamProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Deprecated
    public static void setUseDnsMapping(int i) {
        sUseDnsMapping = i;
    }

    public static boolean shouldRetryRequestFromTuringHeaders(int i, Map<String, List<String>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i != 200 || Looper.getMainLooper() == Looper.myLooper()) {
            return false;
        }
        return onCallToResponseCallback(map2);
    }

    public static String tryAddRequestVertifyParams(String str, boolean z, Object... objArr) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        return apiProcessHook != null ? apiProcessHook.addRequestVertifyParams(str, z, objArr) : str;
    }

    public static Map<String, String> tryAddSecurityFactor(String str, Map<String, List<String>> map) {
        Map<String, List<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AddSecurityFactorProcessCallback addSecurityFactorProcessCallback = sAddSecurityFactorProcessCallback;
        if (addSecurityFactorProcessCallback != null) {
            return addSecurityFactorProcessCallback.onCallToAddSecurityFactor(str, map2);
        }
        return null;
    }

    public static CookieManager tryNecessaryInit() {
        return tryNecessaryInit("");
    }

    public static CookieManager tryNecessaryInit(String str) {
        synchronized (sCookieLock) {
            if (!sCookieMgrInited.get()) {
                try {
                    CountDownLatch countDownLatch = sCookieInitedCountDown;
                    if (countDownLatch != null) {
                        countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                        if (sCookieInitedCountDown.getCount() == 1) {
                            sCookieInitedCountDown.countDown();
                        }
                    }
                } catch (Exception unused) {
                }
                sCookieMgrInited.getAndSet(true);
            }
        }
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            apiProcessHook.onTryInit();
        }
        CookieManager cookieManager = null;
        try {
            cookieManager = CookieManager.getInstance();
            if (!cookieManager.acceptCookie()) {
                cookieManager.setAcceptCookie(true);
            }
        } catch (Throwable unused2) {
        }
        return cookieManager;
    }
}
