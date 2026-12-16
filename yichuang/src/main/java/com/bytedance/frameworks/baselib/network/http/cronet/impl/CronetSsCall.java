package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.connectionclass.DeviceBandwidthSampler;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.InputStreamWrap;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.IRequestInfo;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CronetSsCall implements IMetricsCollect, IRequestInfo, SsCall {
    private static final String TAG = "CronetSsCall";
    private static ICronetClient sCronetClient = null;
    private static boolean sNeedRemoveTuringHeader = false;
    boolean mBypassNetworkStatusCheck;
    boolean mCanceled;
    HttpURLConnection mConnection;
    private String mContentType;
    BaseHttpRequestInfo mReqInfo;
    RetrofitMetrics mRetrofitMetrics;
    Request mRetrofitRequest;
    long mStartTime;
    private volatile long mThrottleNetSpeed;
    String mTraceCode;

    public CronetSsCall(Request request, ICronetClient iCronetClient) throws IOException {
        ICronetClient iCronetClient2 = (ICronetClient) ZeusTransformUtils.wrapperContextForParams(iCronetClient, ICronetClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mReqInfo = BaseHttpRequestInfo.createHttpRequestInfo();
        this.mTraceCode = null;
        this.mCanceled = false;
        this.mBypassNetworkStatusCheck = false;
        this.mThrottleNetSpeed = 0L;
        this.mRetrofitRequest = request;
        sCronetClient = iCronetClient2;
        String url = request.getUrl();
        this.mConnection = null;
        RetrofitMetrics metrics = request.getMetrics();
        this.mRetrofitMetrics = metrics;
        if (metrics != null) {
            BaseHttpRequestInfo baseHttpRequestInfo = this.mReqInfo;
            baseHttpRequestInfo.appLevelRequestStart = metrics.appLevelRequestStart;
            baseHttpRequestInfo.beforeAllInterceptors = metrics.beforeAllInterceptors;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.mStartTime = currentTimeMillis;
        BaseHttpRequestInfo baseHttpRequestInfo2 = this.mReqInfo;
        baseHttpRequestInfo2.requestStart = currentTimeMillis;
        baseHttpRequestInfo2.httpClientType = 0;
        if (this.mRetrofitRequest.isResponseStreaming()) {
            this.mReqInfo.downloadFile = true;
        } else {
            this.mReqInfo.downloadFile = false;
        }
        if (ZeusTransformUtils.instanceOf(request.getExtraInfo(), BaseRequestContext.class)) {
            this.mReqInfo.reqContext = (T) ZeusTransformUtils.preCheckCast(request.getExtraInfo(), BaseRequestContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mBypassNetworkStatusCheck = this.mReqInfo.reqContext.bypass_network_status_check;
        }
        try {
            this.mConnection = SsCronetHttpClient.constructURLConnection(url, request, this.mReqInfo, this.mThrottleNetSpeed);
        } catch (Exception e) {
            SsCronetHttpClient.processException(url, this.mStartTime, this.mReqInfo, this.mTraceCode, e, this.mConnection, this.mRetrofitMetrics);
            this.mCanceled = true;
            if (!ZeusTransformUtils.instanceOf(e, IOException.class)) {
                throw new IOException(e.getMessage(), e.getCause());
            }
            throw ((IOException) ZeusTransformUtils.preCheckCast(e, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private TypedInput createResponseBody(final HttpURLConnection httpURLConnection, final boolean z) throws IOException {
        if (httpURLConnection == null) {
            return null;
        }
        if (httpURLConnection.getContentLength() != 0) {
            return new TypedInput() { // from class: com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetSsCall.1
                @Override // com.bytedance.retrofit2.mime.TypedInput
                public InputStream in() throws IOException {
                    InputStream errorStream;
                    try {
                        errorStream = StreamParser.processInputStream(httpURLConnection.getInputStream(), httpURLConnection.getHeaderFields(), z, CronetSsCall.this.mRetrofitMetrics);
                    } catch (Exception e) {
                        if (!SsCronetHttpClient.isForceHandleResponse(CronetSsCall.this.mReqInfo)) {
                            String responseMessage = httpURLConnection.getResponseMessage();
                            StringBuilder sb = new StringBuilder();
                            sb.append("reason = ");
                            if (responseMessage == null) {
                                responseMessage = "";
                            }
                            sb.append(responseMessage);
                            sb.append("  exception = ");
                            sb.append(e.getMessage());
                            throw new HttpResponseException(httpURLConnection.getResponseCode(), sb.toString());
                        }
                        errorStream = httpURLConnection.getErrorStream();
                    }
                    return new InputStreamWrap(errorStream, CronetSsCall.this);
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public long length() throws IOException {
                    return httpURLConnection.getContentLength();
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public String mimeType() {
                    return SsCronetHttpClient.getHeaderValueIgnoreCase(httpURLConnection, UrlUtils.CONTENT_TYPE);
                }
            };
        }
        cancel();
        return null;
    }

    private int retryCurrentRequestOneTime(boolean z) throws IOException {
        HttpURLConnection httpURLConnection = this.mConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        String url = this.mRetrofitRequest.getUrl();
        try {
            this.mConnection = SsCronetHttpClient.constructURLConnection(url, this.mRetrofitRequest, this.mReqInfo, this.mThrottleNetSpeed);
            if (z) {
                this.mReqInfo.bdTuringRetry = true;
                this.mConnection.addRequestProperty("x-tt-bdturing-retry", "1");
            }
            return SsCronetHttpClient.processExecute(this.mRetrofitRequest, this.mConnection);
        } catch (Exception e) {
            SsCronetHttpClient.processException(url, this.mStartTime, this.mReqInfo, this.mTraceCode, e, this.mConnection, this.mRetrofitMetrics);
            this.mCanceled = true;
            if (ZeusTransformUtils.instanceOf(e, IOException.class)) {
                throw ((IOException) ZeusTransformUtils.preCheckCast(e, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            throw new IOException(e.getMessage(), e.getCause());
        }
    }

    private int retryRequestFromTuringHeader(int i) throws IOException {
        if (SsCronetHttpClient.shouldRetryRequestFromTuringHeader(this.mConnection, this.mReqInfo, i)) {
            return retryCurrentRequestOneTime(true);
        }
        if (this.mReqInfo.executeTuringCallback) {
            sNeedRemoveTuringHeader = true;
        }
        return i;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public void cancel() {
        HttpURLConnection httpURLConnection = this.mConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            if (this.mRetrofitRequest.isResponseStreaming() && !this.mCanceled) {
                doCollect();
                this.mReqInfo.contentType = SsCronetHttpClient.getContentBaseType(this.mContentType);
                this.mReqInfo.requestEnd = System.currentTimeMillis();
                T t = this.mReqInfo.reqContext;
                if (t == 0 || t.is_need_monitor_in_cancel) {
                    long j = this.mReqInfo.requestEnd;
                    long j2 = this.mStartTime;
                    NetworkParams.monitorApiSample(j - j2, j2, this.mRetrofitRequest.getUrl(), this.mTraceCode, this.mReqInfo);
                }
                StreamTrafficObservable inst = StreamTrafficObservable.inst();
                String url = this.mRetrofitRequest.getUrl();
                BaseHttpRequestInfo baseHttpRequestInfo = this.mReqInfo;
                inst.onStreamTrafficChanged(url, baseHttpRequestInfo.sentByteCount, baseHttpRequestInfo.receivedByteCount, baseHttpRequestInfo.contentType, baseHttpRequestInfo.requestLog);
            }
            this.mCanceled = true;
        }
    }

    @Override // com.bytedance.retrofit2.IMetricsCollect
    public void doCollect() {
        SsCronetHttpClient.getRequestMetrics(this.mConnection, this.mReqInfo, this.mRetrofitMetrics);
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public Response execute() throws IOException {
        boolean z;
        Exception exc;
        TypedInput typedByteArray;
        InputStream errorStream;
        NetworkParams.ConnectionQualitySamplerHook connectionQualitySamplerHook;
        RetrofitMetrics retrofitMetrics = this.mRetrofitMetrics;
        if (retrofitMetrics != null) {
            retrofitMetrics.callExecuteStartTime = System.currentTimeMillis();
        }
        String url = this.mRetrofitRequest.getUrl();
        if (this.mCanceled) {
            throw new IOException("request canceled");
        }
        SsCronetHttpClient.checkNetworkAvailable(this.mBypassNetworkStatusCheck, null);
        boolean z2 = true;
        boolean z3 = false;
        try {
            if (this.mRetrofitRequest.isResponseStreaming() || (connectionQualitySamplerHook = NetworkParams.getConnectionQualitySamplerHook()) == null || !connectionQualitySamplerHook.shouldSampling(url)) {
                z = false;
            } else {
                DeviceBandwidthSampler.getInstance().startSampling();
                z = true;
            }
        } catch (Exception e) {
            exc = e;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        try {
            int retryRequestFromTuringHeader = retryRequestFromTuringHeader(SsCronetHttpClient.processExecute(this.mRetrofitRequest, this.mConnection));
            this.mReqInfo.responseBack = System.currentTimeMillis();
            this.mReqInfo.recycleCount = -1;
            this.mTraceCode = SsCronetHttpClient.processAfterExecute(this.mConnection, this.mReqInfo, retryRequestFromTuringHeader);
            this.mContentType = SsCronetHttpClient.getHeaderValueIgnoreCase(this.mConnection, UrlUtils.CONTENT_TYPE);
            if (this.mRetrofitRequest.isResponseStreaming()) {
                boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(SsCronetHttpClient.getHeaderValueIgnoreCase(this.mConnection, "Content-Encoding"));
                ICronetClient iCronetClient = sCronetClient;
                if (iCronetClient != null && iCronetClient.isCronetHttpURLConnection(this.mConnection)) {
                    equalsIgnoreCase = false;
                }
                if ((retryRequestFromTuringHeader < 200 || retryRequestFromTuringHeader >= 300) && !SsCronetHttpClient.isForceHandleResponse(this.mReqInfo)) {
                    String responseMessage = this.mConnection.getResponseMessage();
                    try {
                        int maxLength = this.mRetrofitRequest.getMaxLength();
                        try {
                            errorStream = this.mConnection.getInputStream();
                        } catch (Exception unused) {
                            errorStream = this.mConnection.getErrorStream();
                        }
                        SsCronetHttpClient.processHttpErrorResponse(equalsIgnoreCase, this.mConnection.getHeaderFields(), maxLength, errorStream, this.mContentType, url, this.mRetrofitMetrics);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        StringBuilder sb = new StringBuilder();
                        sb.append("reason = ");
                        if (responseMessage == null) {
                            responseMessage = "";
                        }
                        sb.append(responseMessage);
                        sb.append("  exception = ");
                        sb.append(th2.getMessage());
                        responseMessage = sb.toString();
                    }
                    this.mConnection.disconnect();
                    throw new HttpResponseException(retryRequestFromTuringHeader, responseMessage);
                }
                typedByteArray = createResponseBody(this.mConnection, equalsIgnoreCase);
            } else {
                int maxLength2 = this.mRetrofitRequest.getMaxLength();
                this.mReqInfo.contentType = SsCronetHttpClient.getContentBaseType(this.mContentType);
                typedByteArray = new TypedByteArray(this.mContentType, SsCronetHttpClient.processResponse(url, maxLength2, this.mConnection, this.mStartTime, this.mReqInfo, this.mTraceCode, retryRequestFromTuringHeader, this.mRetrofitMetrics), new String[0]);
            }
            Response response = new Response(url, retryRequestFromTuringHeader, this.mConnection.getResponseMessage(), SsCronetHttpClient.createHeaders(this.mConnection, sNeedRemoveTuringHeader), typedByteArray);
            response.setExtraInfo(this.mReqInfo);
            if (!this.mRetrofitRequest.isResponseStreaming()) {
                SsCronetHttpClient.processFinally(this.mConnection);
            }
            if (!this.mRetrofitRequest.isResponseStreaming() && z) {
                DeviceBandwidthSampler.getInstance().stopSampling();
            }
            return response;
        } catch (Exception e2) {
            exc = e2;
            z3 = z;
            try {
                if (ZeusTransformUtils.instanceOf(exc, HttpResponseException.class)) {
                    HttpResponseException httpResponseException = (HttpResponseException) ZeusTransformUtils.preCheckCast(exc, HttpResponseException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (httpResponseException.getStatusCode() == 304) {
                        throw httpResponseException;
                    }
                }
                if (ZeusTransformUtils.instanceOf(exc, IOException.class) && "request canceled".equals(exc.getMessage())) {
                    throw exc;
                }
                if ("com.ttnet.org.chromium.net.urlconnection.TTRequestCanceledException".equals(exc.getClass().getName())) {
                    doCollect();
                }
                SsCronetHttpClient.processException(url, this.mStartTime, this.mReqInfo, this.mTraceCode, exc, this.mConnection, this.mRetrofitMetrics);
                SsCronetHttpClient.checkNetworkAvailable(this.mBypassNetworkStatusCheck, exc.getMessage());
                throw new CronetIOException(exc, this.mReqInfo, this.mTraceCode);
            } catch (Throwable th3) {
                th = th3;
                z = z3;
                if (this.mRetrofitRequest.isResponseStreaming() || z2) {
                    SsCronetHttpClient.processFinally(this.mConnection);
                }
                if (!this.mRetrofitRequest.isResponseStreaming() && z) {
                    DeviceBandwidthSampler.getInstance().stopSampling();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = false;
            if (this.mRetrofitRequest.isResponseStreaming()) {
            }
            SsCronetHttpClient.processFinally(this.mConnection);
            if (!this.mRetrofitRequest.isResponseStreaming()) {
                DeviceBandwidthSampler.getInstance().stopSampling();
            }
            throw th;
        }
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public Request getRequest() {
        return this.mRetrofitRequest;
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        return this.mReqInfo;
    }

    @Override // com.bytedance.retrofit2.client.SsCall
    public boolean setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        HttpURLConnection httpURLConnection = this.mConnection;
        if (httpURLConnection != null) {
            try {
                Reflect.on(httpURLConnection).call("setThrottleNetSpeed", new Class[]{Long.TYPE}, Long.valueOf(j));
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
        return true;
    }
}
