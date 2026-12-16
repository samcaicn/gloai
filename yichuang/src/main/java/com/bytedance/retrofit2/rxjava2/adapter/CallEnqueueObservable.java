package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class CallEnqueueObservable<T> extends Observable<SsResponse<T>> {
    private final Call<T> originalCall;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallEnqueueObservable(Call<T> call) {
        this.originalCall = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void subscribeActual(Observer<? super SsResponse<T>> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Call<T> clone = this.originalCall.clone();
        CallCallback callCallback = new CallCallback(clone, observer2);
        observer2.onSubscribe(callCallback);
        clone.enqueue(callCallback);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class CallCallback<T> implements Callback<T>, Disposable {
        private final Call<?> call;
        private final Observer<? super SsResponse<T>> observer;
        boolean terminated;

        CallCallback(Call<?> call, Observer<? super SsResponse<T>> observer) {
            Call<?> call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Observer<? super SsResponse<T>> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.terminated = false;
            this.call = call2;
            this.observer = observer2;
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onResponse(Call<T> call, SsResponse<T> ssResponse) {
            Call call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (call2.isCanceled()) {
                return;
            }
            try {
                this.observer.onNext(ssResponse);
                if (call2.isCanceled()) {
                    return;
                }
                this.terminated = true;
                this.observer.onComplete();
            } catch (Throwable th) {
                if (this.terminated) {
                    RxJavaPlugins.onError(th);
                    return;
                }
                if (call2.isCanceled()) {
                    return;
                }
                try {
                    this.observer.onError(th);
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{th, th2}));
                }
            }
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th) {
            if (((Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isCanceled()) {
                return;
            }
            try {
                this.observer.onError(th);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                RxJavaPlugins.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        public void dispose() {
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.call.isCanceled();
        }
    }
}
