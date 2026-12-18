package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.DeviceBandwidthSampler;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.IHttpClient;
import com.bytedance.frameworks.baselib.network.http.InputStreamWrap;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowUseNetworkException;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HttpDns;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchResult;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLRequest;
import com.bytedance.frameworks.baselib.network.http.parser.MimeType;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.BoeUtils;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine;
import com.bytedance.retrofit2.IRequestInfo;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.a_.c_.f;
import glide.aa;
import glide.ab;
import glide.ac;
import glide.ad;
import glide.e_;
import glide.s_;
import glide.v_;
import glide.x_;
import g.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SsOkHttp3Client implements IHttpClient {
    public static final int FALL_BACK_REASON_BOOT = 3;
    public static final int FALL_BACK_REASON_CONFIG = 4;
    public static final int FALL_BACK_REASON_CRONET_EXCEPTION = 7;
    public static final int FALL_BACK_REASON_FORCE = 0;
    public static final int FALL_BACK_REASON_MODEL = 8;
    public static final int FALL_BACK_REASON_NO_PLUGIN = 6;
    public static final int FALL_BACK_REASON_NULL_APPCONFIG = 9;
    public static final int FALL_BACK_REASON_NULL_CONFIG = 5;
    public static final int FALL_BACK_REASON_VERSION = 1;
    public static final int FALL_BACK_REASON_X86 = 2;
    public static final String OK3_VERSION = "tt-ok/3.10.0.2";
    public static final String TAG = "SsOkHttp3Client";
    private static final int VERSION_CODE_UNINITIALIZED = 0;
    private static volatile int sAppid = 0;
    private static Context sContext = null;
    private static volatile String sDefaultUA = "";
    private static volatile String sFallbackMessage = "";
    private static volatile int sFallbackReason = -1;
    private static volatile String sHttpDnsDomain = null;
    private static volatile String[] sHttpDnsDomainHardCodeIPs = null;
    private static volatile String[] sHttpDnsPreloadDomains = null;
    private static volatile SsOkHttp3Client sInstance = null;
    private static volatile boolean sNotAllowUseNetwork = false;
    private static Ok3TncBridge sOk3TncBridge;
    private static OkHttp3Builder sOkHttp3Builder;
    private static int sVersionCode;
    private static final Object sVersionCodeLock = new Object();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Ok3SsCall implements IRequestInfo, SsCall {
        static boolean sNeedRemoveTuringHeader = false;
        boolean bypassNetworkStatusCheck;
        x client;
        volatile OkHttp3RequestLog okHttp3RequestLog;
        aa okRequest;
        ac okResponse;
        e rawCall;
        RetrofitMetrics retrofitMetrics;
        Request retrofitRequest;
        long start;
        BaseHttpRequestInfo reqInfo = BaseHttpRequestInfo.createHttpRequestInfo();
        ad body = null;
        String traceCode = null;
        boolean canceled = false;

        public Ok3SsCall(Request request) throws IOException {
            String md5Stub;
            this.client = null;
            this.start = 0L;
            this.bypassNetworkStatusCheck = false;
            this.retrofitMetrics = null;
            this.okHttp3RequestLog = null;
            this.client = SsOkHttp3Client.sOkHttp3Builder.build();
            this.retrofitRequest = request;
            String url = request.getUrl();
            RetrofitMetrics metrics = request.getMetrics();
            this.retrofitMetrics = metrics;
            if (metrics != null) {
                BaseHttpRequestInfo baseHttpRequestInfo = this.reqInfo;
                baseHttpRequestInfo.appLevelRequestStart = metrics.appLevelRequestStart;
                baseHttpRequestInfo.beforeAllInterceptors = metrics.beforeAllInterceptors;
            }
            this.okHttp3RequestLog = new OkHttp3RequestLog();
            this.okHttp3RequestLog.mOriginUrl = url;
            long currentTimeMillis = System.currentTimeMillis();
            this.start = currentTimeMillis;
            BaseHttpRequestInfo baseHttpRequestInfo2 = this.reqInfo;
            baseHttpRequestInfo2.requestStart = currentTimeMillis;
            baseHttpRequestInfo2.httpClientType = 1;
            if (this.retrofitRequest.isResponseStreaming()) {
                this.reqInfo.downloadFile = true;
            } else {
                this.reqInfo.downloadFile = false;
            }
            try {
                x.a z = this.client.z();
                z.a(NetworkParams.getConnectTimeout(), TimeUnit.MILLISECONDS);
                z.b(NetworkParams.getIoTimeout(), TimeUnit.MILLISECONDS);
                z.c(NetworkParams.getIoTimeout(), TimeUnit.MILLISECONDS);
                if (ZeusTransformUtils.instanceOf(request.getExtraInfo(), BaseRequestContext.class)) {
                    this.reqInfo.reqContext = (T) ZeusTransformUtils.preCheckCast(request.getExtraInfo(), BaseRequestContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    T t = this.reqInfo.reqContext;
                    if (t.timeout_connect > 0 || t.timeout_read > 0 || t.timeout_write > 0) {
                        if (t.timeout_connect > 0) {
                            z.a(t.timeout_connect, TimeUnit.MILLISECONDS);
                        }
                        if (t.timeout_write > 0) {
                            z.c(t.timeout_write, TimeUnit.MILLISECONDS);
                        }
                        if (t.timeout_read > 0) {
                            z.b(t.timeout_read, TimeUnit.MILLISECONDS);
                        }
                    }
                    this.bypassNetworkStatusCheck = t.bypass_network_status_check;
                    if (!t.followRedirectInternal) {
                        z.a(false);
                    }
                }
                z.a(new OkHttp3EventListener(this.client.y() != null ? this.client.y().a(this.rawCall) : null, this.okHttp3RequestLog));
                this.client = z.a();
                url = BoeUtils.tryAddOkhttpBoeSuffix((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(SsOkHttp3Client.sContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), doOkHttpDispatch(url, request.getMethod()), this.retrofitRequest.getHeaders());
                URI safeCreateUri = URIUtils.safeCreateUri(url);
                if (safeCreateUri != null && !TextUtils.isEmpty(safeCreateUri.getHost())) {
                    this.okHttp3RequestLog.mDnsHost = safeCreateUri.getHost();
                    OkHttp3DnsParserInterceptor.inst().addOkhttp3RequestLog(safeCreateUri.getHost(), this.okHttp3RequestLog);
                }
                aa.a a = new aa.a().a(url);
                aa.a a2 = !glide.c(this.retrofitRequest.getMethod()) ? a.a(this.retrofitRequest.getMethod(), (ab) null) : a.a(this.retrofitRequest.getMethod(), createRequestBody(this.retrofitRequest.getBody(), this.retrofitRequest.getRequestBody()));
                List<Header> headers = this.retrofitRequest.getHeaders();
                if (this.retrofitRequest.getBody() != null && (md5Stub = this.retrofitRequest.getBody().md5Stub()) != null) {
                    a2.b("X-SS-STUB", md5Stub);
                }
                aa access$600 = SsOkHttp3Client.access$600(a2, headers);
                this.okRequest = access$600;
                this.rawCall = this.client.a(access$600);
                BaseHttpRequestInfo baseHttpRequestInfo3 = this.reqInfo;
                baseHttpRequestInfo3.extraInfo = SsOkHttp3Client.createExtraInfo(this.okRequest, baseHttpRequestInfo3);
            } catch (Exception e) {
                SsOkHttp3Client.access$800(this.okRequest, url, this.start, this.reqInfo, this.traceCode, e, this.rawCall, this.okResponse, this.retrofitMetrics, this.okHttp3RequestLog);
                if (!ZeusTransformUtils.instanceOf(e, IOException.class)) {
                    throw new IOException(e.getMessage(), e.getCause());
                }
                throw ((IOException) ZeusTransformUtils.preCheckCast(e, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        private static List<Header> createHeaders(s sVar) {
            int a = sVar.a();
            ArrayList arrayList = new ArrayList(a);
            for (int i = 0; i < a; i++) {
                String a2 = sVar.a(i);
                if (a2 == null || !a2.equalsIgnoreCase(NetworkParams.BDTURING_VERIFY_HEADER) || !sNeedRemoveTuringHeader) {
                    arrayList.add(new Header(sVar.a(i), sVar.b(i)));
                }
            }
            return arrayList;
        }

        private static ab createRequestBody(TypedOutput typedOutput, ab abVar) {
            TypedOutput typedOutput2 = (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return abVar != null ? abVar : typedOutput2 == null ? ab.create((v) null, "body=null") : new ab(v.a(typedOutput2.mimeType()), typedOutput2) { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client.Ok3SsCall.1
                final /* synthetic */ TypedOutput val$body;
                final /* synthetic */ v val$mediaType;

                {
                    this.val$body = (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput2, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                public long contentLength() {
                    return this.val$body.length();
                }

                public v contentType() {
                    return this.val$mediaType;
                }

                public void writeTo(d dVar) throws IOException {
                    this.val$body.writeTo(((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d());
                }
            };
        }

        private TypedInput createResponseBody(ad adVar, Map<String, List<String>> map, boolean z) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (adVar.b() == 0) {
                return null;
            }
            return new TypedInput(this, adVar, map2, z) { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client.Ok3SsCall.2
                final /* synthetic */ Ok3SsCall this$0;
                final /* synthetic */ ad val$body;
                final /* synthetic */ Map val$headers;
                final /* synthetic */ boolean val$isGzip;

                {
                    Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$headers = map3;
                    this.val$isGzip = z;
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public InputStream in() throws IOException {
                    try {
                        return new InputStreamWrap(StreamParser.processInputStream(this.val$body.d(), this.val$headers, this.val$isGzip, this.this$0.retrofitMetrics), this.this$0);
                    } catch (Throwable th) {
                        ac acVar = this.this$0.okResponse;
                        if (acVar == null) {
                            throw new IOException(th);
                        }
                        String e = acVar.e();
                        StringBuilder sb = new StringBuilder();
                        sb.append("reason = ");
                        if (e == null) {
                            e = "";
                        }
                        sb.append(e);
                        sb.append("  exception = ");
                        sb.append(th.getMessage());
                        throw new HttpResponseException(this.this$0.okResponse.c(), sb.toString());
                    }
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public long length() throws IOException {
                    return this.val$body.b();
                }

                @Override // com.bytedance.retrofit2.mime.TypedInput
                public String mimeType() {
                    v a = this.val$body.a();
                    if (a == null) {
                        return null;
                    }
                    return a.toString();
                }
            };
        }

        private String doOkHttpDispatch(String str, String str2) throws Exception {
            if (URLDispatcher.inst().isDispatchActionsEmpty()) {
                Logger.d(SsOkHttp3Client.TAG, "fallback to host replace map");
                long currentTimeMillis = System.currentTimeMillis();
                String handleHostMapping = URLDispatcher.inst().handleHostMapping(str);
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!str.equals(handleHostMapping) && UrlUtils.isValidUrl(handleHostMapping)) {
                    recordDispatchLog(this.okHttp3RequestLog, this.retrofitRequest.getMethod(), handleHostMapping, currentTimeMillis2 - currentTimeMillis);
                    this.okHttp3RequestLog.mHostReplaceMaped = true;
                    this.okHttp3RequestLog.mHostReplaceMapSize = URLDispatcher.inst().getHostReplaceMap().size();
                    return handleHostMapping;
                }
            } else {
                long currentTimeMillis3 = System.currentTimeMillis();
                DispatchResult dispatchResultForUrl = URLDispatcher.inst().getDispatchResultForUrl(new URLRequest(str, str2));
                long currentTimeMillis4 = System.currentTimeMillis();
                if (dispatchResultForUrl != null) {
                    recordDispatchLog(this.okHttp3RequestLog, this.retrofitRequest.getMethod(), dispatchResultForUrl.mDispatchedURL, currentTimeMillis4 - currentTimeMillis3);
                    this.okHttp3RequestLog.mDispatchActionChain = dispatchResultForUrl.mDispatchActionChain;
                    this.okHttp3RequestLog.mHostReplaceMaped = false;
                    if (!str.equals(dispatchResultForUrl.mDispatchedURL)) {
                        if (dispatchResultForUrl.mDispatchedURL.isEmpty() && !dispatchResultForUrl.mActionRuleIdList.isEmpty()) {
                            throw new Exception("ERR_TTNET_TRAFFIC_CONTROL_DROP, -555");
                        }
                        if (UrlUtils.isValidUrl(dispatchResultForUrl.mDispatchedURL)) {
                            str = dispatchResultForUrl.mDispatchedURL;
                        }
                    }
                }
            }
            return str;
        }

        private void recordDispatchLog(OkHttp3RequestLog okHttp3RequestLog, String str, String str2, long j) {
            RedirectInfo redirectInfo = new RedirectInfo();
            redirectInfo.mCode = HttpStatus.SC_TEMPORARY_REDIRECT;
            redirectInfo.mInternal = true;
            redirectInfo.mMethod = str;
            redirectInfo.mUrl = str2;
            okHttp3RequestLog.mRedirectInfoList.add(redirectInfo);
            okHttp3RequestLog.mRedirectTimes++;
            okHttp3RequestLog.mDispatchTiming = j;
            okHttp3RequestLog.mDispatched = true;
        }

        private void retryCurrentRequestOneTime(boolean z) throws IOException {
            e eVar = this.rawCall;
            if (eVar != null) {
                eVar.c();
            }
            SsOkHttp3Client.processFinally(this.okResponse.h());
            if (z) {
                this.reqInfo.bdTuringRetry = true;
                this.okRequest = this.okRequest.f().b("x-tt-bdturing-retry", "1").c();
            }
            e a = this.client.a(this.okRequest);
            this.rawCall = a;
            this.reqInfo.requestHeaders = SsOkHttp3Client.formatJsonHeaders(a.a().c());
            this.okResponse = SsOkHttp3Client.access$1100(this.client, this.rawCall);
        }

        private void retryRequestFromTuringHeader() throws IOException {
            Map e = this.okResponse.g().e();
            if (e == null || !e.containsKey(NetworkParams.BDTURING_VERIFY_HEADER)) {
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean shouldRetryRequestFromTuringHeaders = NetworkParams.shouldRetryRequestFromTuringHeaders(this.okResponse.c(), e);
            this.reqInfo.turingCallbackDuration = SystemClock.uptimeMillis() - uptimeMillis;
            if (shouldRetryRequestFromTuringHeaders) {
                this.reqInfo.executeTuringCallback = true;
                retryCurrentRequestOneTime(true);
            } else if (!e.containsKey(NetworkParams.BDTURING_VERIFY_HEADER)) {
                this.reqInfo.executeTuringCallback = true;
                sNeedRemoveTuringHeader = true;
            }
            BaseHttpRequestInfo baseHttpRequestInfo = this.reqInfo;
            baseHttpRequestInfo.extraInfo = SsOkHttp3Client.createExtraInfo(this.okRequest, baseHttpRequestInfo);
        }

        @Override // com.bytedance.retrofit2.client.SsCall
        public void cancel() {
            e eVar = this.rawCall;
            if (eVar != null) {
                eVar.c();
                if (this.retrofitRequest.isResponseStreaming() && !this.canceled) {
                    this.reqInfo.requestEnd = System.currentTimeMillis();
                    T t = this.reqInfo.reqContext;
                    if (t == 0 || t.is_need_monitor_in_cancel) {
                        long j = this.reqInfo.requestEnd;
                        long j2 = this.start;
                        NetworkParams.monitorApiSample(j - j2, j2, this.retrofitRequest.getUrl(), this.traceCode, this.reqInfo);
                    }
                }
                this.canceled = true;
            }
        }

        @Override // com.bytedance.retrofit2.client.SsCall
        public Response execute() throws IOException {
            boolean z;
            boolean z2;
            TypedInput typedByteArray;
            NetworkParams.ConnectionQualitySamplerHook connectionQualitySamplerHook;
            String url = this.retrofitRequest.getUrl();
            if (SsOkHttp3Client.sNotAllowUseNetwork) {
                throw new NotAllowUseNetworkException("request is not allowed using network");
            }
            e eVar = this.rawCall;
            if (eVar != null && eVar.e()) {
                throw new IOException("request canceled");
            }
            if (!this.bypassNetworkStatusCheck && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(SsOkHttp3Client.sContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(SsOkHttp3Client.sContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                throw new NetworkNotAvailabeException("network not available");
            }
            try {
                if (this.retrofitRequest.isResponseStreaming() || (connectionQualitySamplerHook = NetworkParams.getConnectionQualitySamplerHook()) == null || !connectionQualitySamplerHook.shouldSampling(url)) {
                    z = false;
                } else {
                    DeviceBandwidthSampler.getInstance().startSampling();
                    z = true;
                }
                try {
                    this.reqInfo.requestHeaders = SsOkHttp3Client.formatJsonHeaders(this.rawCall.a().c());
                    this.okResponse = SsOkHttp3Client.access$1100(this.client, this.rawCall);
                    retryRequestFromTuringHeader();
                    this.okHttp3RequestLog.mIsFromCache = this.okResponse.l() != null;
                    this.okHttp3RequestLog.mIsFromNetwork = this.okResponse.k() != null;
                    this.reqInfo.responseBack = System.currentTimeMillis();
                    this.reqInfo.responseHeaders = SsOkHttp3Client.formatJsonHeaders(this.okResponse.g());
                    this.traceCode = SsOkHttp3Client.processAfterExecute(this.okResponse, this.reqInfo);
                    if (SsOkHttp3Client.sOk3TncBridge != null) {
                        SsOkHttp3Client.sOk3TncBridge.onOk3Response(this.okRequest, this.okResponse);
                    }
                    int c = this.okResponse.c();
                    String a = this.okResponse.a(UrlUtils.CONTENT_TYPE);
                    if (this.retrofitRequest.isResponseStreaming()) {
                        boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(this.okResponse.a("Content-Encoding"));
                        Map<String, List<String>> e = this.okResponse.g().e();
                        if ((c < 200 || c >= 300) && !SsOkHttp3Client.IsForceHandleResponse(this.reqInfo)) {
                            String e2 = this.okResponse.e();
                            int maxLength = this.retrofitRequest.getMaxLength();
                            ad h = this.okResponse.h();
                            if (h != null) {
                                SsOkHttp3Client.access$1600(equalsIgnoreCase, e, maxLength, h.d(), a, url, this.retrofitMetrics);
                                StreamParser.safeClose(h);
                            }
                            throw new HttpResponseException(c, e2);
                        }
                        typedByteArray = createResponseBody(this.okResponse.h(), e, equalsIgnoreCase);
                    } else {
                        typedByteArray = new TypedByteArray(a, SsOkHttp3Client.processResponse(url, this.retrofitRequest.getMaxLength(), this.okResponse, this.start, this.reqInfo, this.traceCode, this.retrofitMetrics, this.okHttp3RequestLog), new String[0]);
                    }
                    Response response = new Response(url, c, this.okResponse.e(), createHeaders(this.okResponse.g()), typedByteArray);
                    response.setExtraInfo(this.reqInfo);
                    if (!this.retrofitRequest.isResponseStreaming()) {
                        SsOkHttp3Client.processFinally(this.body);
                    }
                    if (!this.retrofitRequest.isResponseStreaming() && z) {
                        DeviceBandwidthSampler.getInstance().stopSampling();
                    }
                    return response;
                } catch (Exception e3) {
                    e = e3;
                    try {
                        if (SsOkHttp3Client.sOk3TncBridge != null) {
                            SsOkHttp3Client.sOk3TncBridge.onOk3Timeout(this.okRequest, e);
                        }
                        if (ZeusTransformUtils.instanceOf(e, HttpResponseException.class)) {
                            HttpResponseException httpResponseException = (HttpResponseException) ZeusTransformUtils.preCheckCast(e, HttpResponseException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (httpResponseException.getStatusCode() == 304) {
                                throw httpResponseException;
                            }
                        }
                        if (ZeusTransformUtils.instanceOf(e, IOException.class) && "Canceled".equals(e.getMessage())) {
                            throw e;
                        }
                        SsOkHttp3Client.access$800(this.okRequest, url, this.start, this.reqInfo, this.traceCode, e, this.rawCall, this.okResponse, this.retrofitMetrics, this.okHttp3RequestLog);
                        if (ZeusTransformUtils.instanceOf(e, IOException.class)) {
                            throw ((IOException) ZeusTransformUtils.preCheckCast(e, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        throw new IOException(e.getMessage(), e.getCause());
                    } catch (Throwable th) {
                        th = th;
                        z2 = true;
                        if (this.retrofitRequest.isResponseStreaming() || z2) {
                            SsOkHttp3Client.processFinally(this.body);
                        }
                        if (!this.retrofitRequest.isResponseStreaming() && z) {
                            DeviceBandwidthSampler.getInstance().stopSampling();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = false;
                    if (this.retrofitRequest.isResponseStreaming()) {
                    }
                    SsOkHttp3Client.processFinally(this.body);
                    if (!this.retrofitRequest.isResponseStreaming()) {
                        DeviceBandwidthSampler.getInstance().stopSampling();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                z = false;
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }

        @Override // com.bytedance.retrofit2.client.SsCall
        public Request getRequest() {
            return this.retrofitRequest;
        }

        @Override // com.bytedance.retrofit2.IRequestInfo
        public Object getRequestInfo() {
            return this.reqInfo;
        }

        @Override // com.bytedance.retrofit2.client.SsCall
        public boolean setThrottleNetSpeed(long j) {
            return false;
        }
    }

    private SsOkHttp3Client(Context context) {
        sContext = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        sOkHttp3Builder = new OkHttp3Builder();
        URLDispatcher.inst().loadLocalConfig(sContext);
        HttpDns.getService().setHttpDnsDepend(new IHttpDnsDepend() { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client.1
            @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend
            public String getAppId() {
                return String.valueOf(SsOkHttp3Client.sAppid);
            }

            @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend
            public Context getContext() {
                return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(SsOkHttp3Client.sContext, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend
            public String[] getHardCodeIps() {
                return SsOkHttp3Client.sHttpDnsDomainHardCodeIPs;
            }

            @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend
            public String getHttpDnsDomain() {
                return SsOkHttp3Client.sHttpDnsDomain;
            }

            @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.IHttpDnsDepend
            public String[] getPreloadDomains() {
                return SsOkHttp3Client.sHttpDnsPreloadDomains;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean IsForceHandleResponse(BaseHttpRequestInfo baseHttpRequestInfo) {
        T t;
        return (baseHttpRequestInfo == null || (t = baseHttpRequestInfo.reqContext) == 0 || !t.force_handle_response) ? false : true;
    }

    static /* synthetic */ ac access$1100(x xVar, e eVar) throws IOException {
        return processExecute(xVar, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void access$1600(boolean z, Map map, int i, InputStream inputStream, String str, String str2, RetrofitMetrics retrofitMetrics) throws IOException {
        processHttpErrorResponse(z, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, inputStream, str, str2, retrofitMetrics);
    }

    static /* synthetic */ aa access$600(aa.a aVar, List list) throws IOException {
        return processBeforeExecute(aVar, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void access$800(aa aaVar, String str, long j, BaseHttpRequestInfo baseHttpRequestInfo, String str2, Exception exc, e eVar, ac acVar, RetrofitMetrics retrofitMetrics, OkHttp3RequestLog okHttp3RequestLog) {
        processException(aaVar, str, j, baseHttpRequestInfo, str2, exc, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), acVar, retrofitMetrics, okHttp3RequestLog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject createExtraInfo(aa aaVar, BaseHttpRequestInfo baseHttpRequestInfo) {
        JSONObject jSONObject = new JSONObject();
        if (aaVar == null) {
            return jSONObject;
        }
        try {
            jSONObject.put(BaseHttpRequestInfo.KEY_HTTP_CLIENT, TAG);
            jSONObject.put(BaseHttpRequestInfo.KEY_HTTP_CLIENT_VERSION, OK3_VERSION);
            jSONObject.put(BaseHttpRequestInfo.KEY_USER_AGENT, aaVar.b("User-Agent"));
            if (baseHttpRequestInfo.executeTuringCallback) {
                jSONObject.put("turing_callback", baseHttpRequestInfo.turingCallbackDuration);
            }
            if (baseHttpRequestInfo.bdTuringRetry) {
                jSONObject.put("turing_retry", "1");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatJsonHeaders(s sVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            Iterator it = sVar.e().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                List list = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(str) && list != null && list.size() > 0) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jSONObject.put(str, (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getAllHeaderFieldsString(ac acVar) {
        List b;
        if (acVar == null) {
            return "";
        }
        try {
            s g = acVar.g();
            if (g == null) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            Iterator it = g.b().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!StringUtils.isEmpty(str) && (b = g.b(str)) != null && !b.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    Iterator it2 = b.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!StringUtils.isEmpty(str2)) {
                            if (i != 0) {
                                sb.append("; ");
                            }
                            sb.append(str2);
                            i++;
                        }
                    }
                    jSONObject.put(str, sb.toString());
                }
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static String getDefaultOkhttpUA(Context context) {
        if (TextUtils.isEmpty(sDefaultUA)) {
            StringBuilder sb = new StringBuilder();
            sb.append(sContext.getPackageName());
            sb.append('/');
            sb.append(versionFromContext(sContext));
            sb.append(" (Linux; U; Android ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("; ");
            sb.append(Locale.getDefault().toString());
            String str = Build.MODEL;
            if (str.length() > 0) {
                sb.append("; ");
                sb.append(str);
            }
            String str2 = Build.ID;
            if (str2.length() > 0) {
                sb.append("; Build/");
                sb.append(str2);
            }
            sb.append(";");
            sb.append(OK3_VERSION);
            sb.append(')');
            sDefaultUA = sb.toString();
        }
        return sDefaultUA;
    }

    private static String getHostAddress(Exception exc) {
        if (exc == null) {
            return "";
        }
        try {
            String[] split = exc.getMessage().split("\\|");
            if (split != null && split.length >= 2) {
                if (Logger.debug()) {
                    Logger.d(TAG, "getHostAddress remoteIp = " + split[0]);
                }
                return split[0];
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    private static void getRequestInfo(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        if (!StringUtils.isEmpty(str) && baseHttpRequestInfo != null) {
            try {
                if (Logger.debug()) {
                    Logger.d(TAG, "getRequestInfo remoteIp = " + str);
                }
                baseHttpRequestInfo.remoteIp = str;
                if (baseHttpRequestInfo.reqContext == 0) {
                } else {
                    baseHttpRequestInfo.reqContext.remoteIp = str;
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void getRequestMetrics(BaseHttpRequestInfo baseHttpRequestInfo, RetrofitMetrics retrofitMetrics, OkHttp3RequestLog okHttp3RequestLog) {
        if (baseHttpRequestInfo == null || retrofitMetrics == null) {
            return;
        }
        retrofitMetrics.fallbackReason = baseHttpRequestInfo.fallbackReason;
        retrofitMetrics.fallbackMessage = baseHttpRequestInfo.fallbackMessage;
        retrofitMetrics.executeCallEndTime = SystemClock.uptimeMillis();
        retrofitMetrics.retrofitLogReportTime = System.currentTimeMillis();
        retrofitMetrics.ttnetVersion = "4.0.68.2-tob";
        try {
            baseHttpRequestInfo.extraInfo.put("retrofit", retrofitMetrics.getRetrofitLog());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (okHttp3RequestLog == null) {
            return;
        }
        okHttp3RequestLog.setRequestInfo(baseHttpRequestInfo, sContext);
    }

    public static void injectHttpDnsDepend(int i, String str, String[] strArr, String[] strArr2) {
        sAppid = i;
        sHttpDnsDomain = str;
        sHttpDnsDomainHardCodeIPs = strArr;
        sHttpDnsPreloadDomains = strArr2;
    }

    public static SsOkHttp3Client inst(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (sInstance == null) {
            synchronized (SsOkHttp3Client.class) {
                if (sInstance == null) {
                    sInstance = new SsOkHttp3Client(context2);
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String processAfterExecute(ac acVar, BaseHttpRequestInfo baseHttpRequestInfo) {
        T t;
        if (acVar == null) {
            return null;
        }
        getRequestInfo(acVar.a("x-net-info.remoteaddr"), baseHttpRequestInfo);
        if (baseHttpRequestInfo != null && (t = baseHttpRequestInfo.reqContext) != 0) {
            t.status = acVar.c();
        }
        return acVar.a("X-TT-LOGID");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static glide.aa processBeforeExecute(glide.aa.a r6, java.util.List<com.bytedance.retrofit2.client.Header> r7) throws java.io.IOException {
        /*
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.List r7 = (java.util.List) r7
            if (r6 != 0) goto Le
            r6 = 0
            return r6
        Le:
            java.lang.String r0 = "Accept-Encoding"
            java.lang.String r2 = "gzip"
            r6.b(r0, r2)
            r0 = 0
            r2 = 1
            java.lang.String r3 = "User-Agent"
            if (r7 == 0) goto L5d
            java.util.Iterator r7 = r7.iterator()
        L1f:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L5d
            java.lang.Object r4 = r7.next()
            java.lang.Class<com.bytedance.retrofit2.client.Header> r5 = com.bytedance.retrofit2.client.Header.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.retrofit2.client.Header r4 = (com.bytedance.retrofit2.client.Header) r4
            java.lang.String r5 = r4.getName()
            boolean r5 = com.bytedance.common.utility.StringUtils.isEmpty(r5)
            if (r5 != 0) goto L1f
            java.lang.String r5 = r4.getValue()
            boolean r5 = com.bytedance.common.utility.StringUtils.isEmpty(r5)
            if (r5 == 0) goto L46
            goto L1f
        L46:
            java.lang.String r5 = r4.getName()
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L51
            r0 = 1
        L51:
            java.lang.String r5 = r4.getName()
            java.lang.String r4 = r4.getValue()
            r6.a(r5, r4)
            goto L1f
        L5d:
            if (r0 != 0) goto L83
            java.lang.String r7 = com.bytedance.frameworks.baselib.network.http.NetworkParams.getUserAgent()
            boolean r1 = com.bytedance.common.utility.StringUtils.isEmpty(r7)
            if (r1 != 0) goto L83
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = " "
            r0.append(r7)
            java.lang.String r7 = "tt-ok/3.10.0.2"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.a(r3, r7)
            goto L84
        L83:
            r2 = r0
        L84:
            if (r2 != 0) goto L95
            android.content.Context r7 = com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client.sContext
            java.lang.String r7 = getDefaultOkhttpUA(r7)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L95
            r6.a(r3, r7)
        L95:
            glide.aa r6 = r6.c()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client.processBeforeExecute(glide.aa$a, java.util.List):glide.aa");
    }

    private static void processException(aa aaVar, String str, long j, BaseHttpRequestInfo baseHttpRequestInfo, String str2, Exception exc, e eVar, ac acVar, RetrofitMetrics retrofitMetrics, OkHttp3RequestLog okHttp3RequestLog) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str == null || exc == null) {
            return;
        }
        if (baseHttpRequestInfo != null) {
            try {
                if (baseHttpRequestInfo.extraInfo == null) {
                    baseHttpRequestInfo.extraInfo = createExtraInfo(aaVar, baseHttpRequestInfo);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        baseHttpRequestInfo.extraInfo.put(BaseHttpRequestInfo.KEY_EXCEPTION, exc.getMessage());
        String allHeaderFieldsString = getAllHeaderFieldsString(acVar);
        if (!StringUtils.isEmpty(allHeaderFieldsString)) {
            baseHttpRequestInfo.extraInfo.put("response-headers", allHeaderFieldsString);
        }
        if (baseHttpRequestInfo != null && StringUtils.isEmpty(baseHttpRequestInfo.remoteIp)) {
            getRequestInfo(getHostAddress(exc), baseHttpRequestInfo);
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        baseHttpRequestInfo.requestEnd = System.currentTimeMillis();
        baseHttpRequestInfo.fallbackReason = sFallbackReason;
        baseHttpRequestInfo.fallbackMessage = sFallbackMessage;
        getRequestMetrics(baseHttpRequestInfo, retrofitMetrics, okHttp3RequestLog);
        NetworkParams.handleApiError(str, exc, currentTimeMillis, baseHttpRequestInfo);
        NetworkParams.monitorApiError(currentTimeMillis, j, str, str2, baseHttpRequestInfo, exc);
        if (eVar2 != null) {
            eVar2.c();
        }
    }

    private static ac processExecute(x xVar, e eVar) throws IOException {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (xVar == null || eVar2 == null) {
            return null;
        }
        return eVar2.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void processFinally(ad adVar) {
        if (adVar == null) {
            return;
        }
        StreamParser.safeClose(adVar);
    }

    private static void processHttpErrorResponse(boolean z, Map<String, List<String>> map, int i, InputStream inputStream, String str, String str2, RetrofitMetrics retrofitMetrics) throws IOException {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (inputStream == null) {
            return;
        }
        int[] iArr = new int[1];
        try {
            iArr[0] = 0;
            byte[] readResponse = StreamParser.readResponse(z, map2, i, inputStream, iArr, retrofitMetrics);
            StreamParser.safeClose(inputStream);
            int i2 = iArr[0];
            byte[] bArr = new byte[i2];
            if (readResponse != null && iArr[0] > 0) {
                System.arraycopy(readResponse, 0, bArr, 0, iArr[0]);
            }
            if (i2 <= 0 || StringUtils.isEmpty(str) || !Logger.debug()) {
                return;
            }
            try {
                MimeType mimeType = new MimeType(str);
                if (FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL.equalsIgnoreCase(mimeType.getPrimaryType()) || "application/json".equalsIgnoreCase(mimeType.getBaseType())) {
                    String parameter = mimeType.getParameter("charset");
                    if (StringUtils.isEmpty(parameter)) {
                        parameter = "utf-8";
                    }
                    Logger.d(TAG, " response body = " + new String(bArr, parameter) + " for url = " + str2);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            StreamParser.safeClose(inputStream);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] processResponse(String str, int i, ac acVar, long j, BaseHttpRequestInfo baseHttpRequestInfo, String str2, RetrofitMetrics retrofitMetrics, OkHttp3RequestLog okHttp3RequestLog) throws IOException {
        if (acVar == null) {
            return new byte[0];
        }
        int c = acVar.c();
        ad h = acVar.h();
        Map e = acVar.g().e();
        boolean equals = "gzip".equals(acVar.a("Content-Encoding"));
        String a = acVar.a(UrlUtils.CONTENT_TYPE);
        baseHttpRequestInfo.fallbackReason = sFallbackReason;
        baseHttpRequestInfo.fallbackMessage = sFallbackMessage;
        if (c != 200 && !IsForceHandleResponse(baseHttpRequestInfo)) {
            if (c == 304) {
                baseHttpRequestInfo.completeReadResponse = System.currentTimeMillis();
                long currentTimeMillis = System.currentTimeMillis() - j;
                baseHttpRequestInfo.requestEnd = System.currentTimeMillis();
                getRequestMetrics(baseHttpRequestInfo, retrofitMetrics, okHttp3RequestLog);
                NetworkParams.handleApiOk(str, currentTimeMillis, baseHttpRequestInfo);
                NetworkParams.monitorApiSample(currentTimeMillis, j, str, str2, baseHttpRequestInfo);
            }
            String e2 = acVar.e();
            if (h != null) {
                processHttpErrorResponse(equals, e, i, h.d(), a, str, retrofitMetrics);
                StreamParser.safeClose(h);
            }
            throw new HttpResponseException(c, e2);
        }
        if (h == null) {
            return new byte[0];
        }
        baseHttpRequestInfo.completeReadResponse = System.currentTimeMillis();
        InputStream d = h.d();
        int[] iArr = new int[1];
        try {
            iArr[0] = 0;
            byte[] readResponse = StreamParser.readResponse(equals, e, i, d, iArr, retrofitMetrics);
            StreamParser.safeClose(d);
            int i2 = iArr[0];
            byte[] bArr = new byte[i2];
            if (readResponse != null && iArr[0] > 0) {
                System.arraycopy(readResponse, 0, bArr, 0, iArr[0]);
            }
            if (StreamParser.testIsSSBinary(a)) {
                StreamParser.decodeSSBinary(bArr, i2);
            }
            long currentTimeMillis2 = System.currentTimeMillis() - j;
            baseHttpRequestInfo.requestEnd = System.currentTimeMillis();
            getRequestMetrics(baseHttpRequestInfo, retrofitMetrics, okHttp3RequestLog);
            try {
                StoreRegionManager.inst().updateStoreRegionForOkHttp(acVar, str, bArr);
            } catch (Throwable unused) {
            }
            NetworkParams.handleApiOk(str, currentTimeMillis2, baseHttpRequestInfo);
            NetworkParams.monitorApiSample(currentTimeMillis2, j, str, str2, baseHttpRequestInfo);
            return bArr;
        } catch (Throwable th) {
            StreamParser.safeClose(d);
            throw th;
        }
    }

    public static void setFallbackMessage(String str) {
        sFallbackMessage = str;
    }

    public static void setFallbackReason(int i) {
        sFallbackReason = i;
    }

    public static void setNotAllowUseNetwork(boolean z) {
        sNotAllowUseNetwork = z;
    }

    private static int versionFromContext(Context context) {
        int i;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (sVersionCodeLock) {
            if (sVersionCode == 0) {
                try {
                    sVersionCode = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            i = sVersionCode;
        }
        return i;
    }

    public x getOkHttpClient() throws IllegalArgumentException {
        return getOkHttpClient(true);
    }

    public x getOkHttpClient(boolean z) throws IllegalArgumentException {
        OkHttp3Builder okHttp3Builder = sOkHttp3Builder;
        if (okHttp3Builder != null) {
            return okHttp3Builder.build(z);
        }
        throw new IllegalArgumentException("SsOkHttp3Client is not init !!!");
    }

    @Override // com.bytedance.retrofit2.client.Client
    public SsCall newSsCall(Request request) throws IOException {
        try {
            Request addStoreRegionHeaderForOkHttp = StoreRegionManager.inst().addStoreRegionHeaderForOkHttp(request);
            if (addStoreRegionHeaderForOkHttp != null) {
                request = addStoreRegionHeaderForOkHttp;
            }
        } catch (Throwable unused) {
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        Request filterQuery = QueryFilterEngine.inst().filterQuery(request);
        if (request.getMetrics() != null) {
            request.getMetrics().queryFilterDuration = SystemClock.uptimeMillis() - uptimeMillis;
        }
        if (filterQuery != null) {
            request = filterQuery;
        }
        return new Ok3SsCall(request);
    }

    public void setOk3TncBridge(Ok3TncBridge ok3TncBridge) {
        sOk3TncBridge = (Ok3TncBridge) ZeusTransformUtils.wrapperContextForParams(ok3TncBridge, Ok3TncBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
