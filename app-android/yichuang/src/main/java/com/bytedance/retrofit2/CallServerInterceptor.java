package com.bytedance.retrofit2;

import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CallServerInterceptor<T> implements IMetricsCollect, IRequestInfo, Interceptor {
    private volatile boolean mCanceled;
    private Throwable mCreationFailure;
    private volatile boolean mExecuted;
    private Request mOriginalRequest;
    private volatile SsCall mRawCall;
    private final ServiceMethod<T> mServiceMethod;
    private volatile long mThrottleNetSpeed;

    public CallServerInterceptor(ServiceMethod<T> serviceMethod) {
        this.mServiceMethod = serviceMethod;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Response response;
        Response putCacheResponse;
        Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RetrofitMetrics metrics = chain2.metrics();
        if (metrics != null) {
            metrics.callServerInterceptorTime = System.currentTimeMillis();
        }
        Long valueOf = Long.valueOf(SystemClock.uptimeMillis());
        this.mOriginalRequest = chain2.request();
        synchronized (this) {
            if (this.mExecuted) {
                throw new IllegalStateException("Already executed.");
            }
            this.mExecuted = true;
        }
        Throwable th = this.mCreationFailure;
        if (th != null) {
            if (ZeusTransformUtils.instanceOf(th, IOException.class)) {
                throw ((IOException) ZeusTransformUtils.preCheckCast(this.mCreationFailure, IOException.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            throw new Exception(this.mCreationFailure);
        }
        this.mOriginalRequest.setMetrics(metrics);
        if (this.mServiceMethod.cacheServer != null) {
            if (metrics != null) {
                metrics.requestInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - valueOf.longValue()));
            }
            response = this.mServiceMethod.cacheServer.getCacheResponse(this.mOriginalRequest);
        } else {
            response = null;
        }
        if (response == null) {
            try {
                this.mRawCall = createRawCall(null, this.mOriginalRequest);
                if (this.mThrottleNetSpeed > 0) {
                    this.mRawCall.setThrottleNetSpeed(this.mThrottleNetSpeed);
                }
                if (this.mCanceled) {
                    this.mRawCall.cancel();
                }
                if (metrics != null) {
                    metrics.requestInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - valueOf.longValue()));
                }
                response = executeCall(this.mRawCall, metrics);
                if (this.mServiceMethod.cacheServer != null && (putCacheResponse = this.mServiceMethod.cacheServer.putCacheResponse(this.mOriginalRequest, response)) != null) {
                    response = putCacheResponse;
                }
            } catch (IOException e) {
                e = e;
                this.mCreationFailure = e;
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                this.mCreationFailure = e;
                throw e;
            } catch (Throwable th2) {
                this.mCreationFailure = th2;
                if (ZeusTransformUtils.instanceOf(th2, Exception.class)) {
                    throw ((Exception) ZeusTransformUtils.preCheckCast(th2, Exception.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                throw new Exception(th2);
            }
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        SsResponse<T> parseResponse = parseResponse(response, metrics);
        if (metrics != null) {
            metrics.responseInterceptDuration.put("CallServerInterceptor", Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
        }
        return parseResponse;
    }

    private SsCall createRawCall(ExpandCallback expandCallback, Request request) throws IOException {
        return this.mServiceMethod.clientProvider.get().newSsCall(request);
    }

    private Response executeCall(SsCall ssCall, RetrofitMetrics retrofitMetrics) throws IOException {
        SsCall ssCall2 = (SsCall) ZeusTransformUtils.wrapperContextForParams(ssCall, SsCall.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (retrofitMetrics != null) {
            retrofitMetrics.executeCallStartTime = SystemClock.uptimeMillis();
        }
        return ssCall2.execute();
    }

    SsResponse<T> parseResponse(Response response, RetrofitMetrics retrofitMetrics) throws IOException {
        if (response == null) {
            throw new IOException("SsResponse is null");
        }
        TypedInput body = response.getBody();
        int status = response.getStatus();
        if (status < 200 || status >= 300) {
            return SsResponse.error(body, response);
        }
        if (status == 204 || status == 205) {
            return SsResponse.success(null, response);
        }
        if (retrofitMetrics != null) {
            try {
                retrofitMetrics.toResponseStartTime = SystemClock.uptimeMillis();
            } catch (RuntimeException e) {
                throw e;
            }
        }
        T response2 = this.mServiceMethod.toResponse(body);
        if (retrofitMetrics != null) {
            retrofitMetrics.toResponseEndTime = SystemClock.uptimeMillis();
        }
        return SsResponse.success(response2, response);
    }

    public Request request() {
        return this.mOriginalRequest;
    }

    public synchronized boolean isExecuted() {
        return this.mExecuted;
    }

    public synchronized void resetExecuted() {
        this.mExecuted = false;
    }

    public void cancel() {
        this.mCanceled = true;
        if (this.mRawCall != null) {
            this.mRawCall.cancel();
        }
    }

    public boolean setThrottleNetSpeed(long j) {
        this.mThrottleNetSpeed = j;
        if (this.mRawCall != null) {
            return this.mRawCall.setThrottleNetSpeed(j);
        }
        return false;
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }

    @Override // com.bytedance.retrofit2.IMetricsCollect
    public void doCollect() {
        if (ZeusTransformUtils.instanceOf(this.mRawCall, IMetricsCollect.class)) {
            ((IMetricsCollect) ZeusTransformUtils.preCheckCast(this.mRawCall, IMetricsCollect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doCollect();
        }
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        if (!ZeusTransformUtils.instanceOf(this.mRawCall, IRequestInfo.class)) {
            return null;
        }
        ((IRequestInfo) ZeusTransformUtils.preCheckCast(this.mRawCall, IRequestInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRequestInfo();
        return null;
    }
}
