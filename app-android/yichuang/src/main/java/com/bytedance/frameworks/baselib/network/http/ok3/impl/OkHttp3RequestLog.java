package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.StreamTrafficObservable;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsResult;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HttpDns;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchActionInfo;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.af;
import glide.h_;
import glide.s_;
import glide.y_;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3RequestLog {
    h mCipherSuite;
    List<DispatchActionInfo> mDispatchActionChain;
    Socket mFinalSocket;
    s mRequestHeaders;
    s mResponseHeaders;
    af mTlsVersion;
    long mCallStart = -1;
    long mDnsStart = -1;
    long mDnsEnd = -1;
    long mConnectStart = -1;
    long mConnectEnd = -1;
    long mSslStart = -1;
    long mSslEnd = -1;
    long mRequestHeadersStart = -1;
    long mRequestHeadersEnd = -1;
    long mRequestBodyStart = -1;
    long mRequestBodyEnd = -1;
    long mResponseHeadersStart = -1;
    long mResponseHeadersEnd = -1;
    long mResponseBodyStart = -1;
    long mResponseBodyEnd = -1;
    long mCallEnd = -1;
    long mConnectionAcquired = -1;
    long mDispatchTiming = -1;
    List<Pair<InetSocketAddress, Integer>> mConnectAttemptsList = new ArrayList();
    Proxy.Type mProxyType = Proxy.Type.DIRECT;
    HandshakeType mHandShakeType = HandshakeType.HANDSHAKE_UNKNOWN;
    long mRequestBodyBytes = 0;
    int mHttpCode = -1;
    long mResponseBodyBytes = 0;
    y mProtocol = null;
    boolean mIsFromCache = false;
    boolean mIsFromNetwork = false;
    String mRemoteIp = "";
    String mContentType = "";
    int mRedirectTimes = 0;
    List<RedirectInfo> mRedirectInfoList = new ArrayList();
    LoadState mLoadState = LoadState.IDLE;
    String mMethod = "";
    int mNetError = -1;
    Status mStatus = Status.UNKNOWN;
    String mOriginUrl = "";
    boolean mDispatched = false;
    boolean mHostReplaceMaped = false;
    int mHostReplaceMapSize = 0;
    DnsResult.Source mDnsSource = DnsResult.Source.UNKNOWN;
    CopyOnWriteArrayList<String> mAddressList = new CopyOnWriteArrayList<>();
    String mDnsHost = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3RequestLog$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source;
        static final /* synthetic */ int[] $SwitchMap$okhttp3$Protocol;

        static {
            int[] iArr = new int[y.values().length];
            $SwitchMap$okhttp3$Protocol = iArr;
            try {
                iArr[y.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$okhttp3$Protocol[y.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$okhttp3$Protocol[y.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$okhttp3$Protocol[y.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$okhttp3$Protocol[y.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[DnsResult.Source.values().length];
            $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source = iArr2;
            try {
                iArr2[DnsResult.Source.HTTPDNS_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.LOCALDNS_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.HTTPDNS_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.LOCALDNS_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.HTTPDNS_STALE_CACHE.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.HARDCODE_IPS.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[DnsResult.Source.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private String constructRequestLog(Context context) {
        String str;
        TTNetDnsSource tTNetDnsSource;
        TTNetDnsCacheSource tTNetDnsCacheSource;
        boolean z;
        InetAddress inetAddress;
        Uri parse;
        String str2 = ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String tncAbTest = URLDispatcher.inst().getTncAbTest();
            if (!TextUtils.isEmpty(tncAbTest)) {
                String[] split = tncAbTest.split(",");
                JSONArray jSONArray = new JSONArray();
                for (String str3 : split) {
                    if (!TextUtils.isEmpty(str3)) {
                        jSONArray.put(str3);
                    }
                }
                jSONObject2.put("hit", jSONArray);
            }
            jSONObject.put("ab_test", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("load_state", this.mLoadState.ordinal());
            jSONObject3.put("method", this.mMethod);
            jSONObject3.put("is_pending", this.mStatus == Status.IO_PENDING);
            jSONObject3.put("status", this.mStatus);
            if (this.mStatus != Status.SUCCESS) {
                jSONObject3.put("net_error", this.mNetError);
            }
            jSONObject3.put("origin_url", this.mOriginUrl);
            jSONObject3.put("redirect_times", this.mRedirectTimes);
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            Iterator<RedirectInfo> it = this.mRedirectInfoList.iterator();
            while (it.hasNext()) {
                Iterator<RedirectInfo> it2 = it;
                RedirectInfo redirectInfo = (RedirectInfo) ZeusTransformUtils.preCheckCast(it.next(), RedirectInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                JSONObject jSONObject4 = new JSONObject();
                String str4 = str2;
                jSONObject4.put("code", redirectInfo.mCode);
                jSONObject4.put("method", redirectInfo.mMethod);
                jSONObject4.put("url", redirectInfo.mUrl);
                jSONObject4.put("internal", redirectInfo.mInternal);
                jSONArray2.put(jSONObject4);
                if (redirectInfo.mUrl != null && (parse = Uri.parse(redirectInfo.mUrl)) != null && !TextUtils.isEmpty(parse.getScheme()) && !TextUtils.isEmpty(parse.getHost())) {
                    jSONArray3.put(parse.getScheme() + "://" + parse.getHost());
                }
                it = it2;
                str2 = str4;
            }
            String str5 = str2;
            jSONObject3.put("redirect_info", jSONArray2);
            jSONObject3.put("redirecting_list", jSONArray3);
            jSONObject3.put("dispatched", this.mDispatched);
            jSONObject.put("base", jSONObject3);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("code", this.mHttpCode);
            jSONObject5.put("connection_info", transProtocolToEnum(this.mProtocol).mValue);
            s sVar = this.mRequestHeaders;
            jSONObject5.put(StreamTrafficObservable.STREAM_SENTBYTES, this.mRequestBodyBytes + (sVar != null ? sVar.c() : 0L));
            s sVar2 = this.mResponseHeaders;
            jSONObject5.put(StreamTrafficObservable.STREAM_RECEIVEDBYTES, this.mResponseBodyBytes + (sVar2 != null ? sVar2.c() : 0L));
            jSONObject5.put("cached", this.mIsFromCache);
            jSONObject5.put("network_accessed", this.mIsFromNetwork);
            jSONObject5.put("via_proxy", this.mProxyType != Proxy.Type.DIRECT);
            jSONObject.put("response", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            if (this.mResponseHeaders != null) {
                for (int i = 0; i < this.mResponseHeaders.a(); i++) {
                    String a = this.mResponseHeaders.a(i);
                    String b = this.mResponseHeaders.b(i);
                    if (!TextUtils.isEmpty(a) && a.startsWith("x-tt-") && !TextUtils.isEmpty(b)) {
                        jSONObject6.put(a, b);
                    }
                }
                String a2 = this.mResponseHeaders.a("tt-idc-switch");
                if (!TextUtils.isEmpty(a2)) {
                    jSONObject6.put("tt-idc-switch", a2);
                }
                str = this.mResponseHeaders.a("server-timing");
                if (!TextUtils.isEmpty(str)) {
                    jSONObject6.put("server-timing", str);
                }
                jSONObject.put(Api.KEY_HEADER, jSONObject6);
            } else {
                str = "";
            }
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("libcore", "okhttp");
            jSONObject7.put("core_ver", SsOkHttp3Client.OK3_VERSION);
            jSONObject7.put("is_main_process", ProcessUtils.isMainProcessByProcessFlag(context2));
            jSONObject7.put("ttnet_version", "4.0.68.2-tob");
            jSONObject7.put(ICronetClient.KEY_RETRY_ATTEMPTS, -1);
            jSONObject.put("other", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("dns", validateAndSetDuration(this.mDnsEnd, this.mDnsStart));
            jSONObject9.put("tcp", validateAndSetDuration(this.mSslStart, this.mConnectStart));
            jSONObject9.put("ssl", validateAndSetDuration(this.mSslEnd, this.mSslStart));
            jSONObject9.put("send", validateAndSetDuration(this.mRequestHeadersEnd, this.mRequestHeadersStart) + validateAndSetDuration(this.mRequestBodyEnd, this.mRequestBodyStart));
            long validateAndSetDuration = validateAndSetDuration(this.mResponseHeadersEnd, this.mRequestHeadersEnd);
            jSONObject9.put(ICronetClient.KEY_TTFB, validateAndSetDuration);
            jSONObject9.put("header_recv", validateAndSetDuration(this.mResponseHeadersEnd, this.mResponseHeadersStart));
            jSONObject9.put("body_recv", validateAndSetDuration(this.mResponseBodyEnd, this.mResponseBodyStart));
            jSONObject9.put("dispatch", this.mDispatchTiming);
            getServerTimingInfo(str, jSONObject9, validateAndSetDuration);
            jSONObject8.put("detailed_duration", jSONObject9);
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("start_time", this.mCallStart);
            jSONObject10.put(Api.KEY_DURATION, validateAndSetDuration(this.mCallEnd, this.mCallStart));
            jSONObject10.put("request_sent_time", this.mRequestHeadersStart);
            jSONObject10.put("response_recv_time", this.mResponseHeadersStart);
            jSONObject8.put("request", jSONObject10);
            jSONObject.put("timing", jSONObject8);
            JSONObject jSONObject11 = new JSONObject();
            Socket socket = this.mFinalSocket;
            if (socket != null && (inetAddress = socket.getInetAddress()) != null) {
                AddressFamily addressFamily = AddressFamily.ADDRESS_FAMILY_UNSPECIFIED;
                if (ZeusTransformUtils.instanceOf(inetAddress, Inet4Address.class)) {
                    addressFamily = AddressFamily.ADDRESS_FAMILY_IPV4;
                } else if (ZeusTransformUtils.instanceOf(inetAddress, Inet6Address.class)) {
                    addressFamily = AddressFamily.ADDRESS_FAMILY_IPV6;
                }
                jSONObject11.put("address_family", addressFamily.ordinal());
                jSONObject11.put(ICronetClient.KEY_SOCKET_REUSED, this.mConnectStart == -1 && this.mConnectionAcquired != -1);
                if (inetAddress.getHostAddress() != null) {
                    jSONObject11.put("remote", inetAddress.getHostAddress());
                }
            }
            JSONArray jSONArray4 = new JSONArray();
            Iterator<Pair<InetSocketAddress, Integer>> it3 = this.mConnectAttemptsList.iterator();
            while (it3.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it3.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                JSONObject jSONObject12 = new JSONObject();
                jSONObject12.put("address", ((InetSocketAddress) ZeusTransformUtils.preCheckCast(pair.first, InetSocketAddress.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString().substring(1));
                jSONObject12.put("result", pair.second);
                jSONArray4.put(jSONObject12);
            }
            jSONObject11.put("connection_attempts", jSONArray4);
            jSONObject.put("socket", jSONObject11);
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("handshake_type", this.mHandShakeType.ordinal());
            jSONObject13.put("cipher_suite", this.mCipherSuite);
            jSONObject13.put("ssl_version", this.mTlsVersion);
            jSONObject.put("ssl", jSONObject13);
            JSONObject jSONObject14 = new JSONObject();
            JSONArray jSONArray5 = new JSONArray();
            if (this.mHostReplaceMaped) {
                jSONObject14.put("host_replace_map", 1);
                jSONObject14.put("host_replace_map_size", this.mHostReplaceMapSize);
            } else {
                List<DispatchActionInfo> list = this.mDispatchActionChain;
                if (list != null) {
                    Iterator<DispatchActionInfo> it4 = list.iterator();
                    while (it4.hasNext()) {
                        DispatchActionInfo dispatchActionInfo = (DispatchActionInfo) ZeusTransformUtils.preCheckCast(it4.next(), DispatchActionInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        JSONObject jSONObject15 = new JSONObject();
                        if (dispatchActionInfo.mActionHit) {
                            jSONObject15.put("priority", dispatchActionInfo.mPriority);
                            jSONObject15.put("type", dispatchActionInfo.mStrategyType);
                            jSONObject15.put("action_hit", dispatchActionInfo.mActionHit);
                            if (TextUtils.isEmpty(dispatchActionInfo.mDispatchedUrl)) {
                                jSONObject15.put("replace_host", "");
                            } else {
                                Uri parse2 = Uri.parse(dispatchActionInfo.mDispatchedUrl);
                                if (parse2.getHost() != null) {
                                    jSONObject15.put("replace_host", parse2.getHost());
                                }
                            }
                            jSONObject15.put("feedback", dispatchActionInfo.mNeedFeedBack);
                            if (dispatchActionInfo.mRuleid > 0) {
                                jSONObject15.put("rule_id", dispatchActionInfo.mRuleid);
                            }
                            if (!TextUtils.isEmpty(dispatchActionInfo.mServiceName)) {
                                jSONObject15.put("service_name", dispatchActionInfo.mServiceName);
                            }
                            jSONArray5.put(jSONObject15);
                        }
                    }
                }
                jSONObject14.put("action_info", jSONArray5);
                jSONObject14.put("empty_action", URLDispatcher.inst().isDispatchActionsEmpty());
                jSONObject14.put("host_replace_map", 0);
            }
            jSONObject14.put(str5, URLDispatcher.inst().getTncUpdateSource());
            jSONObject14.put("update_time", URLDispatcher.inst().getTncUpdateTime());
            jSONObject14.put("epoch", URLDispatcher.inst().getEpoch());
            jSONObject.put("url_dispatch", jSONObject14);
            if (!TextUtils.isEmpty(URLDispatcher.inst().getTncEtag())) {
                jSONObject.put("tt_tnc_etag", URLDispatcher.inst().getTncEtag());
            }
            JSONObject jSONObject16 = new JSONObject();
            JSONArray jSONArray6 = new JSONArray();
            Iterator<String> it5 = this.mAddressList.iterator();
            while (it5.hasNext()) {
                jSONArray6.put((String) ZeusTransformUtils.preCheckCast(it5.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            jSONObject16.put("address_list", jSONArray6);
            jSONObject16.put("httpdns_prefer", HttpDns.getService().isHttpDnsPrefer());
            TTNetDnsSource tTNetDnsSource2 = TTNetDnsSource.NOT_SET;
            TTNetDnsCacheSource tTNetDnsCacheSource2 = TTNetDnsCacheSource.UNKNOWN;
            switch (AnonymousClass1.$SwitchMap$com$bytedance$frameworks$baselib$network$http$ok3$impl$httpdns$DnsResult$Source[this.mDnsSource.ordinal()]) {
                case 1:
                    tTNetDnsSource = TTNetDnsSource.SERVE_FROM_CACHE;
                    tTNetDnsCacheSource = TTNetDnsCacheSource.SOURCE_HTTPDNS;
                    tTNetDnsCacheSource2 = tTNetDnsCacheSource;
                    tTNetDnsSource2 = tTNetDnsSource;
                    z = false;
                    break;
                case 2:
                    tTNetDnsSource = TTNetDnsSource.SERVE_FROM_CACHE;
                    tTNetDnsCacheSource = TTNetDnsCacheSource.SOURCE_PROC;
                    tTNetDnsCacheSource2 = tTNetDnsCacheSource;
                    tTNetDnsSource2 = tTNetDnsSource;
                    z = false;
                    break;
                case 3:
                    tTNetDnsSource = TTNetDnsSource.SERVE_FROM_HTTP_DNS_JOB;
                    tTNetDnsSource2 = tTNetDnsSource;
                    z = false;
                    break;
                case 4:
                    tTNetDnsSource = TTNetDnsSource.SERVE_FROM_PROC_DNS_JOB;
                    tTNetDnsSource2 = tTNetDnsSource;
                    z = false;
                    break;
                case 5:
                    tTNetDnsSource2 = TTNetDnsSource.SERVE_FROM_CACHE;
                    tTNetDnsCacheSource2 = TTNetDnsCacheSource.SOURCE_HTTPDNS;
                    z = true;
                    break;
                case 6:
                    tTNetDnsSource = TTNetDnsSource.SERVE_FROM_HARDCODE_HOSTS;
                    tTNetDnsSource2 = tTNetDnsSource;
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
            jSONObject16.put(str5, tTNetDnsSource2.mValue);
            jSONObject16.put("cache_source", tTNetDnsCacheSource2.mValue);
            jSONObject16.put("from_stale_cache", z);
            jSONObject.put("dns", jSONObject16);
            OkHttp3DnsParserInterceptor.inst().removeOkhttpRequestLog(this.mDnsHost, this);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fc, code lost:
    
        if (r17 > r3) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0144, code lost:
    
        r3 = r17 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0142, code lost:
    
        if (r17 > r3) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void getServerTimingInfo(java.lang.String r15, org.json.JSONObject r16, long r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3RequestLog.getServerTimingInfo(java.lang.String, org.json.JSONObject, long):void");
    }

    private static ConnectionInfo transProtocolToEnum(y yVar) {
        if (yVar == null) {
            return ConnectionInfo.CONNECTION_INFO_UNKNOWN;
        }
        int i = AnonymousClass1.$SwitchMap$okhttp3$Protocol[yVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? ConnectionInfo.CONNECTION_INFO_UNKNOWN : ConnectionInfo.CONNECTION_INFO_QUIC_UNKNOWN_VERSION : ConnectionInfo.CONNECTION_INFO_DEPRECATED_SPDY3 : ConnectionInfo.CONNECTION_INFO_HTTP2 : ConnectionInfo.CONNECTION_INFO_HTTP1_1 : ConnectionInfo.CONNECTION_INFO_HTTP1_0;
    }

    private static long validateAndGetServerTiming(String str) {
        String[] split = str.split("=");
        if (split.length != 2) {
            return -1L;
        }
        try {
            long parseLong = Long.parseLong(split[1]);
            if (parseLong < 0) {
                return -1L;
            }
            return parseLong;
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static long validateAndSetDuration(long j, long j2) {
        if (j2 == -1 || j == -1) {
            return -1L;
        }
        return j - j2;
    }

    public void setRequestInfo(BaseHttpRequestInfo baseHttpRequestInfo, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        baseHttpRequestInfo.remoteIp = this.mRemoteIp;
        baseHttpRequestInfo.dnsTime = validateAndSetDuration(this.mDnsEnd, this.mDnsStart);
        baseHttpRequestInfo.connectTime = validateAndSetDuration(this.mSslStart, this.mConnectStart);
        baseHttpRequestInfo.sslTime = validateAndSetDuration(this.mSslEnd, this.mSslStart);
        baseHttpRequestInfo.sendTime = validateAndSetDuration(this.mRequestHeadersEnd, this.mRequestHeadersStart) + validateAndSetDuration(this.mRequestBodyEnd, this.mRequestBodyStart);
        baseHttpRequestInfo.pushTime = -1L;
        baseHttpRequestInfo.receiveTime = validateAndSetDuration(this.mResponseHeadersEnd, this.mRequestHeadersEnd);
        baseHttpRequestInfo.isSocketReused = this.mConnectStart == -1 && this.mConnectionAcquired != -1;
        baseHttpRequestInfo.ttfbMs = -1L;
        baseHttpRequestInfo.totalTime = validateAndSetDuration(this.mCallEnd, this.mCallStart);
        baseHttpRequestInfo.sentByteCount = this.mRequestBodyBytes;
        baseHttpRequestInfo.receivedByteCount = this.mResponseBodyBytes;
        baseHttpRequestInfo.requestLog = constructRequestLog(context2);
        baseHttpRequestInfo.retryAttempts = -1L;
        s sVar = this.mRequestHeaders;
        if (sVar != null) {
            baseHttpRequestInfo.requestHeaders = sVar.toString();
            baseHttpRequestInfo.sentByteCount += this.mRequestHeaders.c();
        }
        s sVar2 = this.mResponseHeaders;
        if (sVar2 != null) {
            baseHttpRequestInfo.responseHeaders = sVar2.toString();
            baseHttpRequestInfo.receivedByteCount += this.mResponseHeaders.c();
        }
        baseHttpRequestInfo.contentType = this.mContentType;
        baseHttpRequestInfo.nativePostTaskStartTime = -1L;
        baseHttpRequestInfo.nativeRequestStartTime = -1L;
        baseHttpRequestInfo.nativeWaitContext = -1L;
    }
}
