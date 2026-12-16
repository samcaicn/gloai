package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.client.Request;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExecutorCallAdapterFactory extends CallAdapter.Factory {
    final Executor callbackExecutor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExecutorCallAdapterFactory(Executor executor) {
        this.callbackExecutor = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    public CallAdapter<Call<?>> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (getRawType(type2) != Call.class) {
            return null;
        }
        return new CallAdapter<Call<?>>(this, Utils.getCallResponseType(type2)) { // from class: com.bytedance.retrofit2.ExecutorCallAdapterFactory.1
            final /* synthetic */ ExecutorCallAdapterFactory this$0;
            final /* synthetic */ Type val$responseType;

            {
                Type type3 = (Type) ZeusTransformUtils.wrapperContextForParams(r4, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$responseType = type3;
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            /* renamed from: adapt, reason: avoid collision after fix types in other method */
            public /* synthetic */ Call<?> adapt2(Call call) {
                return adapt((Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            public Type responseType() {
                return this.val$responseType;
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            public <R> Call<?> adapt(Call<R> call) {
                return new ExecutorCallbackCall(this.this$0.callbackExecutor, (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ExecutorCallbackCall<T> implements Call<T>, IMetricsCollect {
        final Executor callbackExecutor;
        final Call<T> delegate;

        ExecutorCallbackCall(Executor executor, Call<T> call) {
            Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Call<T> call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.callbackExecutor = executor2;
            this.delegate = call2;
        }

        @Override // com.bytedance.retrofit2.Call
        public void enqueue(Callback<T> callback) {
            Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Objects.requireNonNull(callback2, "callback == null");
            this.delegate.enqueue(new ExpandCallback<T>(this, callback2) { // from class: com.bytedance.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1
                final /* synthetic */ ExecutorCallbackCall this$0;
                final /* synthetic */ Callback val$callback;

                {
                    Callback callback3 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$callback = callback3;
                }

                @Override // com.bytedance.retrofit2.ExpandCallback
                public void onAsyncPreRequest(RequestBuilder requestBuilder) {
                    if (ZeusTransformUtils.instanceOf(this.val$callback, ExpandCallback.class)) {
                        ((ExpandCallback) ZeusTransformUtils.preCheckCast(this.val$callback, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onAsyncPreRequest(requestBuilder);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public void onResponse(Call<T> call, final SsResponse<T> ssResponse) {
                    this.this$0.callbackExecutor.execute(new Runnable() { // from class: com.bytedance.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnonymousClass1.this.this$0.delegate.isCanceled()) {
                                AnonymousClass1.this.val$callback.onFailure(AnonymousClass1.this.this$0, new IOException("Canceled"));
                            } else {
                                AnonymousClass1.this.val$callback.onResponse(AnonymousClass1.this.this$0, ssResponse);
                            }
                        }
                    });
                }

                @Override // com.bytedance.retrofit2.ExpandCallback
                public void onAsyncResponse(Call<T> call, SsResponse<T> ssResponse) {
                    Call<T> call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (ZeusTransformUtils.instanceOf(this.val$callback, ExpandCallback.class)) {
                        ((ExpandCallback) ZeusTransformUtils.preCheckCast(this.val$callback, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onAsyncResponse(call2, ssResponse);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public void onFailure(Call<T> call, final Throwable th) {
                    this.this$0.callbackExecutor.execute(new Runnable() { // from class: com.bytedance.retrofit2.ExecutorCallAdapterFactory.ExecutorCallbackCall.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1.this.val$callback.onFailure(AnonymousClass1.this.this$0, th);
                        }
                    });
                }
            });
        }

        @Override // com.bytedance.retrofit2.Call
        public boolean isExecuted() {
            return this.delegate.isExecuted();
        }

        @Override // com.bytedance.retrofit2.Call
        public SsResponse execute() throws Exception {
            return this.delegate.execute();
        }

        @Override // com.bytedance.retrofit2.Call
        public void cancel() {
            this.delegate.cancel();
        }

        @Override // com.bytedance.retrofit2.Call
        public boolean isCanceled() {
            return this.delegate.isCanceled();
        }

        @Override // com.bytedance.retrofit2.Call
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Call<T> m65clone() {
            return new ExecutorCallbackCall(this.callbackExecutor, this.delegate.m65clone());
        }

        @Override // com.bytedance.retrofit2.Call
        public Request request() {
            return this.delegate.request();
        }

        @Override // com.bytedance.retrofit2.IMetricsCollect
        public void doCollect() {
            if (ZeusTransformUtils.instanceOf(this.delegate, IMetricsCollect.class)) {
                ((IMetricsCollect) ZeusTransformUtils.preCheckCast(this.delegate, IMetricsCollect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doCollect();
            }
        }

        public boolean setThrottleNetSpeed(long j) {
            if (ZeusTransformUtils.instanceOf(this.delegate, SsHttpCall.class)) {
                return ((SsHttpCall) ZeusTransformUtils.preCheckCast(this.delegate, SsHttpCall.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setThrottleNetSpeed(j);
            }
            return false;
        }
    }
}
