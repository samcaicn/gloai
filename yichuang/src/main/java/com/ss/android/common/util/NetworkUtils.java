package com.ss.android.common.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.CookieManager;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.a.a.b_.e;
import com.ss.android.a.a.b_.f;
import com.ss.android.a.a.c_.a;
import com.ss.android.a.a.d;
import com.ss.android.b.b_;
import com.ss.android.common.a.c;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.apache.http.client.RedirectHandler;
import org.apache.http.params.HttpParams;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NetworkUtils {
    public static final int CONNECT_TIMEOUT = 15000;
    public static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";
    public static final String CONTENT_TYPE_OCTET = "application/octet-stream";
    static final boolean DEBUG_MOBILE = false;
    public static final long DEFAULT_CONN_POOL_TIMEOUT = 15000;
    public static final int DEFAULT_MAX_CONNECTIONS_PER_ROUTE = 4;
    private static final String ENAME_MAX_AGE = "max-age";
    public static final String HNAME_CACHE_CONTROL = "Cache-Control";
    public static final String HNAME_ETAG = "ETag";
    public static final String HNAME_IF_MODIFIED_SINCE = "If-Modified-Since";
    public static final String HNAME_IF_NONE_MATCH = "If-None-Match";
    public static final String HNAME_LAST_MODIFIED = "Last-Modified";
    public static final String HNAME_X_SS_SIGN = "X-SS-SIGN";
    public static final int IO_TIMEOUT = 15000;
    static final int MAX_API_RESPONSE_LENGTH = 5242880;
    public static final String PNAME_REMOTE_ADDRESS = "x-snssdk.remoteaddr";
    public static final int SOCKET_BUFFER_SIZE = 8192;
    static final String TAG = "NetworkUtils";
    public static final boolean USE_KEEP_ALIVE = true;
    public static final boolean USE_PROXY = false;
    private static volatile boolean mAllowKeepAlive = true;
    private static volatile long mLocalTime = -1;
    private static volatile long mServerTime = -1;
    private static ApiRequestInterceptor sApiInterceptor = null;
    private static ApiLibrarySelector sApiLibSelector = null;
    private static ApiProcessHook sApiProcessHook = null;
    private static Context sAppContext = null;
    private static CommandListener sCommandListener = null;
    private static final Object sCookieLock = new Object();
    private static volatile boolean sCookieMgrInited = false;
    private static volatile boolean sHasRebuildSsl = false;
    private static MonitorProcessHook sMonitorProcessHook = null;
    private static OldMonitorProcessHook sOldMonitorProcessHook = null;
    private static volatile ServerTimeFromResponse sServerTimeFromResponse = null;
    private static String sShareCookieHost = ".snssdk.com";
    private static volatile int sUseDnsMapping = -1;
    private static String sUserAgent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ApiLibrarySelector {
        boolean useOkHttp(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ApiProcessHook {
        String addCommonParams(String str, boolean z);

        void handleApiError(String str, Throwable th, long j, HttpRequestInfo httpRequestInfo);

        void handleApiOk(String str, long j, HttpRequestInfo httpRequestInfo);

        void onTryInit();

        void putCommonParams(List<e> list, boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ApiRequestInterceptor {
        String filterUrl(String str);

        List<String> getShareCookie(CookieManager cookieManager, String str);

        List<String> getShareCookieHostList(String str);

        List<InetAddress> resolveInetAddresses(String str);

        String tryDnsMapping(String str, String[] strArr);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface CommandListener {
        String getHeaderKey();

        void onCommandReceived(List<String> list);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class HttpRequestInfo {
        public String remoteIp;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface MonitorProcessHook {
        boolean isMonitorEnable();

        void monitorApiError(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo, Throwable th);

        void monitorApiOk(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OldMonitorProcessHook {
        boolean getOldmonitorSwitch();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface RequestHandler {
        void abort();

        URI getURI();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ServerTimeFromResponse {
        long getTimeStamp(String str);
    }

    public static void setServerTimeFromResponse(ServerTimeFromResponse serverTimeFromResponse) {
        sServerTimeFromResponse = (ServerTimeFromResponse) ZeusTransformUtils.wrapperContextForParams(serverTimeFromResponse, ServerTimeFromResponse.class, "com.byted.broadcast.lite");
    }

    public static int getServerTime() {
        long currentTimeMillis = System.currentTimeMillis();
        if (mServerTime > 0) {
            currentTimeMillis = (mServerTime + System.currentTimeMillis()) - mLocalTime;
        }
        Logger.d(TAG, "getServerTime = " + currentTimeMillis);
        return (int) (currentTimeMillis / 1000);
    }

    public static void setShareCookieHost(String str) {
        sShareCookieHost = str;
    }

    public static String getShareCookieHost() {
        return sShareCookieHost;
    }

    public static void handleApiError(String str, Throwable th, long j, HttpRequestInfo httpRequestInfo) {
        if (StringUtils.isEmpty(str) || th == null) {
            return;
        }
        ApiProcessHook apiProcessHook = sApiProcessHook;
        MonitorProcessHook monitorProcessHook = sMonitorProcessHook;
        boolean z = monitorProcessHook != null && monitorProcessHook.isMonitorEnable();
        if (apiProcessHook != null && !z) {
            apiProcessHook.handleApiError(str, th, j, httpRequestInfo);
        }
        b.a().a(str, new Exception(th));
    }

    public static void handleApiOk(String str, long j, HttpRequestInfo httpRequestInfo) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        MonitorProcessHook monitorProcessHook = sMonitorProcessHook;
        boolean z = monitorProcessHook != null && monitorProcessHook.isMonitorEnable();
        if (!StringUtils.isEmpty(str) && j > 0 && apiProcessHook != null && !z) {
            apiProcessHook.handleApiOk(str, j, httpRequestInfo);
        }
        b.a().b(str);
    }

    public static void handleTimeStampFromResponse(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sServerTimeFromResponse != null) {
            long timeStamp = sServerTimeFromResponse.getTimeStamp(str);
            if (timeStamp > 0) {
                mServerTime = timeStamp;
                mLocalTime = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (str.length() >= 8000) {
            return;
        }
        try {
            long optLong = ((JSONObject) ZeusTransformUtils.preCheckCast(new JSONObject(str).get("extra"), JSONObject.class, "com.byted.broadcast.lite")).optLong("now", -1L);
            Logger.d(TAG, "now = " + optLong);
            if (optLong >= 0) {
                mServerTime = optLong;
                mLocalTime = System.currentTimeMillis();
            }
        } catch (Exception unused) {
        }
    }

    public static void monitorApiError(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo, Throwable th) {
        MonitorProcessHook monitorProcessHook;
        if (StringUtils.isEmpty(str) || th == null || (monitorProcessHook = sMonitorProcessHook) == null) {
            return;
        }
        monitorProcessHook.monitorApiError(j, j2, str, str2, httpRequestInfo, th);
    }

    public static void monitorApiSample(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo) {
        MonitorProcessHook monitorProcessHook = sMonitorProcessHook;
        if (StringUtils.isEmpty(str) || j <= 0 || monitorProcessHook == null) {
            return;
        }
        monitorProcessHook.monitorApiOk(j, j2, str, str2, httpRequestInfo);
    }

    public static boolean testIsSSBinary(String str) {
        if (str == null) {
            return false;
        }
        int indexOf = str.indexOf(CONTENT_TYPE_OCTET);
        if (indexOf >= 0) {
            indexOf = str.indexOf("ssmix=", indexOf + 24);
        }
        return indexOf > 0;
    }

    public static CookieManager tryNecessaryInit() {
        synchronized (sCookieLock) {
            if (!sCookieMgrInited) {
                try {
                    Thread.sleep(1500L);
                } catch (Exception unused) {
                }
                sCookieMgrInited = true;
            }
        }
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            apiProcessHook.onTryInit();
        }
        CookieManager cookieManager = CookieManager.getInstance();
        if (!cookieManager.acceptCookie()) {
            cookieManager.setAcceptCookie(true);
        }
        return cookieManager;
    }

    public static CommandListener getCommandListener() {
        return sCommandListener;
    }

    public static void setCommandListener(CommandListener commandListener) {
        sCommandListener = (CommandListener) ZeusTransformUtils.wrapperContextForParams(commandListener, CommandListener.class, "com.byted.broadcast.lite");
    }

    public static boolean getAllowKeepAlive() {
        return mAllowKeepAlive;
    }

    public static void setAllowKeepAlive(boolean z) {
        mAllowKeepAlive = z;
    }

    public static boolean getHasRebuildSsl() {
        return sHasRebuildSsl;
    }

    public static void setHasRebuildSsl(boolean z) {
        sHasRebuildSsl = z;
    }

    public static Context getAppContext() {
        return sAppContext;
    }

    public static void setAppContext(Context context) {
        sAppContext = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
    }

    public static void setDefaultUserAgent(String str) {
        if (str != null) {
            try {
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
            } catch (Exception unused) {
            }
        }
        sUserAgent = str;
    }

    public static String getUserAgent() {
        return sUserAgent;
    }

    public static void setUserAgent(HttpParams httpParams) {
        HttpParams httpParams2 = (HttpParams) ZeusTransformUtils.wrapperContextForParams(httpParams, HttpParams.class, "com.byted.broadcast.lite");
        String str = sUserAgent;
        if (StringUtils.isEmpty(str)) {
            return;
        }
        a.a(httpParams2, str);
    }

    public static ApiRequestInterceptor getApiRequestInterceptor() {
        return sApiInterceptor;
    }

    public static void setApiRequestInterceptor(ApiRequestInterceptor apiRequestInterceptor) {
        sApiInterceptor = (ApiRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(apiRequestInterceptor, ApiRequestInterceptor.class, "com.byted.broadcast.lite");
    }

    public static void setApiProcessHook(ApiProcessHook apiProcessHook) {
        sApiProcessHook = (ApiProcessHook) ZeusTransformUtils.wrapperContextForParams(apiProcessHook, ApiProcessHook.class, "com.byted.broadcast.lite");
    }

    public static void setMonitorProcessHook(MonitorProcessHook monitorProcessHook) {
        sMonitorProcessHook = (MonitorProcessHook) ZeusTransformUtils.wrapperContextForParams(monitorProcessHook, MonitorProcessHook.class, "com.byted.broadcast.lite");
    }

    public static void setApiLibrarySelector(ApiLibrarySelector apiLibrarySelector) {
        sApiLibSelector = (ApiLibrarySelector) ZeusTransformUtils.wrapperContextForParams(apiLibrarySelector, ApiLibrarySelector.class, "com.byted.broadcast.lite");
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                return 1 == activeNetworkInfo.getType();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isMobile(Context context) {
        NetworkType networkType = getNetworkType((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        return NetworkType.MOBILE_2G == networkType || NetworkType.MOBILE_3G == networkType || NetworkType.MOBILE_4G == networkType || NetworkType.MOBILE == networkType;
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String getMacAddress(Context context) {
        try {
            WifiInfo connectionInfo = SystemHookUtils.getConnectionInfo((WifiManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("wifi"), WifiManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (connectionInfo != null) {
                return SystemHookUtils.getMacAddress(connectionInfo, "com.byted.broadcast.lite");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static List<String> getShareCookie(CookieManager cookieManager, String str) {
        ApiRequestInterceptor apiRequestInterceptor = sApiInterceptor;
        if (apiRequestInterceptor != null) {
            return apiRequestInterceptor.getShareCookie(cookieManager, str);
        }
        return null;
    }

    public static List<String> getShareCookieHostList(String str) {
        ApiRequestInterceptor apiRequestInterceptor = sApiInterceptor;
        if (apiRequestInterceptor != null) {
            return apiRequestInterceptor.getShareCookieHostList(str);
        }
        return null;
    }

    public static NetworkType getNetworkType(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return NetworkType.WIFI;
                }
                if (type == 0) {
                    switch (((TelephonyManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")).getNetworkType()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return NetworkType.MOBILE_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return NetworkType.MOBILE_3G;
                        case 13:
                            return NetworkType.MOBILE_4G;
                        default:
                            return NetworkType.MOBILE;
                    }
                }
                return NetworkType.MOBILE;
            }
            return NetworkType.NONE;
        } catch (Throwable unused) {
            return NetworkType.MOBILE;
        }
    }

    public static String getNetworkAccessType(Context context) {
        return getNetworkAccessType(getNetworkType((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.common.util.NetworkUtils$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType;

        static {
            int[] iArr = new int[NetworkType.values().length];
            $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType = iArr;
            try {
                iArr[NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[NetworkType.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[NetworkType.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[NetworkType.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[NetworkType.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String getNetworkAccessType(NetworkType networkType) {
        String str;
        try {
            int i = AnonymousClass1.$SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[networkType.ordinal()];
            if (i == 1) {
                str = "wifi";
            } else if (i == 2) {
                str = "2g";
            } else if (i == 3) {
                str = "3g";
            } else if (i == 4) {
                str = "4g";
            } else {
                if (i != 5) {
                    return "";
                }
                str = "mobile";
            }
            return str;
        } catch (Exception unused) {
            return "";
        }
    }

    public static void setTimeout(URLConnection uRLConnection) {
        if (uRLConnection != null) {
            uRLConnection.setConnectTimeout(15000);
            uRLConnection.setReadTimeout(15000);
        }
    }

    public static byte[] downloadFile(int i, String str) throws Exception {
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, str);
        }
        return null;
    }

    public static InputStream downloadFile(String str) throws Exception {
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(str);
        }
        return null;
    }

    public static byte[] stream2ByteArray(int i, InputStream inputStream, long j) throws IOException {
        if (inputStream == null) {
            return null;
        }
        try {
            if (j > 2147483647L) {
                Logger.w(TAG, "HTTP entity too large to be buffered in memory");
                return null;
            }
            if (j < 0) {
                j = 4096;
            } else if (j > i) {
                Logger.w(TAG, "entity length exceed given maxLength: " + i + " " + j);
                return null;
            }
            com.ss.android.a.a.e_.a aVar = new com.ss.android.a.a.e_.a((int) j);
            byte[] bArr = new byte[4096];
            int i2 = 0;
            do {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return aVar.a();
                }
                aVar.a(bArr, 0, read);
                i2 += read;
            } while (i2 <= i);
            Logger.w(TAG, "entity length did exceed given maxLength");
            return null;
        } finally {
            inputStream.close();
        }
    }

    public static boolean downloadFile(int i, String str, String str2, String str3, String str4, IDownloadPublisher<String> iDownloadPublisher, String str5, TaskInfo taskInfo, List<e> list, String[] strArr, int[] iArr) throws Exception {
        IDownloadPublisher<String> iDownloadPublisher2 = (IDownloadPublisher) ZeusTransformUtils.wrapperContextForParams(iDownloadPublisher, IDownloadPublisher.class, "com.byted.broadcast.lite");
        List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, str, str2, str3, str4, iDownloadPublisher2, str5, taskInfo, list2, strArr, iArr);
        }
        return false;
    }

    public static boolean downloadVideo(int i, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2, StringBuffer stringBuffer3, IDownloadPublisher<String> iDownloadPublisher, String str2, TaskInfo taskInfo, List<e> list, String[] strArr, int[] iArr, RedirectHandler redirectHandler) throws Exception {
        IDownloadPublisher<String> iDownloadPublisher2 = (IDownloadPublisher) ZeusTransformUtils.wrapperContextForParams(iDownloadPublisher, IDownloadPublisher.class, "com.byted.broadcast.lite");
        List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        RedirectHandler redirectHandler2 = (RedirectHandler) ZeusTransformUtils.wrapperContextForParams(redirectHandler, RedirectHandler.class, "com.byted.broadcast.lite");
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, str, stringBuffer, stringBuffer2, stringBuffer3, iDownloadPublisher2, str2, taskInfo, list2, strArr, iArr, redirectHandler2);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a0, code lost:
    
        r24.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01a3, code lost:
    
        if (r9 <= 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a7, code lost:
    
        r8.seek(0);
        r1 = new java.io.FileOutputStream(new java.io.File(r25, r31));
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01b8, code lost:
    
        r2 = r8.read(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01bc, code lost:
    
        if (r2 == (-1)) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01be, code lost:
    
        r1.write(r0, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c3, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01c7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c8, code lost:
    
        r2 = r0;
        r10 = r1;
        r1 = null;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01cd, code lost:
    
        r2 = r0;
        r1 = null;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01d1, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01d4, code lost:
    
        r6.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d7, code lost:
    
        safeClose(null, "close instream exception ");
        safeClose(null, "close outstream exception ");
        safeClose(null, "close random file exception ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01e2, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01e3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01e4, code lost:
    
        r1 = null;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01e8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01e9, code lost:
    
        r1 = null;
        r10 = null;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0143, code lost:
    
        com.bytedance.common.utility.Logger.w(com.ss.android.common.util.NetworkUtils.TAG, "entity length did exceed given maxLength");
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0150, code lost:
    
        throw new com.ss.android.common.util.DownloadFileTooLargeException(r28, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0151, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0152, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0060, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.RandomAccessFile] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean stream2File(java.io.InputStream r24, long r25, com.ss.android.common.util.NetworkUtils.RequestHandler r27, int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, com.ss.android.common.util.IDownloadPublisher<java.lang.String> r32, java.lang.String r33, com.ss.android.common.util.TaskInfo r34) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.util.NetworkUtils.stream2File(java.io.InputStream, long, com.ss.android.common.util.NetworkUtils$RequestHandler, int, java.lang.String, java.lang.String, java.lang.String, com.ss.android.common.util.IDownloadPublisher, java.lang.String, com.ss.android.common.util.TaskInfo):boolean");
    }

    public static void safeClose(Closeable closeable) {
        safeClose((Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite"), null);
    }

    private static void safeClose(Closeable closeable, String str) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (Exception e2) {
                if (!Logger.debug() || str == null) {
                    return;
                }
                Logger.d(TAG, str + " " + e2);
            }
        }
    }

    public static String addCommonParams(String str, boolean z) {
        ApiProcessHook apiProcessHook = sApiProcessHook;
        return apiProcessHook != null ? apiProcessHook.addCommonParams(str, z) : str;
    }

    private static String joinCommonParams(String str, List<e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(str) || list2 == null || list2.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(com.ss.android.a.a.a_.a_.a.a((List<? extends d>) list2, "UTF-8"));
        return sb.toString();
    }

    private static void putCommonParams(List<e> list, boolean z) {
        List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ApiProcessHook apiProcessHook = sApiProcessHook;
        if (apiProcessHook != null) {
            apiProcessHook.putCommonParams(list2, z);
        }
    }

    public static String filterUrl(String str) {
        ApiRequestInterceptor apiRequestInterceptor;
        return (StringUtils.isEmpty(str) || (apiRequestInterceptor = sApiInterceptor) == null) ? str : apiRequestInterceptor.filterUrl(str);
    }

    public static String tryDnsMapping(String str, String[] strArr) {
        ApiRequestInterceptor apiRequestInterceptor;
        if (sUseDnsMapping <= 0 || strArr == null || strArr.length <= 0 || (str != null && str.startsWith("https://"))) {
            return str;
        }
        Context context = sAppContext;
        NetworkType networkType = context != null ? getNetworkType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : null;
        if (networkType == null) {
            return str;
        }
        int i = AnonymousClass1.$SwitchMap$com$ss$android$common$util$NetworkUtils$NetworkType[networkType.ordinal()];
        int i2 = 4;
        if (i == 1) {
            i2 = 1;
        } else if (i != 2) {
            if (i == 3 || i == 4) {
                i2 = 2;
            } else if (i != 5) {
                i2 = 0;
            }
        }
        if ((sUseDnsMapping & i2) != 0 && (apiRequestInterceptor = sApiInterceptor) != null) {
            String tryDnsMapping = apiRequestInterceptor.tryDnsMapping(str, strArr);
            if (!StringUtils.isEmpty(tryDnsMapping)) {
                return tryDnsMapping;
            }
            strArr[0] = null;
            return str;
        }
        return str;
    }

    public static boolean getUseDnsMapping() {
        return sUseDnsMapping > 0;
    }

    public static void setUseDnsMapping(int i) {
        sUseDnsMapping = i;
    }

    public static String executeGet(int i, int i2, String str) throws Exception {
        return executeGet(i, i2, str, true, true);
    }

    public static String executeGet(int i, String str) throws Exception {
        return executeGet(0, i, str, true, true);
    }

    public static String executeGet(int i, int i2, String str, int i3, int i4) throws Exception {
        return executeGet(i, i2, str, true, true, (List<com.ss.android.a.a.b>) null, (f) null, true);
    }

    public static String executeGet(int i, String str, int i2, int i3) throws Exception {
        return executeGet(0, i, str, true, true, (List<com.ss.android.a.a.b>) null, (f) null, true);
    }

    public static String executeGet(int i, int i2, String str, boolean z) throws Exception {
        return executeGet(i, i2, str, z, true);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2) throws Exception {
        return executeGet(i, i2, str, z, z2, (List<com.ss.android.a.a.b>) null, (f) null, true);
    }

    public static String executeGet(int i, String str, boolean z) throws Exception {
        return executeGet(0, i, str, z, true);
    }

    public static String executeGet(int i, String str, boolean z, boolean z2) throws Exception {
        return executeGet(0, i, str, z, z2, (List<com.ss.android.a.a.b>) null, (f) null, true);
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<com.ss.android.a.a.b> list, f fVar, boolean z3) throws Exception {
        return executeGet(0, i, str, z, z2, (List<com.ss.android.a.a.b>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), fVar, z3);
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<com.ss.android.a.a.b> list, f fVar, boolean z3) throws Exception {
        List<com.ss.android.a.a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String filterUrl = filterUrl(str);
        if (filterUrl == null) {
            return null;
        }
        if (z2) {
            filterUrl = addCommonParams(filterUrl, true);
        }
        boolean z4 = !mAllowKeepAlive ? false : z;
        if (Logger.debug()) {
            Logger.v(TAG, "GET " + z4 + " " + filterUrl);
        }
        c b = com.ss.android.common.a.a_.b();
        if (b != null) {
            filterUrl = b.a(filterUrl, null, false);
        }
        String str2 = filterUrl;
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, i2, str2, list2, z4, z2, fVar, z3);
        }
        return null;
    }

    public static String executeGet(int i, int i2, String str, List<e> list) throws Exception {
        return executeGet(i, i2, str, true, true, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, String str, List<e> list) throws Exception {
        return executeGet(0, i, str, true, true, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, int i2, String str, int i3, int i4, List<e> list) throws Exception {
        return executeGet(i, i2, str, true, true, null, null, true, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, String str, int i2, int i3, List<e> list) throws Exception {
        return executeGet(0, i, str, true, true, null, null, true, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, int i2, String str, boolean z, List<e> list) throws Exception {
        return executeGet(i, i2, str, z, true, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<e> list) throws Exception {
        return executeGet(i, i2, str, z, z2, null, null, true, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, String str, boolean z, List<e> list) throws Exception {
        return executeGet(0, i, str, z, true, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<e> list) throws Exception {
        return executeGet(0, i, str, z, z2, null, null, true, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, String str, boolean z, boolean z2, List<com.ss.android.a.a.b> list, f fVar, boolean z3, List<e> list2) throws Exception {
        return executeGet(0, i, str, z, z2, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), fVar, z3, (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"));
    }

    public static String executeGet(int i, int i2, String str, boolean z, boolean z2, List<com.ss.android.a.a.b> list, f fVar, boolean z3, List<e> list2) throws Exception {
        List<com.ss.android.a.a.b> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<e> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        String filterUrl = filterUrl(str);
        if (filterUrl == null) {
            return null;
        }
        if (z2) {
            filterUrl = addCommonParams(filterUrl, true);
        }
        boolean z4 = !mAllowKeepAlive ? false : z;
        if (Logger.debug()) {
            Logger.v(TAG, "GET " + z4 + " " + filterUrl);
        }
        c b = com.ss.android.common.a.a_.b();
        String a = b != null ? b.a(filterUrl, list4, true) : filterUrl;
        com.ss.android.common.a.b a2 = com.ss.android.common.a.a_.a();
        if (a2 != null) {
            return a2.a(i, i2, a, list3, z4, z2, fVar, z3);
        }
        return null;
    }

    public static void addCacheValidationHeaders(List<com.ss.android.a.a.b> list, String str, String str2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        if (!StringUtils.isEmpty(str)) {
            list2.add(new com.ss.android.a.a.b_.a(HNAME_IF_NONE_MATCH, str));
        }
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        list2.add(new com.ss.android.a.a.b_.a(HNAME_IF_MODIFIED_SINCE, str2));
    }

    public static Pair<String, String> parseContentType(String str) {
        String str2 = null;
        if (str == null) {
            return null;
        }
        com.ss.android.a.a.c[] d2 = new com.ss.android.a.a.b_.a(DownloadUtils.CONTENT_TYPE, str).d();
        if (d2.length == 0) {
            return null;
        }
        int i = 0;
        com.ss.android.a.a.c cVar = d2[0];
        String a = cVar.a();
        d[] c = cVar.c();
        if (c != null) {
            int length = c.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                d dVar = c[i];
                if ("charset".equalsIgnoreCase(dVar.a())) {
                    str2 = dVar.b();
                    break;
                }
                i++;
            }
        }
        return new Pair<>(a, str2);
    }

    public static String getEtag(f fVar) {
        com.ss.android.a.a.b a;
        if (fVar == null || (a = fVar.a(HNAME_ETAG)) == null) {
            return null;
        }
        return a.c();
    }

    public static String getLastModified(f fVar) {
        com.ss.android.a.a.b a;
        if (fVar == null || (a = fVar.a("Last-Modified")) == null) {
            return null;
        }
        return a.c();
    }

    public static long extractMaxAge(f fVar) {
        com.ss.android.a.a.b a;
        if (fVar == null || (a = fVar.a("Cache-Control")) == null) {
            return -1L;
        }
        try {
            com.ss.android.a.a.c[] d2 = a.d();
            if (d2 != null) {
                for (com.ss.android.a.a.c cVar : d2) {
                    if (ENAME_MAX_AGE.equals(cVar.a())) {
                        String b = cVar.b();
                        if (b != null) {
                            return Long.parseLong(b);
                        }
                        return -1L;
                    }
                }
            }
        } catch (Exception e2) {
            Logger.w(TAG, "extract max-age exception: " + e2);
        }
        return -1L;
    }

    public static String executePost(int i, int i2, String str, List<e> list, com.ss.android.common.a.d[] dVarArr) throws Exception {
        List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String filterUrl = filterUrl(str);
        if (filterUrl == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        putCommonParams(arrayList, true);
        String joinCommonParams = joinCommonParams(filterUrl, arrayList);
        list2.addAll(arrayList);
        String[] strArr = new String[1];
        try {
            if (Logger.debug()) {
                Logger.v(TAG, "POST " + strArr[0] + " " + joinCommonParams + " " + Arrays.toString(list2.toArray()));
            }
        } catch (Exception unused) {
        }
        c b = com.ss.android.common.a.a_.b();
        if (b != null) {
            joinCommonParams = b.a(joinCommonParams, list2, false);
        }
        String str2 = joinCommonParams;
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, i2, str2, list2, true, dVarArr);
        }
        return null;
    }

    public static String executePost(int i, String str, List<e> list, com.ss.android.common.a.d[] dVarArr) throws Exception {
        return executePost(0, i, str, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), dVarArr);
    }

    public static String executePost(int i, int i2, String str, List<e> list) throws Exception {
        return executePost(i, i2, str, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (com.ss.android.common.a.d[]) null);
    }

    public static String uploadFile(int i, String str, String str2, String str3, IUploadPublisher iUploadPublisher, long j, com.ss.android.common.a.d[] dVarArr) throws Exception {
        IUploadPublisher<Long> iUploadPublisher2 = (IUploadPublisher) ZeusTransformUtils.wrapperContextForParams(iUploadPublisher, IUploadPublisher.class, "com.byted.broadcast.lite");
        String filterUrl = filterUrl(str);
        if (filterUrl != null && !StringUtils.isEmpty(str3)) {
            File file = new File(str3);
            com.ss.android.common.a.a_.a aVar = new com.ss.android.common.a.a_.a();
            aVar.a(str2, file);
            ArrayList arrayList = new ArrayList();
            putCommonParams(arrayList, true);
            String joinCommonParams = joinCommonParams(filterUrl, arrayList);
            com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
            if (a != null) {
                return a.a(i, joinCommonParams, aVar, iUploadPublisher2, j, dVarArr);
            }
        }
        return null;
    }

    public static String executePost(int i, String str, List<e> list) throws Exception {
        return executePost(0, i, str, (List<e>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (com.ss.android.common.a.d[]) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String executePost(int r7, java.lang.String r8, byte[] r9, com.ss.android.common.util.NetworkUtils.CompressType r10, java.lang.String r11) throws java.lang.Exception {
        /*
            java.lang.String r3 = filterUrl(r8)
            r8 = 0
            if (r3 != 0) goto L8
            return r8
        L8:
            r0 = 0
            if (r9 != 0) goto Ld
            byte[] r9 = new byte[r0]
        Ld:
            int r1 = r9.length
            com.ss.android.common.util.NetworkUtils$CompressType r2 = com.ss.android.common.util.NetworkUtils.CompressType.GZIP
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 != r10) goto L4d
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream
            r10.<init>(r4)
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r10)
            r0.write(r9)     // Catch: java.lang.Throwable -> L2d
            r0.close()
            byte[] r9 = r10.toByteArray()
            java.lang.String r10 = "gzip"
        L2a:
            r4 = r9
            r5 = r10
            goto L81
        L2d:
            r7 = move-exception
            java.lang.String r9 = "NetworkUtils"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r10.<init>()     // Catch: java.lang.Throwable -> L48
            java.lang.String r11 = "compress with gzip exception: "
            r10.append(r11)     // Catch: java.lang.Throwable -> L48
            r10.append(r7)     // Catch: java.lang.Throwable -> L48
            java.lang.String r7 = r10.toString()     // Catch: java.lang.Throwable -> L48
            com.bytedance.common.utility.Logger.w(r9, r7)     // Catch: java.lang.Throwable -> L48
            r0.close()
            return r8
        L48:
            r7 = move-exception
            r0.close()
            throw r7
        L4d:
            com.ss.android.common.util.NetworkUtils$CompressType r2 = com.ss.android.common.util.NetworkUtils.CompressType.DEFLATER
            if (r2 != r10) goto L7f
            r10 = 128(0x80, float:1.794E-43)
            if (r1 <= r10) goto L7f
            java.io.ByteArrayOutputStream r10 = new java.io.ByteArrayOutputStream
            r10.<init>(r4)
            java.util.zip.Deflater r1 = new java.util.zip.Deflater
            r1.<init>()
            r1.setInput(r9)
            r1.finish()
            byte[] r9 = new byte[r4]
        L67:
            boolean r2 = r1.finished()
            if (r2 != 0) goto L75
            int r2 = r1.deflate(r9)
            r10.write(r9, r0, r2)
            goto L67
        L75:
            r1.end()
            byte[] r9 = r10.toByteArray()
            java.lang.String r10 = "deflate"
            goto L2a
        L7f:
            r5 = r8
            r4 = r9
        L81:
            com.ss.android.common.a.b r0 = com.ss.android.common.a.a_.a()
            if (r0 == 0) goto L8f
            r1 = 0
            r2 = r7
            r6 = r11
            java.lang.String r7 = r0.a(r1, r2, r3, r4, r5, r6)
            return r7
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.util.NetworkUtils.executePost(int, java.lang.String, byte[], com.ss.android.common.util.NetworkUtils$CompressType, java.lang.String):java.lang.String");
    }

    public static String postFile(int i, String str, String str2, String str3) throws Exception {
        com.ss.android.common.a.a_.a aVar = new com.ss.android.common.a.a_.a();
        aVar.a(str2, new File(str3));
        return executePost(0, i, str, aVar);
    }

    public static String postFile(int i, String str, String str2, String str3, Map<String, String> map, com.ss.android.common.a.d[] dVarArr) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.ss.android.common.a.a_.a aVar = new com.ss.android.common.a.a_.a();
        aVar.a(str2, new File(str3));
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                aVar.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return executePost(0, i, str, aVar, dVarArr);
    }

    public static String postData(int i, String str, String str2, byte[] bArr, String str3, Map<String, String> map, com.ss.android.common.a.d[] dVarArr) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        com.ss.android.common.a.a_.a aVar = new com.ss.android.common.a.a_.a();
        aVar.a(str2, bArr, str3);
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                aVar.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return executePost(0, i, str, aVar, dVarArr);
    }

    public static String executePost(int i, int i2, String str, com.ss.android.common.a.a_.a aVar, com.ss.android.common.a.d[] dVarArr) throws Exception {
        String filterUrl = filterUrl(str);
        if (filterUrl == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        putCommonParams(arrayList, true);
        String joinCommonParams = joinCommonParams(filterUrl, arrayList);
        com.ss.android.common.a.b a = com.ss.android.common.a.a_.a();
        if (a != null) {
            return a.a(i, i2, joinCommonParams, arrayList, aVar, dVarArr);
        }
        return null;
    }

    public static String executePost(int i, int i2, String str, com.ss.android.common.a.a_.a aVar) throws Exception {
        return executePost(i, i2, str, aVar, (com.ss.android.common.a.d[]) null);
    }

    public static String executePost(int i, String str, com.ss.android.common.a.a_.a aVar, com.ss.android.common.a.d[] dVarArr) throws Exception {
        return executePost(0, i, str, aVar, dVarArr);
    }

    public static String executePost(int i, String str, com.ss.android.common.a.a_.a aVar) throws Exception {
        return executePost(0, i, str, aVar, (com.ss.android.common.a.d[]) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String executePost(int r7, int r8, java.lang.String r9, byte[] r10, com.ss.android.common.util.NetworkUtils.CompressType r11, java.lang.String r12) throws java.lang.Exception {
        /*
            java.lang.String r3 = filterUrl(r9)
            r9 = 0
            if (r3 != 0) goto L8
            return r9
        L8:
            r0 = 0
            if (r10 != 0) goto Ld
            byte[] r10 = new byte[r0]
        Ld:
            int r1 = r10.length
            com.ss.android.common.util.NetworkUtils$CompressType r2 = com.ss.android.common.util.NetworkUtils.CompressType.GZIP
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 != r11) goto L4d
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream
            r11.<init>(r4)
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r11)
            r0.write(r10)     // Catch: java.lang.Throwable -> L2d
            r0.close()
            byte[] r10 = r11.toByteArray()
            java.lang.String r11 = "gzip"
        L2a:
            r4 = r10
            r5 = r11
            goto L81
        L2d:
            r7 = move-exception
            java.lang.String r8 = "NetworkUtils"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r10.<init>()     // Catch: java.lang.Throwable -> L48
            java.lang.String r11 = "compress with gzip exception: "
            r10.append(r11)     // Catch: java.lang.Throwable -> L48
            r10.append(r7)     // Catch: java.lang.Throwable -> L48
            java.lang.String r7 = r10.toString()     // Catch: java.lang.Throwable -> L48
            com.bytedance.common.utility.Logger.w(r8, r7)     // Catch: java.lang.Throwable -> L48
            r0.close()
            return r9
        L48:
            r7 = move-exception
            r0.close()
            throw r7
        L4d:
            com.ss.android.common.util.NetworkUtils$CompressType r2 = com.ss.android.common.util.NetworkUtils.CompressType.DEFLATER
            if (r2 != r11) goto L7f
            r11 = 128(0x80, float:1.794E-43)
            if (r1 <= r11) goto L7f
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream
            r11.<init>(r4)
            java.util.zip.Deflater r1 = new java.util.zip.Deflater
            r1.<init>()
            r1.setInput(r10)
            r1.finish()
            byte[] r10 = new byte[r4]
        L67:
            boolean r2 = r1.finished()
            if (r2 != 0) goto L75
            int r2 = r1.deflate(r10)
            r11.write(r10, r0, r2)
            goto L67
        L75:
            r1.end()
            byte[] r10 = r11.toByteArray()
            java.lang.String r11 = "deflate"
            goto L2a
        L7f:
            r5 = r9
            r4 = r10
        L81:
            com.ss.android.common.a.b r0 = com.ss.android.common.a.a_.a()
            if (r0 == 0) goto L8f
            r1 = r7
            r2 = r8
            r6 = r12
            java.lang.String r7 = r0.a(r1, r2, r3, r4, r5, r6)
            return r7
        L8f:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.util.NetworkUtils.executePost(int, int, java.lang.String, byte[], com.ss.android.common.util.NetworkUtils$CompressType, java.lang.String):java.lang.String");
    }

    public static String response2String(boolean z, boolean z2, int i, InputStream inputStream, String str) throws IOException {
        if (i <= 0) {
            i = 5242880;
        }
        if (i < 1048576) {
            i = DownloadExpSwitchCode.BUGFIX_ONLY_WIFI;
        }
        if (inputStream == null) {
            return null;
        }
        if (str == null) {
            str = "UTF-8";
        }
        if (z) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } catch (Throwable th) {
                safeClose(inputStream);
                throw th;
            }
        }
        byte[] bArr = new byte[8192];
        int i2 = 0;
        while (true) {
            try {
                try {
                    if (i2 + 4096 > bArr.length) {
                        byte[] bArr2 = new byte[bArr.length * 2];
                        System.arraycopy(bArr, 0, bArr2, 0, i2);
                        bArr = bArr2;
                    }
                    int read = inputStream.read(bArr, i2, 4096);
                    if (read <= 0) {
                        break;
                    }
                    i2 += read;
                    if (i > 0 && i2 > i) {
                        Logger.w(TAG, "entity length did exceed given maxLength");
                        safeClose(inputStream);
                        return null;
                    }
                } catch (EOFException e2) {
                    if (!z || i2 <= 0) {
                        throw e2;
                    }
                    Logger.w(TAG, "ungzip got exception " + e2);
                }
            } catch (IOException e3) {
                String message = e3.getMessage();
                if (!z || i2 <= 0 || (!"CRC mismatch".equals(message) && !"Size mismatch".equals(message))) {
                    throw e3;
                }
                Logger.w(TAG, "ungzip got exception " + e3);
            }
        }
        if (i2 <= 0) {
            safeClose(inputStream);
            return null;
        }
        if (z2) {
            String decodeSSBinary = decodeSSBinary(bArr, i2, str);
            safeClose(inputStream);
            return decodeSSBinary;
        }
        String str2 = new String(bArr, 0, i2, str);
        safeClose(inputStream);
        return str2;
    }

    private static String decodeSSBinary(byte[] bArr, int i, String str) throws IOException {
        if (bArr == null || i <= 0) {
            return null;
        }
        byte[] bArr2 = {-99, -114, Byte.MAX_VALUE, 90};
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2 % 4]);
        }
        return new String(bArr, 0, i, str);
    }

    public static String getNetworkOperatorCode(Context context) {
        try {
            return ((TelephonyManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")).getNetworkOperator();
        } catch (Exception unused) {
            return "unkown";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum CompressType {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        final int nativeInt;

        public static CompressType valueOf(String str) {
            return (CompressType) ZeusTransformUtils.preCheckCast(Enum.valueOf(CompressType.class, str), CompressType.class, "com.byted.broadcast.lite");
        }

        CompressType(int i) {
            this.nativeInt = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum NetworkType {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);

        final int nativeInt;

        public static NetworkType valueOf(String str) {
            return (NetworkType) ZeusTransformUtils.preCheckCast(Enum.valueOf(NetworkType.class, str), NetworkType.class, "com.byted.broadcast.lite");
        }

        NetworkType(int i) {
            this.nativeInt = i;
        }

        public int getValue() {
            return this.nativeInt;
        }
    }
}
