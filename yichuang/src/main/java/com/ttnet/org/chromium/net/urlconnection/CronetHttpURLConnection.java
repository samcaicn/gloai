package com.ttnet.org.chromium.net.urlconnection;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.Logger;
import com.ttnet.org.chromium.base.Reflect;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.CronetException;
import com.ttnet.org.chromium.net.ExperimentalUrlRequest;
import com.ttnet.org.chromium.net.NetworkException;
import com.ttnet.org.chromium.net.RequestFinishedInfo;
import com.ttnet.org.chromium.net.UrlRequest;
import com.ttnet.org.chromium.net.UrlResponseInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.CookieHandler;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CronetHttpURLConnection extends HttpURLConnection {
    private static final String CONTENT_LENGTH = "Content-Length";
    public static final String SS_COOKIE = "X-SS-Cookie";
    private static final String TAG = "CronetHttpURLConnection";
    private CookieHandler mCookieHandler;
    private final CronetEngine mCronetEngine;
    private IOException mException;
    private boolean mHasResponseHeadersOrCompleted;
    private CronetInputStream mInputStream;
    private int mInputStreamBufferSize;
    private final MessageLoop mMessageLoop;
    private boolean mOnRedirectCalled;
    private CronetOutputStream mOutputStream;
    private UrlRequest mRequest;
    private RequestFinishedInfo mRequestFinishedInfo;
    private int mRequestFlag;
    private final List<Pair<String, String>> mRequestHeaders;
    private volatile String mRequestLog;
    private CountDownLatch mRequestLogCountDownLatch;
    private int mRequestPriority;
    private int mRequestTimeout;
    private List<Map.Entry<String, String>> mResponseHeadersList;
    private Map<String, List<String>> mResponseHeadersMap;
    private UrlResponseInfo mResponseInfo;
    private int mSocketConnectTimeout;
    private int mSocketReadTimeout;
    private int mSocketWriteTimeout;
    private long mThrottleNetSpeed;
    private int mTrafficStatsTag;
    private boolean mTrafficStatsTagSet;
    private int mTrafficStatsUid;
    private boolean mTrafficStatsUidSet;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class CronetUrlRequestCallback extends UrlRequest.Callback {
        public CronetUrlRequestCallback() {
        }

        private void setRequestEnd() {
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            cronetHttpURLConnection.mRequestLog = cronetHttpURLConnection.mRequest.getRequestLog();
            try {
                if (CronetHttpURLConnection.this.mException != null) {
                    String str = null;
                    if (CronetHttpURLConnection.this.mRequestFinishedInfo != null && CronetHttpURLConnection.this.mRequestFinishedInfo.getMetrics() != null && CronetHttpURLConnection.this.mRequestFinishedInfo.getMetrics().getPeerAddr() != null) {
                        str = CronetHttpURLConnection.this.mRequestFinishedInfo.getMetrics().getPeerAddr() + ":" + CronetHttpURLConnection.this.mRequestFinishedInfo.getMetrics().getPeerPort();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        String message = CronetHttpURLConnection.this.mException.getMessage();
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append("|");
                        if (message == null) {
                            message = "null";
                        }
                        sb.append(message);
                        Reflect.on(CronetHttpURLConnection.this.mException).set("detailMessage", sb.toString());
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            CronetHttpURLConnection.this.mHasResponseHeadersOrCompleted = true;
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        private void setResponseDataCompleted(IOException iOException, boolean z) {
            CronetHttpURLConnection.this.mException = iOException;
            if (CronetHttpURLConnection.this.mInputStream != null) {
                CronetHttpURLConnection.this.mInputStream.setResponseDataCompleted(iOException);
            }
            if (CronetHttpURLConnection.this.mOutputStream != null) {
                CronetHttpURLConnection.this.mOutputStream.setRequestCompleted(iOException);
            }
            CronetHttpURLConnection.this.mHasResponseHeadersOrCompleted = true;
            if (z) {
                return;
            }
            setRequestEnd();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onCanceled loop quit url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            if (CronetHttpURLConnection.this.mException == null) {
                CronetHttpURLConnection.this.mException = new TTRequestCanceledException("request canceled, ErrorCode=11, InternalErrorCode=-999");
            }
            setResponseDataCompleted(CronetHttpURLConnection.this.mException, false);
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            if (cronetException == null) {
                throw new IllegalStateException("Exception cannot be null in onFailed.");
            }
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
            cronetHttpURLConnection.mException = cronetHttpURLConnection.tryConvertCronetException(cronetException);
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onFailed url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            setResponseDataCompleted(cronetException, true);
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onMetricsCollected(UrlRequest urlRequest, RequestFinishedInfo requestFinishedInfo) {
            CronetHttpURLConnection.this.mRequestFinishedInfo = requestFinishedInfo;
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onMetricsCollected loop quit url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            setRequestEnd();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onReadCompleted loop quit url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            CronetHttpURLConnection.this.mOnRedirectCalled = true;
            try {
                URL url = new URL(str);
                boolean equals = url.getHost().equals(((HttpURLConnection) CronetHttpURLConnection.this).url.getHost());
                if (((HttpURLConnection) CronetHttpURLConnection.this).instanceFollowRedirects) {
                    ((HttpURLConnection) CronetHttpURLConnection.this).url = url;
                }
                if (((HttpURLConnection) CronetHttpURLConnection.this).instanceFollowRedirects) {
                    if (CronetHttpURLConnection.this.mRequest != null) {
                        if (!equals) {
                            CronetHttpURLConnection.this.mRequest.RemoveRequestCookieHeader();
                            URL url2 = new URL(str);
                            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
                            Map GetCookieMap = cronetHttpURLConnection.GetCookieMap(cronetHttpURLConnection.uri(url2));
                            if (GetCookieMap != null && !GetCookieMap.isEmpty()) {
                                Iterator it = GetCookieMap.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                                    CronetHttpURLConnection.this.mRequest.AddRequestCookieHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                                }
                            }
                        }
                        CronetHttpURLConnection.this.mRequest.followRedirect();
                        return;
                    }
                    return;
                }
            } catch (MalformedURLException unused) {
            }
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            if (CronetHttpURLConnection.this.mRequest != null) {
                setResponseDataCompleted(null, false);
            }
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onRedirectReceived loop quit url = " + CronetHttpURLConnection.this.getURL().toString());
            }
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onRequestLogCollected(String str, RequestFinishedInfo requestFinishedInfo) {
            CronetHttpURLConnection.this.mRequestLog = str;
            CronetHttpURLConnection.this.mRequestFinishedInfo = requestFinishedInfo;
            CronetHttpURLConnection.this.mRequestLogCountDownLatch.countDown();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            URI uri;
            CookieHandler cookieHandler;
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            CronetHttpURLConnection.this.mHasResponseHeadersOrCompleted = true;
            try {
                if (CronetHttpURLConnection.this.mResponseInfo != null) {
                    Map<String, List<String>> allHeaders = CronetHttpURLConnection.this.getAllHeaders();
                    if (CronetHttpURLConnection.this.mCookieHandler == null) {
                        CronetHttpURLConnection.this.mCookieHandler = CookieHandler.getDefault();
                    }
                    if (CronetHttpURLConnection.this.mCookieHandler != null) {
                        if (TextUtils.isEmpty(str)) {
                            cookieHandler = CronetHttpURLConnection.this.mCookieHandler;
                            CronetHttpURLConnection cronetHttpURLConnection = CronetHttpURLConnection.this;
                            uri = cronetHttpURLConnection.uri(cronetHttpURLConnection.getURL());
                        } else {
                            URL url = new URL(str);
                            CookieHandler cookieHandler2 = CronetHttpURLConnection.this.mCookieHandler;
                            uri = CronetHttpURLConnection.this.uri(url);
                            cookieHandler = cookieHandler2;
                        }
                        cookieHandler.put(uri, allHeaders);
                    }
                }
            } catch (Exception e2) {
                if (Logger.debug()) {
                    Logger.d(CronetHttpURLConnection.TAG, "Saving cookies failed for " + CronetHttpURLConnection.this.getURL().toString() + " e = " + e2.getMessage());
                }
            }
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onResponseStarted loop quit url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            CronetHttpURLConnection.this.mMessageLoop.quit();
        }

        @Override // com.ttnet.org.chromium.net.UrlRequest.Callback
        public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            CronetHttpURLConnection.this.mResponseInfo = urlResponseInfo;
            if (Logger.debug()) {
                Logger.d(CronetHttpURLConnection.TAG, "onSucceeded url = " + CronetHttpURLConnection.this.getURL().toString());
            }
            setResponseDataCompleted(null, true);
        }
    }

    public CronetHttpURLConnection(URL url, CronetEngine cronetEngine) {
        super(url);
        this.mCronetEngine = cronetEngine;
        this.mMessageLoop = new MessageLoop();
        this.mInputStream = new CronetInputStream(this);
        this.mRequestHeaders = new ArrayList();
        this.mCookieHandler = CookieHandler.getDefault();
        this.mRequestLogCountDownLatch = new CountDownLatch(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> GetCookieMap(URI uri) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        List<Pair<String, String>> list = this.mRequestHeaders;
        if (list != null) {
            Iterator<Pair<String, String>> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
                List list2 = (List) ZeusTransformUtils.preCheckCast(hashMap2.get(str), List.class, "com.byted.broadcast.lite");
                if (list2 == null) {
                    list2 = new LinkedList();
                }
                list2.add(str2);
                hashMap2.put(str, list2);
            }
        }
        Map<String, List<String>> map = null;
        try {
            if (this.mCookieHandler == null) {
                this.mCookieHandler = CookieHandler.getDefault();
            }
            CookieHandler cookieHandler = this.mCookieHandler;
            if (cookieHandler != null) {
                map = cookieHandler.get(uri, hashMap2);
            }
        } catch (Exception e2) {
            if (Logger.debug()) {
                Logger.d(TAG, "Loading cookies failed for " + getURL().toString() + " e = " + e2.getMessage());
            }
        }
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, List<String>>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                if (SS_COOKIE.equalsIgnoreCase(str3) || "Cookie".equalsIgnoreCase(str3) || "Cookie2".equalsIgnoreCase(str3)) {
                    if (!((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).isEmpty()) {
                        int i = 0;
                        Iterator it3 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).iterator();
                        while (it3.hasNext()) {
                            String str4 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite");
                            if (i > 0) {
                                sb.append("; ");
                            }
                            sb.append(str4);
                            i++;
                        }
                        hashMap.put(str3, sb.toString());
                    }
                }
            }
        }
        return hashMap;
    }

    private void checkHasResponseHeaders() throws IOException {
        if (!this.mHasResponseHeadersOrCompleted) {
            throw new IllegalStateException("No response.");
        }
        IOException iOException = this.mException;
        if (iOException != null) {
            throw iOException;
        }
        Objects.requireNonNull(this.mResponseInfo, "Response info is null when there is no exception.");
    }

    private void cronet_loop(int i) throws IOException {
        try {
            this.mMessageLoop.loop(i);
        } catch (SocketTimeoutException unused) {
            UrlRequest urlRequest = this.mRequest;
            if (urlRequest != null) {
                urlRequest.appTimeout();
                this.mMessageLoop.reset();
                this.mMessageLoop.loop(i / 2);
            }
        } catch (Exception e2) {
            setException(new IOException("Unexpected request usage, caught in CronetHttpURLConnection, caused by " + e2));
            if (this.mRequest == null) {
                return;
            }
            this.mMessageLoop.reset();
            this.mMessageLoop.loop(i / 2);
        }
    }

    private int findRequestProperty(String str) {
        for (int i = 0; i < this.mRequestHeaders.size(); i++) {
            if (((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mRequestHeaders.get(i), Pair.class, "com.byted.broadcast.lite")).first, String.class, "com.byted.broadcast.lite")).equalsIgnoreCase(str)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, List<String>> getAllHeaders() {
        Map<String, List<String>> map = this.mResponseHeadersMap;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<Map.Entry<String, String>> it = getAllHeadersAsList().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            ArrayList arrayList = new ArrayList();
            if (treeMap.containsKey(entry.getKey())) {
                arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(treeMap.get(entry.getKey()), Collection.class, "com.byted.broadcast.lite"));
            }
            arrayList.add((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            treeMap.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), Collections.unmodifiableList(arrayList));
        }
        Map<String, List<String>> unmodifiableMap = Collections.unmodifiableMap(treeMap);
        this.mResponseHeadersMap = unmodifiableMap;
        return unmodifiableMap;
    }

    private List<Map.Entry<String, String>> getAllHeadersAsList() {
        List<Map.Entry<String, String>> list = this.mResponseHeadersList;
        if (list != null) {
            return list;
        }
        this.mResponseHeadersList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = this.mResponseInfo.getAllHeadersAsList().iterator();
        while (it.hasNext()) {
            this.mResponseHeadersList.add(new AbstractMap.SimpleImmutableEntry((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")));
        }
        List<Map.Entry<String, String>> unmodifiableList = Collections.unmodifiableList(this.mResponseHeadersList);
        this.mResponseHeadersList = unmodifiableList;
        return unmodifiableList;
    }

    private Map.Entry<String, String> getHeaderFieldEntry(int i) {
        try {
            getResponse();
            List<Map.Entry<String, String>> allHeadersAsList = getAllHeadersAsList();
            if (i >= allHeadersAsList.size()) {
                return null;
            }
            return (Map.Entry) ZeusTransformUtils.preCheckCast(allHeadersAsList.get(i), Map.Entry.class, "com.byted.broadcast.lite");
        } catch (IOException unused) {
            return null;
        }
    }

    private void getResponse() throws IOException {
        CronetOutputStream cronetOutputStream = this.mOutputStream;
        if (cronetOutputStream != null) {
            cronetOutputStream.checkReceivedEnoughContent();
            if (isChunkedUpload()) {
                this.mOutputStream.close();
            }
        }
        if (!this.mHasResponseHeadersOrCompleted) {
            startRequest();
            if (Logger.debug()) {
                Logger.d(TAG, "getResponse loop url = " + getURL().toString());
            }
            cronet_loop(getConnectTimeout() + getReadTimeout());
            this.mHasResponseHeadersOrCompleted = true;
        }
        checkHasResponseHeaders();
    }

    private long getStreamingModeContentLength() {
        long j = ((HttpURLConnection) this).fixedContentLength;
        try {
            long j2 = getClass().getField("fixedContentLengthLong").getLong(this);
            return j2 != -1 ? j2 : j;
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return j;
        }
    }

    private boolean isChunkedUpload() {
        return ((HttpURLConnection) this).chunkLength > 0;
    }

    private final void setRequestPropertyInternal(String str, String str2, boolean z) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot modify request property after connection is made.");
        }
        int findRequestProperty = findRequestProperty(str);
        if (findRequestProperty >= 0) {
            if (!z) {
                throw new UnsupportedOperationException("Cannot add multiple headers of the same key, " + str + ". crbug.com/432719.");
            }
            this.mRequestHeaders.remove(findRequestProperty);
        }
        this.mRequestHeaders.add(Pair.create(str, str2));
    }

    private void startRequest() throws IOException {
        if (((HttpURLConnection) this).connected) {
            return;
        }
        if (Logger.debug()) {
            Logger.d(TAG, "start request url = " + getURL().toString());
        }
        ExperimentalUrlRequest.Builder builder = (ExperimentalUrlRequest.Builder) ZeusTransformUtils.preCheckCast(this.mCronetEngine.newUrlRequestBuilder(getURL().toString(), new CronetUrlRequestCallback(), this.mMessageLoop), ExperimentalUrlRequest.Builder.class, "com.byted.broadcast.lite");
        if (((HttpURLConnection) this).doOutput) {
            if (((HttpURLConnection) this).method.equals("GET")) {
                ((HttpURLConnection) this).method = "POST";
            }
            CronetOutputStream cronetOutputStream = this.mOutputStream;
            if (cronetOutputStream != null) {
                builder.setUploadDataProvider(cronetOutputStream.getUploadDataProvider(), (Executor) this.mMessageLoop);
                if (getRequestProperty("Content-Length") == null && !isChunkedUpload()) {
                    addRequestProperty("Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                }
                this.mOutputStream.setConnected();
            } else if (getRequestProperty("Content-Length") == null) {
                addRequestProperty("Content-Length", "0");
            }
            if (getRequestProperty(DownloadUtils.CONTENT_TYPE) == null) {
                addRequestProperty(DownloadUtils.CONTENT_TYPE, "application/x-www-form-urlencoded");
            }
        }
        Map<String, String> GetCookieMap = GetCookieMap(uri(getURL()));
        if (GetCookieMap != null && !GetCookieMap.isEmpty()) {
            Iterator<Map.Entry<String, String>> it = GetCookieMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                builder.addHeader((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        Iterator<Pair<String, String>> it2 = this.mRequestHeaders.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it2.next(), Pair.class, "com.byted.broadcast.lite");
            builder.addHeader((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite"));
        }
        if (!getUseCaches()) {
            builder.disableCache();
        }
        builder.setHttpMethod(((HttpURLConnection) this).method);
        if (this.mTrafficStatsTagSet) {
            builder.setTrafficStatsTag(this.mTrafficStatsTag);
        }
        if (this.mTrafficStatsUidSet) {
            builder.setTrafficStatsUid(this.mTrafficStatsUid);
        }
        builder.setPriority(this.mRequestPriority);
        builder.setSocketConnectTimeout(this.mSocketConnectTimeout);
        builder.setSocketReadTimeout(this.mSocketReadTimeout);
        builder.setSocketWriteTimeout(this.mSocketWriteTimeout);
        builder.setRequestTimeout(this.mRequestTimeout);
        ExperimentalUrlRequest build = builder.build();
        this.mRequest = build;
        int i = this.mRequestFlag;
        if (i != 0) {
            build.setRequestFlag(i);
        }
        this.mRequest.start();
        long j = this.mThrottleNetSpeed;
        if (j > 0) {
            this.mRequest.setThrottleNetSpeed(j);
        }
        ((HttpURLConnection) this).connected = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IOException tryConvertCronetException(CronetException cronetException) {
        IOException unknownHostException;
        if (!ZeusTransformUtils.instanceOf(cronetException, NetworkException.class)) {
            return cronetException;
        }
        switch (((NetworkException) ZeusTransformUtils.preCheckCast(cronetException, NetworkException.class, "com.byted.broadcast.lite")).getErrorCode()) {
            case 1:
                unknownHostException = new UnknownHostException(cronetException.getMessage());
                break;
            case 2:
            case 3:
                unknownHostException = new ConnectException(cronetException.getMessage());
                break;
            case 4:
                unknownHostException = new SocketTimeoutException(cronetException.getMessage());
                break;
            case 5:
            case 7:
                unknownHostException = new ConnectException(cronetException.getMessage());
                break;
            case 6:
                unknownHostException = new ConnectTimeoutException(cronetException.getMessage());
                break;
            case 8:
                unknownHostException = new SocketException("reset by peer " + cronetException.getMessage());
                break;
            case 9:
                unknownHostException = new NoRouteToHostException(cronetException.getMessage());
                break;
            default:
                return cronetException;
        }
        return unknownHostException;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        setRequestPropertyInternal(str, str2, false);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        getOutputStream();
        startRequest();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        UrlRequest urlRequest;
        if (!((HttpURLConnection) this).connected || (urlRequest = this.mRequest) == null) {
            return;
        }
        urlRequest.cancel();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        try {
            getResponse();
            if (this.mResponseInfo.getHttpStatusCode() >= 400) {
                return this.mInputStream;
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        Map.Entry<String, String> headerFieldEntry = getHeaderFieldEntry(i);
        if (headerFieldEntry == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(headerFieldEntry.getValue(), String.class, "com.byted.broadcast.lite");
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        try {
            getResponse();
            Map<String, List<String>> allHeaders = getAllHeaders();
            if (!allHeaders.containsKey(str)) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(allHeaders.get(str), List.class, "com.byted.broadcast.lite")).get(r4.size() - 1), String.class, "com.byted.broadcast.lite");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        Map.Entry<String, String> headerFieldEntry = getHeaderFieldEntry(i);
        if (headerFieldEntry == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(headerFieldEntry.getKey(), String.class, "com.byted.broadcast.lite");
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        try {
            getResponse();
            return getAllHeaders();
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        getResponse();
        if (!((HttpURLConnection) this).instanceFollowRedirects && this.mOnRedirectCalled) {
            throw new IOException("Cannot read response body of a redirect.");
        }
        if (this.mResponseInfo.getHttpStatusCode() < 400) {
            return this.mInputStream;
        }
        throw new FileNotFoundException(((HttpURLConnection) this).url.toString());
    }

    public int getInputStreamBufferSize() {
        return this.mInputStreamBufferSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getMoreData(ByteBuffer byteBuffer) throws IOException {
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest == null) {
            return;
        }
        urlRequest.read(byteBuffer);
        cronet_loop(getReadTimeout());
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        if (this.mOutputStream == null && ((HttpURLConnection) this).doOutput) {
            if (((HttpURLConnection) this).connected) {
                throw new ProtocolException("Cannot write to OutputStream after receiving response.");
            }
            if (isChunkedUpload()) {
                this.mOutputStream = new CronetChunkedOutputStream(this, ((HttpURLConnection) this).chunkLength, this.mMessageLoop);
            } else {
                long streamingModeContentLength = getStreamingModeContentLength();
                if (streamingModeContentLength != -1) {
                    CronetFixedModeOutputStream cronetFixedModeOutputStream = new CronetFixedModeOutputStream(this, streamingModeContentLength, this.mMessageLoop);
                    this.mOutputStream = cronetFixedModeOutputStream;
                    if (streamingModeContentLength == 0) {
                        setFixedLengthStreamingMode((int) cronetFixedModeOutputStream.getUploadDataProvider().getLength());
                        if (getRequestProperty("Content-Length") == null) {
                            addRequestProperty("Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                        } else {
                            setRequestProperty("Content-Length", Long.toString(this.mOutputStream.getUploadDataProvider().getLength()));
                        }
                    }
                } else {
                    Log.d(TAG, "Outputstream is being buffered in memory.");
                    String requestProperty = getRequestProperty("Content-Length");
                    if (requestProperty == null) {
                        this.mOutputStream = new CronetBufferedOutputStream(this);
                    } else {
                        this.mOutputStream = new CronetBufferedOutputStream(this, Long.parseLong(requestProperty));
                    }
                }
            }
            startRequest();
        }
        return this.mOutputStream;
    }

    public RequestFinishedInfo getRequestFinishedInfo() {
        if (((HttpURLConnection) this).connected && this.mRequest != null && this.mRequestFinishedInfo == null) {
            try {
                this.mRequestLogCountDownLatch.await(50L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        return this.mRequestFinishedInfo;
    }

    public String getRequestLog() {
        return this.mRequestLog != null ? this.mRequestLog : "";
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot access request headers after connection is set.");
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<Pair<String, String>> it = this.mRequestHeaders.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
            if (treeMap.containsKey(pair.first)) {
                throw new IllegalStateException("Should not have multiple values.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite"));
            treeMap.put((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), Collections.unmodifiableList(arrayList));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        int findRequestProperty = findRequestProperty(str);
        if (findRequestProperty >= 0) {
            return (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(this.mRequestHeaders.get(findRequestProperty), Pair.class, "com.byted.broadcast.lite")).second, String.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        getResponse();
        return this.mResponseInfo.getHttpStatusCode();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        getResponse();
        return this.mResponseInfo.getHttpStatusText();
    }

    public void onUploadTimeout() {
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.appTimeout();
        }
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        super.setConnectTimeout(i);
    }

    public void setException(IOException iOException) {
        CronetInputStream cronetInputStream = this.mInputStream;
        if (cronetInputStream != null) {
            cronetInputStream.setResponseDataCompleted(iOException);
        }
        CronetOutputStream cronetOutputStream = this.mOutputStream;
        if (cronetOutputStream != null) {
            cronetOutputStream.setRequestCompleted(iOException);
        }
        this.mHasResponseHeadersOrCompleted = true;
        this.mException = iOException;
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.cancel();
        }
    }

    public void setInputStreamBufferSize(int i) {
        this.mInputStreamBufferSize = i;
    }

    public void setRequestFlag(int i) {
        this.mRequestFlag = i;
    }

    public void setRequestPriority(int i) {
        this.mRequestPriority = i;
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        setRequestPropertyInternal(str, str2, true);
    }

    public void setRequestTimeout(int i) {
        this.mRequestTimeout = i;
    }

    public void setSocketConnectTimeout(int i) {
        this.mSocketConnectTimeout = i;
    }

    public void setSocketReadTimeout(int i) {
        this.mSocketReadTimeout = i;
    }

    public void setSocketWriteTimeout(int i) {
        this.mSocketWriteTimeout = i;
    }

    public void setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        UrlRequest urlRequest = this.mRequest;
        if (urlRequest != null) {
            urlRequest.setThrottleNetSpeed(j);
        }
    }

    public void setTrafficStatsTag(int i) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot modify traffic stats tag after connection is made.");
        }
        this.mTrafficStatsTagSet = true;
        this.mTrafficStatsTag = i;
    }

    public void setTrafficStatsUid(int i) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot modify traffic stats UID after connection is made.");
        }
        this.mTrafficStatsUidSet = true;
        this.mTrafficStatsUid = i;
    }

    public URI uri(URL url) {
        if (url == null) {
            return null;
        }
        String url2 = url.toString();
        try {
            return new URI(url2);
        } catch (URISyntaxException e2) {
            try {
                return URI.create(url2.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                try {
                    return URI.create(url2.substring(0, url2.indexOf("?")));
                } catch (Exception unused2) {
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }
}
