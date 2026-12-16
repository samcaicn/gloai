package com.tencent.liteav.base.http;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.Authenticator;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PasswordAuthentication;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLException;

@JNINamespace("liteav")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class HttpClientAndroid {
    private static final int ERROR_CODE_INVALID_REQUEST = 0;
    private static final String HTTPS_PREFIX = "https://";
    private static final String HTTP_PREFIX = "http://";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_POST = "POST";
    private static final int READ_STREAM_SIZE = 1388;
    private static final int REDIRECT_REQUEST_MAX = 1;
    private static final String TAG = "HttpClientAndroid";
    private HttpURLConnection mConnection;
    private b mHttpConfig;
    private final Handler mHttpHandler;
    private String mLastRequestURL;
    private long mNativeHttpClientAndroidJni;
    private final ConcurrentHashMap<Long, d> mRunningRequestMap = new ConcurrentHashMap<>();
    private final Object mLocker = new Object();
    private volatile c mInternalState = c.NONE;
    private long mTotalReadBytes = 0;
    private long mStartReadTime = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a extends Authenticator {
        public String a;
        public String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.net.Authenticator
        public final PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(this.a, this.b.toCharArray());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class b {
        public int a;
        public int b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public String g;
        public String h;
        public String i;

        public b(int i, int i2, int i3, boolean z, int i4, int i5, String str, String str2, String str3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = z;
            this.e = i4;
            this.f = i5;
            this.g = str;
            this.h = str2;
            this.i = str3;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum c {
        NONE,
        RUNNING_REPEAT,
        RUNNING_ONCE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class d {
        public long a;
        public String b;
        public String c;
        public byte[] d;
        public Map<String, String> e;

        public d(String str, String str2, byte[] bArr, Map<String, String> map) {
            this.b = str;
            this.c = str2;
            this.d = bArr;
            this.e = map;
        }

        public final boolean a() {
            if (TextUtils.isEmpty(this.b)) {
                return false;
            }
            return this.b.startsWith(HttpClientAndroid.HTTP_PREFIX) || this.b.startsWith(HttpClientAndroid.HTTPS_PREFIX);
        }

        public final boolean b() {
            byte[] bArr = this.d;
            return bArr != null && bArr.length > 0;
        }

        public final boolean c() {
            return HttpClientAndroid.METHOD_POST.equals(d());
        }

        public final String d() {
            return TextUtils.isEmpty(this.c) ? "" : HttpClientAndroid.METHOD_POST.equalsIgnoreCase(this.c) ? HttpClientAndroid.METHOD_POST : HttpClientAndroid.METHOD_GET.equalsIgnoreCase(this.c) ? HttpClientAndroid.METHOD_GET : "";
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Request{requestId=");
            sb.append(this.a);
            sb.append(", url='");
            sb.append(this.b);
            sb.append('\'');
            sb.append(", method='");
            sb.append(this.c);
            sb.append('\'');
            sb.append(", body.size=");
            sb.append(b() ? this.d.length : 0);
            sb.append(", headers=");
            sb.append(this.e);
            sb.append('}');
            return sb.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class e {
        public ByteBuffer c;
        public g a = g.kUnknownError;
        public String b = "";
        public int d = 0;
        public String e = "";
        public Map<String, String> f = null;
        public int g = 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum f {
        CONNECTED(0),
        DISCONNECTED(1),
        FINISHED(2);

        public int nativeValue;

        f(int i) {
            this.nativeValue = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum g {
        kHTTP200OK(200),
        kHTTP204NoContent(204),
        kHTTP206PartialContent(206),
        kHTTP301MovedPermanently(301),
        kHTTP302Found(302),
        kHTTP303SeeOther(303),
        kHTTP304NotModified(304),
        kHTTP307TemporaryRedirect(307),
        kHTTP308PermanentRedirect(308),
        kHTTP403Forbidden(403),
        kHTTP404NotFound(404),
        kHTTP405MethodNotAllowed(405),
        kHTTP503ServiceUnavailable(503),
        kSystemFileOpenFailed(1001),
        kSystemFileWriteFailed(1002),
        kSystemUnknownHost(1003),
        kSystemConnectHostFailed(1004),
        kSystemCreateSocketFailed(1005),
        kSystemNetworkDisabled(1006),
        kSystemConnectTimeout(1007),
        kSystemConnectRefused(1008),
        kSystemProtocolError(1009),
        kSystemSSLError(DownloadErrorCode.ERROR_FILE_EXIST_SAME_SAVEPATH),
        kUnknownError(1999);

        public final int nativeValue;

        g(int i) {
            this.nativeValue = i;
        }
    }

    @CalledByNative
    public HttpClientAndroid(int i, int i2, int i3, boolean z, int i4, int i5, String str, String str2, String str3, long j) {
        this.mHttpConfig = new b(i, i2, i3, z, i4, i5, str, str2, str3);
        this.mNativeHttpClientAndroidJni = j;
        HandlerThread handlerThread = new HandlerThread("HttpClient_" + hashCode());
        handlerThread.start();
        LiteavLog.i(TAG, "Create http client(" + hashCode() + "). [ThreadName:" + handlerThread.getName() + "][ThreadId:" + handlerThread.getId() + "]");
        this.mHttpHandler = new Handler(handlerThread.getLooper());
    }

    private boolean checkNativeValid() {
        boolean z;
        synchronized (this.mLocker) {
            z = this.mNativeHttpClientAndroidJni != -1;
        }
        return z;
    }

    private boolean checkRequestValid(long j) {
        return this.mRunningRequestMap.containsKey(Long.valueOf(j));
    }

    private void closeConnectionSafely(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private HttpURLConnection createConnection(d dVar) {
        Proxy proxy;
        HttpURLConnection httpURLConnection;
        if (!TextUtils.isEmpty(this.mHttpConfig.g) || this.mHttpConfig.f <= 0) {
            proxy = null;
        } else {
            Proxy.Type type = Proxy.Type.SOCKS;
            b bVar = this.mHttpConfig;
            proxy = new Proxy(type, new InetSocketAddress(bVar.g, bVar.f));
            b bVar2 = this.mHttpConfig;
            Authenticator.setDefault(new a(bVar2.h, bVar2.i));
        }
        URL url = new URL(dVar.b.replace(" ", "%20"));
        if (proxy != null) {
            httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        }
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setConnectTimeout(this.mHttpConfig.a);
        httpURLConnection.setReadTimeout(this.mHttpConfig.b);
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnection.setRequestMethod(dVar.d());
        if (dVar.c()) {
            httpURLConnection.setDoOutput(true);
        }
        if (this.mHttpConfig.d) {
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        }
        Map<String, String> map = dVar.e;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : dVar.e.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return httpURLConnection;
    }

    private void doCleanById(long j, boolean z) {
        this.mRunningRequestMap.remove(Long.valueOf(j));
        if (this.mRunningRequestMap.size() == 0) {
            synchronized (this.mLocker) {
                this.mInternalState = c.NONE;
            }
        }
        if (z) {
            closeConnectionSafely(this.mConnection);
            this.mConnection = null;
        }
    }

    private void doOnCallback(f fVar, long j, e eVar) {
        synchronized (this.mLocker) {
            if (checkNativeValid() && checkRequestValid(j) && eVar != null) {
                nativeOnCallback(this.mNativeHttpClientAndroidJni, c.RUNNING_REPEAT == this.mInternalState, fVar.nativeValue, j, eVar.a.nativeValue, eVar.b, eVar.g, eVar.c, eVar.e, eVar.f, eVar.d);
            }
        }
    }

    private void doReadData(long j, e eVar) {
        boolean z;
        long elapsedRealtime;
        int read;
        if (!checkRequestValid(j)) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Invalid request id. id:" + j);
            return;
        }
        try {
            InputStream inputStream = this.mConnection.getInputStream();
            synchronized (this.mLocker) {
                z = this.mInternalState == c.RUNNING_ONCE;
            }
            long j2 = 0;
            if (z) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[READ_STREAM_SIZE];
                do {
                    try {
                        read = inputStream.read(bArr);
                        if (read > 0) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                        eVar.a = getStatusCode(e2);
                        eVar.b = e2.toString();
                        doOnCallback(f.DISCONNECTED, j, eVar);
                        doCleanById(j, true);
                        return;
                    }
                } while (read > 0 && checkRequestValid(j));
                int size = byteArrayOutputStream.size();
                if (size > 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size);
                    eVar.c = allocateDirect;
                    allocateDirect.put(byteArrayOutputStream.toByteArray(), 0, size);
                    eVar.d = size;
                }
                elapsedRealtime = 0;
            } else {
                byte[] bArr2 = new byte[READ_STREAM_SIZE];
                try {
                    int read2 = inputStream.read(bArr2);
                    this.mTotalReadBytes += read2;
                    elapsedRealtime = SystemClock.elapsedRealtime();
                    if (read2 > 0) {
                        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(read2);
                        eVar.c = allocateDirect2;
                        allocateDirect2.put(bArr2, 0, read2);
                        eVar.d = read2;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                    eVar.a = getStatusCode(e3);
                    eVar.b = e3.toString();
                    doOnCallback(f.DISCONNECTED, j, eVar);
                    doCleanById(j, true);
                    return;
                }
            }
            if (eVar.d == 0 && !z) {
                LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Rsp size is 0.");
                doOnCallback(f.FINISHED, j, eVar);
                doCleanById(j, true);
                return;
            }
            if (z) {
                doOnCallback(f.FINISHED, j, eVar);
                doCleanById(j, !this.mHttpConfig.d);
                return;
            }
            doOnCallback(f.CONNECTED, j, eVar);
            int i = this.mHttpConfig.e;
            if (i > 0) {
                long j3 = this.mStartReadTime;
                long j4 = elapsedRealtime - j3 == 0 ? 1L : elapsedRealtime - j3;
                long j5 = this.mTotalReadBytes;
                if (j5 / j4 > i / 1000) {
                    j2 = ((j5 * 1000) / i) - j4;
                }
            }
            this.mHttpHandler.postDelayed(com.tencent.liteav.base.http.d.a(this, eVar, j), j2);
        } catch (Exception e4) {
            e4.printStackTrace();
            LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Fail to get InputStream.");
            eVar.a = getStatusCode(e4);
            eVar.b = e4.toString();
            doOnCallback(f.DISCONNECTED, j, eVar);
            doCleanById(j, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRequest(d dVar) {
        e eVar = null;
        for (int i = 0; i < 2; i++) {
            eVar = internalRequest(dVar);
            if (eVar == null) {
                return;
            }
            g gVar = eVar.a;
            if (gVar != g.kHTTP301MovedPermanently && gVar != g.kHTTP302Found) {
                break;
            }
            dVar.b = this.mConnection.getHeaderField("Location");
        }
        this.mTotalReadBytes = 0L;
        this.mStartReadTime = SystemClock.elapsedRealtime();
        doReadData(dVar.a, eVar);
    }

    @CalledByNative
    public static HashMap getJavaHashMap(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            if (strArr.length != strArr2.length) {
                LiteavLog.w(TAG, "Invalid parameter, keys and values do not match.");
                return new HashMap();
            }
            HashMap hashMap = new HashMap();
            for (int i = 0; i < strArr.length; i++) {
                hashMap.put(strArr[i], strArr2[i]);
            }
            return hashMap;
        }
        return new HashMap();
    }

    @CalledByNative
    public static String[] getMapKeys(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        Set<String> keySet = map.keySet();
        return (String[]) keySet.toArray(new String[keySet.size()]);
    }

    @CalledByNative
    public static String[] getMapValue(Map<String, String> map, String[] strArr) {
        if (map == null || map.isEmpty() || strArr == null || strArr.length == 0) {
            return new String[0];
        }
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            strArr2[i] = map.get(strArr[i]);
        }
        return strArr2;
    }

    private Map<String, String> getResponseHeaders(Map<String, List<String>> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                hashMap.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        return hashMap;
    }

    private g getStatusCode(int i) {
        g gVar = g.kUnknownError;
        if (i == 200) {
            return g.kHTTP200OK;
        }
        if (i == 204) {
            return g.kHTTP204NoContent;
        }
        if (i == 206) {
            return g.kHTTP206PartialContent;
        }
        if (i == 301) {
            return g.kHTTP301MovedPermanently;
        }
        if (i == 302) {
            return g.kHTTP302Found;
        }
        if (i == 303) {
            return g.kHTTP303SeeOther;
        }
        if (i == 304) {
            return g.kHTTP304NotModified;
        }
        if (i == 307) {
            return g.kHTTP307TemporaryRedirect;
        }
        if (i == 308) {
            return g.kHTTP308PermanentRedirect;
        }
        if (i == 403) {
            return g.kHTTP403Forbidden;
        }
        if (i == 404) {
            return g.kHTTP404NotFound;
        }
        if (i == 405) {
            return g.kHTTP405MethodNotAllowed;
        }
        if (i == 503) {
            return g.kHTTP503ServiceUnavailable;
        }
        Log.w(TAG, "(" + hashCode() + ")Failed to convert status code：", Integer.valueOf(i));
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0133 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.tencent.liteav.base.http.HttpClientAndroid.e internalRequest(com.tencent.liteav.base.http.HttpClientAndroid.d r8) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.base.http.HttpClientAndroid.internalRequest(com.tencent.liteav.base.http.HttpClientAndroid$d):com.tencent.liteav.base.http.HttpClientAndroid$e");
    }

    public static /* synthetic */ void lambda$cancelAll$1(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
        LiteavLog.i(TAG, "(" + httpClientAndroid.hashCode() + ")Cancel all finish.");
    }

    public static /* synthetic */ void lambda$destroy$2(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
            httpClientAndroid.mHttpHandler.getLooper().quitSafely();
        } else {
            httpClientAndroid.mHttpHandler.getLooper().quit();
        }
        LiteavLog.i(TAG, "(" + httpClientAndroid.hashCode() + ")Quit looper finish.");
    }

    public static /* synthetic */ void lambda$doReadData$3(HttpClientAndroid httpClientAndroid, e eVar, long j) {
        e eVar2 = new e();
        eVar2.a = eVar.a;
        httpClientAndroid.doReadData(j, eVar2);
    }

    private static native void nativeOnCallback(long j, boolean z, int i, long j2, int i2, String str, int i3, ByteBuffer byteBuffer, String str2, Map map, int i4);

    private String parseHostAddress(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Parse host error. host:" + str);
            return "";
        }
    }

    @CalledByNative
    public void cancel(long j) {
        synchronized (this.mLocker) {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Cancel request failed. Invalid native handle.");
                return;
            }
            if (this.mRunningRequestMap.size() == 0) {
                return;
            }
            LiteavLog.i(TAG, "(" + hashCode() + ")Cancel request. request:" + this.mRunningRequestMap.remove(Long.valueOf(j)));
            if (this.mRunningRequestMap.size() == 0) {
                this.mInternalState = c.NONE;
            }
        }
    }

    @CalledByNative
    public void cancelAll() {
        synchronized (this.mLocker) {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Cancel all request failed. Invalid native handle.");
                return;
            }
            c cVar = this.mInternalState;
            c cVar2 = c.NONE;
            if (cVar == cVar2) {
                return;
            }
            this.mInternalState = cVar2;
            LiteavLog.i(TAG, "(" + hashCode() + ")Cancel all. size:" + this.mRunningRequestMap.size());
            this.mRunningRequestMap.clear();
            this.mHttpHandler.post(com.tencent.liteav.base.http.b.a(this));
        }
    }

    @CalledByNative
    @SuppressLint({"NewApi"})
    public void destroy() {
        synchronized (this.mLocker) {
            this.mRunningRequestMap.clear();
            this.mNativeHttpClientAndroidJni = -1L;
            LiteavLog.i(TAG, "(" + hashCode() + ")Destroy http client.");
            this.mHttpHandler.post(com.tencent.liteav.base.http.c.a(this));
        }
    }

    @CalledByNative
    public long send(long j, String str, String str2, byte[] bArr, Map<String, String> map, boolean z) {
        if (!checkNativeValid()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid native handle.");
            return 0L;
        }
        d dVar = new d(str, str2, bArr, map);
        if (!dVar.a()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid request url(" + dVar.b + ").");
            return 0L;
        }
        boolean z2 = true;
        if (!(!TextUtils.isEmpty(dVar.d()))) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Request method(" + dVar.c + ") is not supported.");
            return 0L;
        }
        synchronized (this.mLocker) {
            if (this.mInternalState == c.NONE) {
                this.mInternalState = z ? c.RUNNING_REPEAT : c.RUNNING_ONCE;
            } else if (this.mInternalState != c.RUNNING_ONCE) {
                z2 = false;
            }
            if (z2) {
                dVar.a = j;
                this.mRunningRequestMap.put(Long.valueOf(j), dVar);
                this.mHttpHandler.post(com.tencent.liteav.base.http.a.a(this, dVar));
                return dVar.a;
            }
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid state:" + this.mInternalState);
            return 0L;
        }
    }

    @CalledByNative
    public void updateConfig(final int i, final int i2, final int i3, final boolean z, final int i4, final int i5, final String str, final String str2, final String str3, long j) {
        this.mHttpHandler.post(new Runnable() { // from class: com.tencent.liteav.base.http.HttpClientAndroid.1
            @Override // java.lang.Runnable
            public final void run() {
                HttpClientAndroid.this.mHttpConfig = new b(i, i2, i3, z, i4, i5, str, str2, str3);
                if (i4 > 0) {
                    HttpClientAndroid.this.mTotalReadBytes = 0L;
                    HttpClientAndroid.this.mStartReadTime = SystemClock.elapsedRealtime();
                }
            }
        });
    }

    private g getStatusCode(Exception exc) {
        g gVar = g.kUnknownError;
        if (exc instanceof FileNotFoundException) {
            return g.kSystemFileOpenFailed;
        }
        if (exc instanceof EOFException) {
            return g.kSystemFileWriteFailed;
        }
        if (exc instanceof UnknownHostException) {
            return g.kSystemUnknownHost;
        }
        if (exc instanceof NoRouteToHostException) {
            return g.kSystemConnectHostFailed;
        }
        if (!(exc instanceof SocketException) && !(exc instanceof MalformedURLException)) {
            if (exc instanceof SocketTimeoutException) {
                return g.kSystemConnectTimeout;
            }
            if (exc instanceof ConnectException) {
                return g.kSystemConnectRefused;
            }
            if (exc instanceof ProtocolException) {
                return g.kSystemProtocolError;
            }
            if (exc instanceof SSLException) {
                return g.kSystemSSLError;
            }
            Log.w(TAG, "(" + hashCode() + ")Failed to convert status code, exception：", exc.toString());
            return gVar;
        }
        return g.kSystemCreateSocketFailed;
    }
}
