package com.bytedance.retrofit2;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.RealInterceptorChain;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SsHttpCall<T> implements Call<T>, IMetricsCollect, IRequestInfo {
    private static IHttpCallThrottleControl sThrottleControl;
    private long appCallTime;
    private final Object[] args;
    private final CallServerInterceptor callServerInterceptor;
    private Request originalRequest;
    private Throwable preBuildURLException;
    private final ServiceMethod<T> serviceMethod;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IHttpCallThrottleControl {
        int getDelayTimeByApp(String str);

        boolean isAppDelayHandleEnable();

        boolean isInAppDelayBlackList(String str);

        boolean isInAppDelayWhiteList(String str);

        boolean shouldBeDelayedByApp(String str);
    }

    public static void setThrottleControl(IHttpCallThrottleControl iHttpCallThrottleControl) {
        sThrottleControl = (IHttpCallThrottleControl) ZeusTransformUtils.wrapperContextForParams(iHttpCallThrottleControl, IHttpCallThrottleControl.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SsHttpCall(ServiceMethod<T> serviceMethod, Object[] objArr) {
        this.serviceMethod = serviceMethod;
        this.args = objArr;
        this.callServerInterceptor = new CallServerInterceptor(serviceMethod);
    }

    @Override // com.bytedance.retrofit2.Call
    public SsResponse<T> execute() throws Exception {
        Request request;
        RetrofitMetrics retrofitMetrics = this.serviceMethod.getRetrofitMetrics();
        retrofitMetrics.executeTime = SystemClock.uptimeMillis();
        this.appCallTime = System.currentTimeMillis();
        retrofitMetrics.toRequestStartTime = SystemClock.uptimeMillis();
        this.originalRequest = this.serviceMethod.toRequest(null, this.args);
        retrofitMetrics.toRequestEndTime = SystemClock.uptimeMillis();
        if (sThrottleControl != null && (request = this.originalRequest) != null && !TextUtils.isEmpty(request.getPath()) && sThrottleControl.shouldBeDelayedByApp(this.originalRequest.getPath())) {
            Thread.sleep(sThrottleControl.getDelayTimeByApp(this.originalRequest.getPath()));
        }
        return getResponseWithInterceptorChain();
    }

    @Override // com.bytedance.retrofit2.Call
    public void enqueue(Callback<T> callback) {
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RetrofitMetrics retrofitMetrics = this.serviceMethod.getRetrofitMetrics();
        retrofitMetrics.enqueueTime = SystemClock.uptimeMillis();
        this.appCallTime = System.currentTimeMillis();
        Objects.requireNonNull(callback2, "callback == null");
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null && callServerInterceptor.isExecuted()) {
            throw new IllegalStateException("Already executed.");
        }
        Executor executor = this.serviceMethod.httpExecutor;
        ExpandCallback expandCallback = ZeusTransformUtils.instanceOf(callback2, ExpandCallback.class) ? (ExpandCallback) ZeusTransformUtils.preCheckCast(callback2, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        SsRunnable ssRunnable = new SsRunnable(this, retrofitMetrics, expandCallback, callback2) { // from class: com.bytedance.retrofit2.SsHttpCall.1
            final /* synthetic */ SsHttpCall this$0;
            final /* synthetic */ Callback val$callback;
            final /* synthetic */ ExpandCallback val$expandCallback;
            final /* synthetic */ RetrofitMetrics val$metrics;

            {
                ExpandCallback expandCallback2 = (ExpandCallback) ZeusTransformUtils.wrapperContextForParams(expandCallback, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Callback callback3 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$expandCallback = expandCallback2;
                this.val$callback = callback3;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (this.this$0.preBuildURLException == null) {
                        if (this.this$0.originalRequest == null) {
                            this.val$metrics.toRequestStartTime = SystemClock.uptimeMillis();
                            SsHttpCall ssHttpCall = this.this$0;
                            ssHttpCall.originalRequest = ssHttpCall.serviceMethod.toRequest(this.val$expandCallback, this.this$0.args);
                            this.val$metrics.toRequestEndTime = SystemClock.uptimeMillis();
                        }
                        callSuccess(this.this$0.getResponseWithInterceptorChain());
                        return;
                    }
                    throw this.this$0.preBuildURLException;
                } catch (Throwable th) {
                    callFailure(th);
                }
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public int priority() {
                return this.this$0.serviceMethod.priorityLevel;
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public boolean isStreaming() {
                return this.this$0.serviceMethod.isResponseStreaming;
            }

            @Override // com.bytedance.retrofit2.SsRunnable
            public int getRequestDelayTime() {
                if (SsHttpCall.sThrottleControl != null) {
                    try {
                        if (this.this$0.originalRequest != null && !TextUtils.isEmpty(this.this$0.originalRequest.getPath()) && SsHttpCall.sThrottleControl.shouldBeDelayedByApp(this.this$0.originalRequest.getPath())) {
                            return SsHttpCall.sThrottleControl.getDelayTimeByApp(this.this$0.originalRequest.getPath());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return 0;
            }

            private void callFailure(Throwable th) {
                try {
                    this.val$callback.onFailure(this.this$0, th);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }

            private void callSuccess(SsResponse<T> ssResponse) {
                try {
                    this.val$callback.onResponse(this.this$0, ssResponse);
                    ExpandCallback expandCallback2 = this.val$expandCallback;
                    if (expandCallback2 != null) {
                        expandCallback2.onAsyncResponse(this.this$0, ssResponse);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        IHttpCallThrottleControl iHttpCallThrottleControl = sThrottleControl;
        if (iHttpCallThrottleControl != null && iHttpCallThrottleControl.isAppDelayHandleEnable()) {
            executor.execute(new SsRunnable(this, expandCallback, executor, ssRunnable) { // from class: com.bytedance.retrofit2.SsHttpCall.2
                final /* synthetic */ SsHttpCall this$0;
                final /* synthetic */ Runnable val$callRequestRunnable;
                final /* synthetic */ Executor val$executor;
                final /* synthetic */ ExpandCallback val$expandCallback;

                @Override // com.bytedance.retrofit2.SsRunnable
                public int getRequestDelayTime() {
                    return 0;
                }

                {
                    ExpandCallback expandCallback2 = (ExpandCallback) ZeusTransformUtils.wrapperContextForParams(expandCallback, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Runnable runnable = (Runnable) ZeusTransformUtils.wrapperContextForParams(ssRunnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$expandCallback = expandCallback2;
                    this.val$executor = executor2;
                    this.val$callRequestRunnable = runnable;
                }

                @Override // com.bytedance.retrofit2.SsRunnable
                public int priority() {
                    return this.this$0.serviceMethod.priorityLevel;
                }

                @Override // com.bytedance.retrofit2.SsRunnable
                public boolean isStreaming() {
                    return this.this$0.serviceMethod.isResponseStreaming;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (this.this$0.originalRequest == null) {
                            RetrofitMetrics retrofitMetrics2 = this.this$0.serviceMethod.getRetrofitMetrics();
                            retrofitMetrics2.toRequestStartTime = SystemClock.uptimeMillis();
                            SsHttpCall ssHttpCall = this.this$0;
                            ssHttpCall.originalRequest = ssHttpCall.serviceMethod.toRequest(this.val$expandCallback, this.this$0.args);
                            retrofitMetrics2.toRequestEndTime = SystemClock.uptimeMillis();
                        }
                    } catch (Throwable th) {
                        this.this$0.preBuildURLException = th;
                    }
                    this.val$executor.execute(this.val$callRequestRunnable);
                }
            });
        } else {
            executor.execute(ssRunnable);
        }
    }

    @Override // com.bytedance.retrofit2.Call
    public synchronized boolean isExecuted() {
        boolean z;
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            z = callServerInterceptor.isExecuted();
        }
        return z;
    }

    @Override // com.bytedance.retrofit2.Call
    public void cancel() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            callServerInterceptor.cancel();
        }
    }

    @Override // com.bytedance.retrofit2.Call
    public boolean isCanceled() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        return callServerInterceptor != null && callServerInterceptor.isCanceled();
    }

    @Override // com.bytedance.retrofit2.Call
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SsHttpCall<T> m66clone() {
        return new SsHttpCall<>(this.serviceMethod, this.args);
    }

    @Override // com.bytedance.retrofit2.Call
    public Request request() {
        Request request;
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null && (request = callServerInterceptor.request()) != null) {
            return request;
        }
        if (this.originalRequest == null) {
            try {
                RetrofitMetrics retrofitMetrics = this.serviceMethod.getRetrofitMetrics();
                retrofitMetrics.toRequestStartTime = SystemClock.uptimeMillis();
                this.originalRequest = this.serviceMethod.toRequest(null, this.args);
                retrofitMetrics.toRequestEndTime = SystemClock.uptimeMillis();
            } catch (IOException e) {
                throw new RuntimeException("Unable to create request.", e);
            } catch (RuntimeException e2) {
                throw e2;
            }
        }
        return this.originalRequest;
    }

    @Override // com.bytedance.retrofit2.IMetricsCollect
    public void doCollect() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            callServerInterceptor.doCollect();
        }
    }

    @Override // com.bytedance.retrofit2.IRequestInfo
    public Object getRequestInfo() {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            return callServerInterceptor.getRequestInfo();
        }
        return null;
    }

    public T toResponseBody(TypedInput typedInput) throws IOException {
        return this.serviceMethod.toResponse((TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public RetrofitMetrics getRetrofitMetrics() {
        return this.serviceMethod.getRetrofitMetrics();
    }

    SsResponse getResponseWithInterceptorChain() throws Exception {
        RetrofitMetrics retrofitMetrics = this.serviceMethod.getRetrofitMetrics();
        retrofitMetrics.responseChainTime = SystemClock.uptimeMillis();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.serviceMethod.interceptors);
        linkedList.add(this.callServerInterceptor);
        retrofitMetrics.appLevelRequestStart = this.appCallTime;
        retrofitMetrics.beforeAllInterceptors = System.currentTimeMillis();
        this.originalRequest.setMetrics(retrofitMetrics);
        SsResponse proceed = new RealInterceptorChain(linkedList, 0, this.originalRequest, this, retrofitMetrics).proceed(this.originalRequest);
        proceed.setRetrofitMetrics(retrofitMetrics);
        return proceed;
    }

    public boolean setThrottleNetSpeed(long j) {
        CallServerInterceptor callServerInterceptor = this.callServerInterceptor;
        if (callServerInterceptor != null) {
            return callServerInterceptor.setThrottleNetSpeed(j);
        }
        return false;
    }
}
