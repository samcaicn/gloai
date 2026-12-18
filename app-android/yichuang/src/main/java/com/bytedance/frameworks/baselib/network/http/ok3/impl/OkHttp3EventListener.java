package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.e_;
import glide.i_;
import glide.p;
import glide.r_;
import glide.y_;
import java.io.IOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3EventListener extends p {
    private final String TAG = OkHttp3EventListener.class.getSimpleName();
    private final OkHttp3RequestLog mOkHttp3RequestLog;
    private final p mOriginEventListener;

    public OkHttp3EventListener(p pVar, OkHttp3RequestLog okHttp3RequestLog) {
        this.mOriginEventListener = pVar;
        this.mOkHttp3RequestLog = okHttp3RequestLog;
    }

    private int convertExceptionToErrorCode(IOException iOException) {
        if (ZeusTransformUtils.instanceOf(iOException, SSLHandshakeException.class)) {
            return -148;
        }
        if (ZeusTransformUtils.instanceOf(iOException, SSLKeyException.class)) {
            return -149;
        }
        if (ZeusTransformUtils.instanceOf(iOException, SSLProtocolException.class)) {
            return -107;
        }
        if (ZeusTransformUtils.instanceOf(iOException, SSLPeerUnverifiedException.class)) {
            return -153;
        }
        if (ZeusTransformUtils.instanceOf(iOException, UnknownHostException.class)) {
            return -105;
        }
        if (ZeusTransformUtils.instanceOf(iOException, ConnectException.class)) {
            return -104;
        }
        if (ZeusTransformUtils.instanceOf(iOException, PortUnreachableException.class)) {
            return -108;
        }
        if (ZeusTransformUtils.instanceOf(iOException, NoRouteToHostException.class)) {
            return -109;
        }
        if (ZeusTransformUtils.instanceOf(iOException, BindException.class)) {
            return -147;
        }
        if (ZeusTransformUtils.instanceOf(iOException, MalformedURLException.class)) {
            return -300;
        }
        if (ZeusTransformUtils.instanceOf(iOException, SocketTimeoutException.class)) {
            return -118;
        }
        return (ZeusTransformUtils.instanceOf(iOException, ProtocolException.class) || ZeusTransformUtils.instanceOf(iOException, HttpRetryException.class) || ZeusTransformUtils.instanceOf(iOException, UnknownServiceException.class) || !"java.io.IOException: Exception in connect".equals(iOException.getMessage())) ? -1 : -15;
    }

    public void callEnd(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.callEnd(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.callEnd(eVar2);
        }
        this.mOkHttp3RequestLog.mCallEnd = System.currentTimeMillis();
        OkHttp3RequestLog okHttp3RequestLog = this.mOkHttp3RequestLog;
        okHttp3RequestLog.mLoadState = LoadState.IDLE;
        okHttp3RequestLog.mStatus = Status.SUCCESS;
    }

    public void callFailed(e eVar, IOException iOException) {
        OkHttp3RequestLog okHttp3RequestLog;
        Status status;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.callFailed(eVar2, iOException);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.callFailed(eVar2, iOException);
        }
        this.mOkHttp3RequestLog.mCallEnd = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mLoadState = LoadState.IDLE;
        if ("Canceled".equals(iOException.getMessage())) {
            okHttp3RequestLog = this.mOkHttp3RequestLog;
            status = Status.CANCELED;
        } else {
            okHttp3RequestLog = this.mOkHttp3RequestLog;
            status = Status.FAILED;
        }
        okHttp3RequestLog.mStatus = status;
        this.mOkHttp3RequestLog.mNetError = convertExceptionToErrorCode(iOException);
    }

    public void callStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.callStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.callStart(eVar2);
        }
        this.mOkHttp3RequestLog.mCallStart = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mStatus = Status.IO_PENDING;
    }

    public void connectEnd(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, y yVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.connectEnd(eVar2, inetSocketAddress, proxy, yVar);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.connectEnd(eVar2, inetSocketAddress, proxy, yVar);
        }
        this.mOkHttp3RequestLog.mConnectEnd = System.currentTimeMillis();
        if (proxy != null) {
            this.mOkHttp3RequestLog.mProxyType = proxy.type();
        }
    }

    public void connectFailed(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, y yVar, IOException iOException) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.connectFailed(eVar2, inetSocketAddress, proxy, yVar, iOException);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.connectFailed(eVar2, inetSocketAddress, proxy, yVar, iOException);
        }
        if (inetSocketAddress != null) {
            this.mOkHttp3RequestLog.mConnectAttemptsList.add(new Pair<>(inetSocketAddress, Integer.valueOf(convertExceptionToErrorCode(iOException))));
        }
    }

    public void connectStart(e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.connectStart(eVar2, inetSocketAddress, proxy);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.connectStart(eVar2, inetSocketAddress, proxy);
        }
        this.mOkHttp3RequestLog.mConnectStart = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mLoadState = LoadState.CONNECTING;
    }

    public void connectionAcquired(e eVar, i iVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.connectionAcquired(eVar2, iVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.connectionAcquired(eVar2, iVar2);
        }
        if (iVar2 != null) {
            if (iVar2.b() != null && iVar2.b().getInetAddress() != null && iVar2.b().getInetAddress().getHostAddress() != null) {
                this.mOkHttp3RequestLog.mRemoteIp = iVar2.b().getInetAddress().getHostAddress();
            }
            this.mOkHttp3RequestLog.mFinalSocket = iVar2.b();
        }
        this.mOkHttp3RequestLog.mConnectionAcquired = System.currentTimeMillis();
    }

    public void connectionReleased(e eVar, i iVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.connectionReleased(eVar2, iVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.connectionReleased(eVar2, iVar2);
        }
    }

    public void dnsEnd(e eVar, String str, List<InetAddress> list) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.dnsEnd(eVar2, str, list2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.dnsEnd(eVar2, str, list2);
        }
        this.mOkHttp3RequestLog.mDnsEnd = System.currentTimeMillis();
    }

    public void dnsStart(e eVar, String str) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.dnsStart(eVar2, str);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.dnsStart(eVar2, str);
        }
        this.mOkHttp3RequestLog.mDnsStart = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mLoadState = LoadState.RESOLVING_HOST;
    }

    public void requestBodyEnd(e eVar, long j) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.requestBodyEnd(eVar2, j);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.requestBodyEnd(eVar2, j);
        }
        this.mOkHttp3RequestLog.mRequestBodyEnd = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mRequestBodyBytes = j;
    }

    public void requestBodyStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.requestBodyStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.requestBodyStart(eVar2);
        }
        this.mOkHttp3RequestLog.mRequestBodyStart = System.currentTimeMillis();
    }

    public void requestHeadersEnd(e eVar, aa aaVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.requestHeadersEnd(eVar2, aaVar);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.requestHeadersEnd(eVar2, aaVar);
        }
        this.mOkHttp3RequestLog.mRequestHeadersEnd = System.currentTimeMillis();
        if (aaVar != null) {
            this.mOkHttp3RequestLog.mRequestHeaders = aaVar.c();
        }
        this.mOkHttp3RequestLog.mLoadState = LoadState.WAITING_FOR_RESPONSE;
    }

    public void requestHeadersStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.requestHeadersStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.requestHeadersStart(eVar2);
        }
        OkHttp3RequestLog okHttp3RequestLog = this.mOkHttp3RequestLog;
        okHttp3RequestLog.mLoadState = LoadState.SENDING_REQUEST;
        okHttp3RequestLog.mRequestHeadersStart = System.currentTimeMillis();
    }

    public void responseBodyEnd(e eVar, long j) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.responseBodyEnd(eVar2, j);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.responseBodyEnd(eVar2, j);
        }
        this.mOkHttp3RequestLog.mResponseBodyEnd = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mResponseBodyBytes = j;
    }

    public void responseBodyStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.responseBodyStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.responseBodyStart(eVar2);
        }
        OkHttp3RequestLog okHttp3RequestLog = this.mOkHttp3RequestLog;
        okHttp3RequestLog.mLoadState = LoadState.READING_RESPONSE;
        okHttp3RequestLog.mResponseBodyStart = System.currentTimeMillis();
    }

    public void responseHeadersEnd(e eVar, ac acVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.responseHeadersEnd(eVar2, acVar);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.responseHeadersEnd(eVar2, acVar);
        }
        this.mOkHttp3RequestLog.mResponseHeadersEnd = System.currentTimeMillis();
        OkHttp3RequestLog okHttp3RequestLog = this.mOkHttp3RequestLog;
        okHttp3RequestLog.mHandShakeType = okHttp3RequestLog.mSslEnd != -1 ? HandshakeType.HANDSHAKE_FULL : HandshakeType.HANDSHAKE_RESUME;
        if (acVar == null) {
            return;
        }
        this.mOkHttp3RequestLog.mHttpCode = acVar.c();
        this.mOkHttp3RequestLog.mProtocol = acVar.b();
        if (acVar.f() != null) {
            this.mOkHttp3RequestLog.mTlsVersion = acVar.f().a();
            this.mOkHttp3RequestLog.mCipherSuite = acVar.f().b();
        }
        if (acVar.j()) {
            this.mOkHttp3RequestLog.mRedirectTimes++;
            RedirectInfo redirectInfo = new RedirectInfo();
            redirectInfo.mCode = acVar.c();
            redirectInfo.mMethod = acVar.a().b();
            String a = acVar.a("location");
            if (!TextUtils.isEmpty(a)) {
                redirectInfo.mUrl = a;
            }
            this.mOkHttp3RequestLog.mRedirectInfoList.add(redirectInfo);
        }
        if (acVar.d()) {
            String a2 = acVar.a("content-type");
            if (!TextUtils.isEmpty(a2)) {
                this.mOkHttp3RequestLog.mContentType = a2;
            }
        }
        this.mOkHttp3RequestLog.mResponseHeaders = acVar.g();
    }

    public void responseHeadersStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.responseHeadersStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.responseHeadersStart(eVar2);
        }
        this.mOkHttp3RequestLog.mResponseHeadersStart = System.currentTimeMillis();
    }

    public void secureConnectEnd(e eVar, r rVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.secureConnectEnd(eVar2, rVar);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.secureConnectEnd(eVar2, rVar);
        }
        this.mOkHttp3RequestLog.mSslEnd = System.currentTimeMillis();
    }

    public void secureConnectStart(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.secureConnectStart(eVar2);
        p pVar = this.mOriginEventListener;
        if (pVar != null) {
            pVar.secureConnectStart(eVar2);
        }
        this.mOkHttp3RequestLog.mSslStart = System.currentTimeMillis();
        this.mOkHttp3RequestLog.mLoadState = LoadState.SSL_HANDSHAKE;
    }
}
